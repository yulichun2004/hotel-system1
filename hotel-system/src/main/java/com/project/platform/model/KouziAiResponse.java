package com.project.platform.model;

/**
 * 扣子 API 真实响应模型（适配 code=0 成功场景）
 */
public class KouziAiResponse {
    private int code;          // 0=成功，其他=失败（官方标准）
    private String msg;        // 成功时可能为空，失败时为错误描述
    private ChatData data;     // 成功时返回核心数据
    private Detail detail;     // 失败时返回详细错误

    // 核心数据实体（按官方响应字段调整）
    public static class ChatData {
        private String conversation_id;
        private String chat_id;
        private String status; // 成功时为 "completed"

        // getter/setter
        public String getConversation_id() { return conversation_id; }
        public void setConversation_id(String conversation_id) { this.conversation_id = conversation_id; }
        public String getChat_id() { return chat_id; }
        public void setChat_id(String chat_id) { this.chat_id = chat_id; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    // 错误详情实体
    public static class Detail {
        private String error_code;
        private String error_message;

        // getter/setter
        public String getError_code() { return error_code; }
        public void setError_code(String error_code) { this.error_code = error_code; }
        public String getError_message() { return error_message; }
        public void setError_message(String error_message) { this.error_message = error_message; }
    }

    // 修正成功判断逻辑：code=0 且 data 不为空即视为成功
    public boolean isSuccess() {
        return code == 0 && data != null;
    }

    // 外部类 getter/setter
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
    public ChatData getData() { return data; }
    public void setData(ChatData data) { this.data = data; }
    public Detail getDetail() { return detail; }
    public void setDetail(Detail detail) { this.detail = detail; }
}