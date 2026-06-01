<template>
  <div class="ai-chat-container">
    <!-- 聊天头部 -->
    <div class="chat-header">
      <h2 class="chat-title">酒店AI助手</h2>
      <el-button
          type="text"
          icon="el-icon-delete"
          @click="clearChatHistory"
          :disabled="chatList.length <= 1"
          class="clear-btn"
      >
        清空记录
      </el-button>
    </div>

    <!-- 对话历史区域 -->
    <div class="chat-history" ref="chatHistoryRef">
      <!-- 消息列表（核心调整：用flex布局强制左右分布） -->
      <div class="message-list">
        <!-- AI消息 - 左侧 -->
        <div v-for="(msg, idx) in chatList" :key="idx" class="message-item">
          <!-- AI消息容器 -->
          <div v-if="msg.role === 'ai'" class="ai-message-wrap">
            <!-- AI头像 -->
            <div class="avatar ai-avatar">
              <el-avatar size="32" class="ai-avatar-inner">
                AI
              </el-avatar>
            </div>
            <!-- AI气泡 -->
            <div class="message-content ai-content">
              <div class="message-bubble ai-bubble">
                <div class="msg-text" v-html="msg.content"></div>
              </div>
              <!-- 语音按钮 -->
              <el-button
                  v-if="msg.content !== '思考中...'"
                  type="text"
                  icon="el-icon-volume-plus"
                  @click="playVoice(msg.content)"
                  class="voice-play-btn"
                  :disabled="isSpeaking"
              >
                播放
              </el-button>
              <!-- 时间戳 -->
              <div class="msg-time">{{ msg.timestamp }}</div>
            </div>
          </div>

          <!-- 用户消息 - 右侧 -->
          <div v-if="msg.role === 'user'" class="user-message-wrap">
            <!-- 用户气泡 -->
            <div class="message-content user-content">
              <div class="message-bubble user-bubble">
                <div class="msg-text" v-html="msg.content"></div>
              </div>
              <!-- 时间戳 -->
              <div class="msg-time">{{ msg.timestamp }}</div>
            </div>
            <!-- 用户头像 -->
            <div class="avatar user-avatar">
              <el-avatar size="32" class="user-avatar-inner">
                您
              </el-avatar>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 输入区域（和截图一致） -->
    <div class="input-area">
      <el-input
          v-model="userInput"
          placeholder="请输入你的问题（支持多行输入，Shift+Enter换行）..."
          type="textarea"
          :autosize="{ minRows: 1, maxRows: 5 }"
          @keyup.enter="handleEnterKey"
          clearable
          class="msg-input"
      />
      <!-- 语音按钮 -->
      <el-button
          type="primary"
          @click="toggleVoiceInput"
          class="voice-btn"
          :class="{ 'recording': isRecording }"
          :disabled="isLoading || isSpeaking"
      >
        {{ isRecording ? '停止' : '语音' }}
      </el-button>
      <!-- 发送按钮 -->
      <el-button
          type="primary"
          @click="sendMessage"
          :disabled="!userInput.trim() || isLoading || isRecording"
          class="send-btn"
          :icon="isLoading ? 'el-icon-loading' : 'el-icon-send'"
      >
        发送
      </el-button>
    </div>

    <!-- 语音输入提示 -->
    <div v-if="isRecording" class="voice-input-tip">
      <el-icon class="voice-wave" icon="el-icon-loading"></el-icon>
      <span>正在识别语音...（点击语音按钮停止）</span>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick, onMounted, onUnmounted } from 'vue';
import { ElInput, ElButton, ElMessage, ElAvatar, ElIcon, ElMessageBox } from 'element-plus';
import { debounce } from 'lodash';

