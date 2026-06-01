package com.project.platform.controller;

import com.project.platform.model.AiAssistantRequest;
import com.project.platform.model.AiAssistantResponse;
import com.project.platform.service.AiAssistantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

/**
 * AI助手对外API接口（其他模块通过HTTP调用，或直接注入Service调用）
 */
@RestController
@RequestMapping("/api/ai-assistant")
@Slf4j
public class AiAssistantController {

    @Autowired
    private AiAssistantService aiAssistantService;

    /**
     * 处理用户咨询（POST请求）
     * @param request 用户咨询请求（包含问题、上下文等）
     * @return AI助手响应结果
     */
    @PostMapping("/consult")
    public ResponseEntity<AiAssistantResponse> handleConsultation(@Valid @RequestBody AiAssistantRequest request) {
        log.info("收到AI助手咨询请求：userId={}, question={}", request.getUserId(), request.getQuestion());

        // 调用Service层处理咨询
        AiAssistantResponse response = aiAssistantService.handleConsultation(request);

        log.info("AI助手咨询响应：success={}, responseTime={}ms", response.isSuccess(), response.getResponseTime());
        return ResponseEntity.ok(response);
    }
}