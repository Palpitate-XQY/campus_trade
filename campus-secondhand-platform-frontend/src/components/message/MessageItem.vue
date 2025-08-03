<template>
  <div class="message-item">
    <div class="message-header">
      <span class="username">{{ message.senderUsername }}</span>
      <span class="time">{{ formatTime(message.createdAt) }}</span>
    </div>
    <div class="message-content">{{ message.content }}</div>

    <div class="message-actions">
      <el-button type="text" size="small" @click="toggleReply">回复</el-button>
    </div>

    <!-- 回复输入框 -->
    <div v-if="showReplyInput" class="reply-box">
      <el-input
          v-model="replyContent"
          type="textarea"
          :rows="2"
          placeholder="回复内容"
      />
      <el-button type="primary" size="small" @click="submitReply">发送</el-button>
      <el-button type="text" size="small" @click="toggleReply">取消</el-button>
    </div>

    <!-- 子回复 -->
    <div class="replies" v-if="message.replies && message.replies.length">
      <MessageItem
          v-for="reply in message.replies"
          :key="reply.id"
          :message="reply"
          :product-id="productId"
          @refresh="$emit('refresh')"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { MessageVO } from '@/types/message'
import { replyMessageApi } from '@/api/message'
import MessageItem from './MessageItem.vue'

const props = defineProps<{
  message: MessageVO
  productId: string
}>()

const emit = defineEmits(['refresh'])

const showReplyInput = ref(false)
const replyContent = ref('')

const toggleReply = () => {
  showReplyInput.value = !showReplyInput.value
  replyContent.value = ''
}

const submitReply = async () => {
  if (!replyContent.value.trim()) return
  await replyMessageApi({
    productId: props.productId,
    content: replyContent.value,
    replyTo: props.message.id
  })
  replyContent.value = ''
  showReplyInput.value = false
  emit('refresh')
}

const formatTime = (date: string) =>
    new Date(date).toLocaleString()
</script>

<style scoped>
.message-item {
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  padding: 12px 16px;
  background-color: #f9f9f9;
}

.message-header {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
  color: #666;
  margin-bottom: 6px;
}

.username {
  font-weight: 600;
  color: #333;
}

.message-content {
  font-size: 14px;
  color: #444;
  margin-bottom: 8px;
}

.message-actions {
  margin-bottom: 8px;
}

.reply-box {
  margin-top: 8px;
}

.replies {
  margin-top: 10px;
  margin-left: 20px;
  border-left: 2px solid #ddd;
  padding-left: 12px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}
</style>