// 格式化时间
const formatTime = (date) => {
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}:${String(date.getSeconds()).padStart(2, '0')}`;
};

// 聊天列表
const chatList = ref([
  {
    role: 'ai',
    content: '你好，我是酒店AI助手，有什么可以帮你？',
    timestamp: formatTime(new Date())
  }
]);
const userInput = ref('');
const chatHistoryRef = ref(null);
const isLoading = ref(false);

// 语音状态
const isRecording = ref(false);
const isSpeaking = ref(false);
let recognition = null;
const synth = window.speechSynthesis;

// 防抖发送
const debouncedSendMessage = debounce(async () => {
  if (!userInput.value.trim()) {
    ElMessage.warning('请输入问题后再发送！');
    return;
  }
  isLoading.value = true;

  // 新增用户消息
  const userMsg = {
    role: 'user',
    content: userInput.value,
    timestamp: formatTime(new Date())
  };
  chatList.value.push(userMsg);
  const userQuestion = userInput.value;
  userInput.value = '';
  scrollToBottom();

  // AI思考占位
  const aiMsgIdx = chatList.value.length;
  chatList.value.push({
    role: 'ai',
    content: '思考中...',
    timestamp: formatTime(new Date())
  });
  scrollToBottom();

  // 调用后端接口，使用环境变量配置的API地址
  const aiBaseUrl = import.meta.env.VITE_APP_API_URL;
  // 获取token（从localStorage或cookie中获取，根据项目实际情况）
  const token = localStorage.getItem('token') || '';
  try {
    const response = await fetch(`${aiBaseUrl}/api/ai-assistant/consult`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'token': token
      },
      body: JSON.stringify({
        userId: '1001',
        question: userQuestion,
        context: JSON.stringify(chatList.value)
      })
    });

    if (response.ok) {
      const aiResponse = await response.json();
      chatList.value[aiMsgIdx] = {
        role: 'ai',
        content: aiResponse.success ? aiResponse.answer : `处理失败：${aiResponse.errorMsg}`,
        timestamp: formatTime(new Date())
      };
    } else {
      chatList.value.splice(aiMsgIdx, 1);
      chatList.value.push({
        role: 'ai',
        content: `请求失败：${response.status}`,
        timestamp: formatTime(new Date())
      });
    }
  } catch (error) {
    chatList.value.splice(aiMsgIdx, 1);
    chatList.value.push({
      role: 'ai',
      content: `网络异常：${error.message}`,
      timestamp: formatTime(new Date())
    });
  } finally {
    isLoading.value = false;
    scrollToBottom();
  }
}, 300);

// 发送消息
const sendMessage = () => {
  debouncedSendMessage();
};

// 回车事件
const handleEnterKey = (e) => {
  if (e.shiftKey) return;
  e.preventDefault();
  sendMessage();
};

// 格式化文本
const formatText = (text) => {
  if (!text) return '暂无回复';
  return text
      .replace(/\n/g, '<br>')
      .replace(/### (.+?)/g, '<h3 style="margin:8px 0;">$1</h3>')
      .replace(/- (.+?)/g, '<li style="margin-left:20px;">$1</li>');
};

// 滚动到底部
const scrollToBottom = () => {
  nextTick(() => {
    if (chatHistoryRef.value) {
      chatHistoryRef.value.scrollTop = chatHistoryRef.value.scrollHeight;
    }
  });
};

// 清空记录
const clearChatHistory = () => {
  ElMessageBox.confirm('确定清空聊天记录吗？', '提示', {
    type: 'warning'
  }).then(() => {
    chatList.value = [{
      role: 'ai',
      content: '你好，我是酒店AI助手，有什么可以帮你？',
      timestamp: formatTime(new Date())
    }];
    ElMessage.success('聊天记录已清空');
  }).catch(() => {
    ElMessage.info('已取消清空');
  });
};

// 语音识别初始化
const initVoiceRecognition = () => {
  const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
  if (!SpeechRecognition) {
    ElMessage.warning('你的浏览器不支持语音识别，请使用Chrome/Edge');
    return null;
  }
  const rec = new SpeechRecognition();
  rec.lang = 'zh-CN';
  rec.continuous = true;
  rec.interimResults = true;
  rec.onresult = (e) => {
    let transcript = '';
    for (let i = e.resultIndex; i < e.results.length; i++) {
      transcript += e.results[i][0].transcript;
    }
    userInput.value = transcript;
  };
  rec.onerror = (e) => {
    ElMessage.error(`语音识别失败：${e.error === 'not-allowed' ? '请允许麦克风权限' : e.error}`);
    isRecording.value = false;
    rec.stop();
  };
  rec.onend = () => {
    if (isRecording.value) rec.start();
  };
  return rec;
};

// 切换语音输入
const toggleVoiceInput = () => {
  if (!recognition) recognition = initVoiceRecognition();
  if (!recognition) return;

  if (isRecording.value) {
    recognition.stop();
    isRecording.value = false;
    ElMessage.success('语音识别已停止');
  } else {
    try {
      recognition.start();
      isRecording.value = true;
      ElMessage.success('已开始语音识别，请说话');
    } catch (e) {
      ElMessage.error('无法启动语音识别：' + e.message);
    }
  }
};

// 播放语音
const playVoice = (text) => {
  if (isSpeaking.value || !text || synth.speaking) return;
  const utterance = new SpeechSynthesisUtterance(text);
  utterance.lang = 'zh-CN';
  utterance.onstart = () => { isSpeaking.value = true; };
  utterance.onend = () => { isSpeaking.value = false; };
  utterance.onerror = (e) => {
    isSpeaking.value = false;
    ElMessage.error('语音播放失败：' + e.error);
  };
  synth.speak(utterance);
};

// 生命周期
onMounted(() => {
  scrollToBottom();
  initVoiceRecognition();
});
onUnmounted(() => {
  if (recognition) recognition.stop();
  if (synth.speaking) synth.cancel();
});
</script>

<style scoped>
.ai-chat-container {
  width: 100%;
  max-width: 900px;
  margin: 20px auto;
  padding: 16px;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  background-color: #fff;
}

/* 聊天头部 */
.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}
.chat-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}
.clear-btn {
  color: #909399;
}
.clear-btn:hover {
  color: #f56c6c;
}

/* 聊天历史区域 */
.chat-history {
  min-height: 450px;
  max-height: 650px;
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 16px;
  overflow-y: auto;
  background-color: #f8f9fa;
}

/* 消息列表（核心布局） */
.message-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

/* 消息项 */
.message-item {
  width: 100%;
}

/* AI消息 - 左侧布局 */
.ai-message-wrap {
  display: flex;
  align-items: flex-start;
  gap: 8px;
}
/* 用户消息 - 右侧布局 */
.user-message-wrap {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  justify-content: flex-end;
}

/* 头像样式（和截图一致） */
.avatar {
  margin-top: 4px;
}
.ai-avatar-inner {
  background-color: #409eff !important;
  color: #fff !important;
  border-radius: 50% !important;
}
.user-avatar-inner {
  background-color: #e5e7eb !important;
  color: #303133 !important;
  border-radius: 50% !important;
}

/* 消息内容容器 */
.message-content {
  max-width: 75%;
}
/* AI内容 - 左对齐 */
.ai-content {
  text-align: left;
}
/* 用户内容 - 右对齐 */
.user-content {
  text-align: right;
}

/* 消息气泡（和截图一致） */
.message-bubble {
  padding: 10px 14px;
  border-radius: 8px;
  line-height: 1.6;
  font-size: 14px;
  position: relative;
}
.ai-bubble {
  background-color: #fff;
  border: 1px solid #e5e7eb;
}
.user-bubble {
  background-color: #409eff;
  color: #fff;
}

/* 消息文字 */
.msg-text {
  word-wrap: break-word;
}

/* 时间戳 */
.msg-time {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
}

/* 语音播放按钮 */
.voice-play-btn {
  display: inline-block;
  margin-top: 4px;
  margin-left: 8px;
  font-size: 14px;
  color: #f7ba2a;
  padding: 6px 16px;
  width: auto;
  height: auto;
  vertical-align: middle;
  border-radius: 4px;
  border: 1px solid #f7ba2a;
  background-color: rgba(247, 186, 42, 0.05);
  text-align: center;
  justify-content: center;
  align-items: center;
  display: inline-flex;
  gap: 4px;
}
.voice-play-btn:hover {
  color: #ffffff;
  font-size: 15px;
  background-color: #f7ba2a;
  border-color: #f7ba2a;
  transform: scale(1.05);
  transition: all 0.2s ease;
}

/* 输入区域（和截图一致） */
.input-area {
  display: flex;
  gap: 8px;
  align-items: flex-end;
}
.msg-input {
  flex: 1;
}
.msg-input :deep(.el-textarea__inner) {
  border-radius: 8px;
  resize: none;
  padding: 10px;
  border: 1px solid #e5e7eb;
}
.msg-input :deep(.el-textarea__inner:focus) {
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.1);
}

/* 语音按钮 */
.voice-btn {
  padding: 8px 16px;
  border-radius: 8px;
  font-weight: 500;
}
.voice-btn.recording {
  background-color: #f56c6c;
  border-color: #f56c6c;
}

/* 发送按钮 */
.send-btn {
  padding: 8px 20px;
  border-radius: 8px;
  font-weight: 500;
}

/* 语音输入提示 */
.voice-input-tip {
  margin-top: 8px;
  display: flex;
  align-items: center;
  gap: 8px;
  color: #409eff;
  font-size: 12px;
  padding: 4px 12px;
  background-color: #ecf5ff;
  border-radius: 4px;
}
.voice-wave {
  animation: rotate 1.5s infinite linear;
}
@keyframes rotate {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

/* 移动端适配 */
@media (max-width: 768px) {
  .ai-chat-container {
    margin: 0;
    padding: 12px;
    height: 100vh;
    box-shadow: none;
    border-radius: 0;
    display: flex;
    flex-direction: column;
  }
  .chat-history {
    flex: 1;
    min-height: auto;
    max-height: none;
    margin-bottom: 12px;
  }
  .message-content {
    max-width: 85%;
  }
}
</style>