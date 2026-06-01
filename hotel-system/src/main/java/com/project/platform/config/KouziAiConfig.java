package com.project.platform.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 扣子AI配置类（读取application.properties/yaml中的配置）
 */
@Component
@ConfigurationProperties(prefix = "ai.kouzi")
@Data
public class KouziAiConfig {
    // 访问令牌（Access Token）：从扣子平台生成
    private String apiKey;
    // 智能体ID（bot_id）：从智能体开发页面URL中获取
    private String botId;
}