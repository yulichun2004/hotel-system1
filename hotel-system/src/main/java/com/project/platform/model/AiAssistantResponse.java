package com.project.platform.model;

import lombok.Data;

/**
 * 对外提供的统一响应模型
 */
@Data
public class AiAssistantResponse {
    private boolean success;  // 调用是否成功
    private String answer;    // AI回答内容
    private String errorMsg;  // 错误信息（失败时非空）
    private long responseTime; // 响应时间（毫秒）
}
