package com.project.platform.model;

import java.util.List;

/**
 * 扣子AI /v3/chat 接口请求体模型（非流式专用，补充所有必填参数）
 */
public class KouziAiRequest {
    // 核心必填字段（与扣子/v3/chat API规范完全对齐）
    private String bot_id;
    private String user_id;
    private boolean stream = false; // 非流式：固定为false
    private boolean auto_save_history = true; // 必填：默认true
    private String model = "gpt-3.5-turbo"; // 必填：模型版本（按实际支持的填写）
    private List<Message> messages; // 消息列表（至少包含1条user消息）

    // Getter + Setter
    public String getBot_id() { return bot_id; }
    public void setBot_id(String bot_id) { this.bot_id = bot_id; }

    public String getUser_id() { return user_id; }
    public void setUser_id(String user_id) { this.user_id = user_id; }

    public boolean isStream() { return stream; }
    public void setStream(boolean stream) { this.stream = stream; }

    public boolean isAuto_save_history() { return auto_save_history; }
    public void setAuto_save_history(boolean auto_save_history) { this.auto_save_history = auto_save_history; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public List<Message> getMessages() { return messages; }
    public void setMessages(List<Message> messages) { this.messages = messages; }

    /**
     * 消息子模型
     */
    public static class Message {
        private String role; // 角色：system/user/assistant
        private String content; // 消息内容（非空）
        private String content_type = "text"; // 固定为text（必填）

        // Getter + Setter
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }

        public String getContent_type() { return content_type; }
        public void setContent_type(String content_type) { this.content_type = content_type; }
    }
}