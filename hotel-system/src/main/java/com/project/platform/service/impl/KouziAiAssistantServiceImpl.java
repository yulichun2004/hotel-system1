package com.project.platform.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.platform.config.KouziAiConfig;
import com.project.platform.model.AiAssistantRequest;
import com.project.platform.model.AiAssistantResponse;
import com.project.platform.service.AiAssistantService;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class KouziAiAssistantServiceImpl implements AiAssistantService {

    @Autowired
    private CloseableHttpClient httpClient;

    @Autowired
    private KouziAiConfig aiConfig;

    @Autowired
    private ObjectMapper objectMapper;

    // 扣子v3核心接口（按文档配置）
    private static final String V3_CHAT_URL = "https://api.coze.cn/v3/chat";
    private static final String V3_CHAT_RETRIEVE_URL = "https://api.coze.cn/v3/chat/retrieve";
    private static final String V3_CHAT_MESSAGE_LIST_URL = "https://api.coze.cn/v3/chat/message/list"; // 新增：获取消息列表

    // 轮询配置
    private static final int MAX_RETRY_COUNT = 30;
    private static final long RETRY_INTERVAL_MS = 1000;

    @Override
    public AiAssistantResponse handleConsultation(AiAssistantRequest request) {
        AiAssistantResponse result = new AiAssistantResponse();
        long startTime = System.currentTimeMillis();
        String userId = null;
        String conversationId = null;
        String chatId = null;

        try {
            log.info("开始处理AI咨询请求...");
            validateRequest(request);
            userId = generateUserId(request);
            String question = request.getQuestion().trim();

            // 1. 调用v3发起对话接口
            Map<String, String> chatInitResult = initV3Chat(userId, question);
            conversationId = chatInitResult.get("conversationId");
            chatId = chatInitResult.get("chatId");
            if (conversationId == null || chatId == null) {
                throw new RuntimeException("发起对话失败，未获取到 conversationId 或 chatId");
            }

            // 2. 轮询对话结果，直到完成并获取答案
            String aiAnswer = pollChatResultAndGetAnswer(conversationId, chatId); // 修改：方法名和逻辑

            // 3. 封装结果
            if (aiAnswer != null && !aiAnswer.trim().isEmpty()) {
                result.setSuccess(true);
                result.setAnswer(aiAnswer);
                log.info("AI咨询成功 | 用户:{}, 问题:{}, 回答:{}", userId, question, aiAnswer);
            } else {
                result.setSuccess(false);
                result.setErrorMsg("智能体未返回有效回答");
                log.warn("AI未返回有效回答 | 用户:{}", userId);
            }

        } catch (IllegalArgumentException e) {
            log.warn("请求参数校验失败: {}", e.getMessage());
            result.setSuccess(false);
            result.setErrorMsg(e.getMessage());
        } catch (Exception e) {
            log.error("AI助手调用异常 | 用户:{}, 会话:{}, 对话:{}", userId, conversationId, chatId, e);
            result.setSuccess(false);
            result.setErrorMsg("系统异常：" + e.getMessage());
        } finally {
            result.setResponseTime(System.currentTimeMillis() - startTime);
            log.info("AI咨询请求处理结束 | 总耗时: {}ms", result.getResponseTime());
        }
        return result;
    }

    /**
     * 步骤1：调用v3/chat发起对话
     */
    private Map<String, String> initV3Chat(String userId, String question) throws Exception {
        HttpPost post = new HttpPost(V3_CHAT_URL);
        setCommonHeaders(post);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("bot_id", aiConfig.getBotId());
        requestBody.put("user_id", userId);
        requestBody.put("stream", false);
        requestBody.put("auto_save_history", true);

        List<Map<String, Object>> additionalMessages = new ArrayList<>();
        Map<String, Object> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", question);
        userMessage.put("content_type", "text");
        additionalMessages.add(userMessage);
        requestBody.put("additional_messages", additionalMessages);

        String requestJson = objectMapper.writeValueAsString(requestBody);
        post.setEntity(new StringEntity(requestJson, StandardCharsets.UTF_8));

        log.info("=== 调用v3发起对话接口 ===");
        log.info("请求体: {}", requestJson);

        try (CloseableHttpResponse response = httpClient.execute(post)) {
            String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
            log.info("发起对话响应: {}", responseBody);

            Map<String, Object> resultMap = objectMapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {});
            if (!"0".equals(resultMap.getOrDefault("code", "-1").toString())) {
                String errorMsg = (String) resultMap.getOrDefault("msg", "发起对话失败");
                throw new RuntimeException("发起对话失败: " + errorMsg);
            }

            Map<String, Object> data = (Map<String, Object>) resultMap.get("data");
            Map<String, String> result = new HashMap<>();
            result.put("conversationId", data.get("conversation_id").toString());
            result.put("chatId", data.get("id").toString());
            log.info("发起对话成功 | conversationId: {}, chatId: {}", result.get("conversationId"), result.get("chatId"));
            return result;
        }
    }

    /**
     * 步骤2：轮询对话状态，完成后获取消息列表并提取答案
     */
    private String pollChatResultAndGetAnswer(String conversationId, String chatId) throws Exception {
        // 构建轮询URL
        URIBuilder uriBuilder = new URIBuilder(V3_CHAT_RETRIEVE_URL);
        uriBuilder.addParameter("conversation_id", conversationId);
        uriBuilder.addParameter("chat_id", chatId);
        URI pollUri = uriBuilder.build();

        HttpGet get = new HttpGet(pollUri);
        setCommonHeaders(get);

        log.info("=== 开始轮询对话结果（最大{}秒）===", MAX_RETRY_COUNT);
        log.info("轮询URL: {}", pollUri);

        for (int retryCount = 1; retryCount <= MAX_RETRY_COUNT; retryCount++) {
            Thread.sleep(RETRY_INTERVAL_MS);

            try (CloseableHttpResponse response = httpClient.execute(get)) {
                String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
                Map<String, Object> resultMap = objectMapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {});

                if (!"0".equals(resultMap.getOrDefault("code", "-1").toString())) {
                    String errorMsg = (String) resultMap.getOrDefault("msg", "轮询失败");
                    log.warn("第{}次轮询失败: {}", retryCount, errorMsg);
                    continue;
                }

                Map<String, Object> data = (Map<String, Object>) resultMap.get("data");
                String status = (String) data.get("status");
                log.info("第{}次轮询 | 对话状态: {}", retryCount, status);

                switch (status) {
                    case "completed":
                        log.info("对话已完成，正在获取消息列表...");
                        // 对话完成，调用新方法获取消息列表，然后提取答案
                        List<Map<String, Object>> messages = getChatMessageList(conversationId, chatId);
                        return extractAiAnswer(messages); // 从消息列表中提取答案

                    case "failed":
                        Map<String, Object> lastError = (Map<String, Object>) data.get("last_error");
                        String errorMsg = lastError != null ? (String) lastError.get("msg") : "对话失败";
                        throw new RuntimeException("对话处理失败: " + errorMsg);
                    case "requires_action":
                        throw new RuntimeException("对话需要额外操作，暂不支持");
                    case "canceled":
                        throw new RuntimeException("对话已取消");
                    default:
                        // 其他状态，继续轮询
                        break;
                }
            } catch (Exception e) {
                log.error("第{}次轮询异常", retryCount, e);
            }
        }

        throw new RuntimeException("轮询对话结果超时（" + MAX_RETRY_COUNT + "秒）");
    }

    /**
     * 新增：调用 v3/chat/message/list 接口获取消息列表
     */
    private List<Map<String, Object>> getChatMessageList(String conversationId, String chatId) throws Exception {
        URIBuilder uriBuilder = new URIBuilder(V3_CHAT_MESSAGE_LIST_URL);
        uriBuilder.addParameter("conversation_id", conversationId);
        uriBuilder.addParameter("chat_id", chatId);
        URI listUri = uriBuilder.build();

        HttpGet get = new HttpGet(listUri);
        setCommonHeaders(get);

        log.info("=== 调用获取消息列表接口 ===");
        log.info("URL: {}", listUri);

        try (CloseableHttpResponse response = httpClient.execute(get)) {
            String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
            log.info("获取消息列表响应: {}", responseBody);

            Map<String, Object> resultMap = objectMapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {});
            if (!"0".equals(resultMap.getOrDefault("code", "-1").toString())) {
                String errorMsg = (String) resultMap.getOrDefault("msg", "获取消息列表失败");
                throw new RuntimeException("获取消息列表失败: " + errorMsg);
            }

            // 消息列表直接在 data 字段中
            return objectMapper.convertValue(
                    resultMap.get("data"),
                    new TypeReference<List<Map<String, Object>>>() {}
            );
        }
    }

    /**
     * 修改：从消息列表中提取AI回复
     */
    private String extractAiAnswer(List<Map<String, Object>> messages) {
        if (messages == null || messages.isEmpty()) {
            log.warn("消息列表为空");
            return "";
        }

        StringBuilder aiAnswer = new StringBuilder();
        for (Map<String, Object> message : messages) {
            String role = (String) message.get("role");
            String type = (String) message.get("type");
            String content = (String) message.get("content");

            // 仅保留assistant的answer类型消息
            if ("assistant".equals(role) && "answer".equals(type) && content != null && !content.trim().isEmpty()) {
                aiAnswer.append(content.trim()).append("\n");
            }
        }

        return aiAnswer.toString().trim();
    }

    /**
     * 设置公共请求头
     */
    private void setCommonHeaders(HttpPost post) {
        post.setHeader("Content-Type", "application/json; charset=UTF-8");
        post.setHeader("Authorization", "Bearer " + aiConfig.getApiKey());
    }

    private void setCommonHeaders(HttpGet get) {
        get.setHeader("Authorization", "Bearer " + aiConfig.getApiKey());
    }

    /**
     * 校验请求参数
     */
    private void validateRequest(AiAssistantRequest request) {
        if (request == null || request.getQuestion() == null || request.getQuestion().trim().isEmpty()) {
            throw new IllegalArgumentException("用户问题不能为空");
        }
        if (aiConfig.getBotId() == null || aiConfig.getBotId().trim().isEmpty()) {
            throw new IllegalArgumentException("智能体ID（botId）未配置");
        }
        if (aiConfig.getApiKey() == null || aiConfig.getApiKey().trim().isEmpty()) {
            throw new IllegalArgumentException("访问令牌（apiKey）未配置");
        }
    }

    /**
     * 生成用户ID
     */
    private String generateUserId(AiAssistantRequest request) {
        return (request.getUserId() != null && !request.getUserId().trim().isEmpty())
                ? request.getUserId()
                : "hotel_user_" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }
}