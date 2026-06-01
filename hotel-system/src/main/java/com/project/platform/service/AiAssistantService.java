package com.project.platform.service;

import com.project.platform.model.AiAssistantRequest;
import com.project.platform.model.AiAssistantResponse;

/**
 * AI助手核心服务接口
 */
public interface AiAssistantService {
    /**
     * 处理用户咨询
     * @param request 咨询请求（用户问题、上下文等）
     * @return AI回答结果
     */
    AiAssistantResponse handleConsultation(AiAssistantRequest request);
}