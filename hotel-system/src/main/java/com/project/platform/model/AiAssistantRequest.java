package com.project.platform.model;

import lombok.Data;

/**
 * 对外提供的统一请求模型（其他模块调用时使用）
 */
@Data
public class AiAssistantRequest {
    private String userId;    // 用户ID（可选，用于上下文关联）
    private String question;  // 用户问题（核心参数）
    private String context;   // 上下文（可选，比如历史对话摘要）
}

