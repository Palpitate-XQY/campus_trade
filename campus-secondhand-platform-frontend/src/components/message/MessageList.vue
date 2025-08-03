<template>
  <div class="message-section">
    <h3>留言区</h3>

    <el-input
        v-model="newMessage"
        placeholder="请输入留言内容"
        type="textarea"
        :rows="3"
        class="message-input"
    />
    <el-button type="primary" @click="submitMessage" class="submit-btn">发送留言</el-button>

    <div class="message-list">
      <MessageItem
          v-for="msg in messages"
          :key="msg.id"
          :message="msg"
          :product-id="productId"
          @refresh="loadMessages"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import {ref, onMounted, watch} from 'vue'
import { getMessageApi, sendMessageApi } from '@/api/message'
import type { MessageVO } from '@/types/message'
import MessageItem from './MessageItem.vue'

const props = defineProps<{ productId: string }>()
const messages = ref<MessageVO[]>([])
const newMessage = ref('')

const loadMessages = async () => {
  console.log("id:"+props.productId)
  var id = props.productId.toString();
  const res = await getMessageApi(id)
  console.log(res)
  messages.value = res.data
}

const submitMessage = async () => {
  if (!newMessage.value.trim()) return
  await sendMessageApi({
    productId: props.productId,
    content: newMessage.value
  })
  newMessage.value = ''
  loadMessages()
}

onMounted(() => {
  loadMessages()
})
watch(
    () => props.productId,
    (newId) => {
      if (newId) {
        loadMessages();
      }
    },
    { immediate: true }
);
</script>

<style scoped>
.message-section {
  margin-top: 30px;
  padding: 20px;
  background: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.05);
}

h3 {
  margin-bottom: 15px;
  font-size: 20px;
  font-weight: 600;
  color: #2c3e50;
  border-bottom: 1px solid #eaeaea;
  padding-bottom: 5px;
}

.message-input {
  margin-bottom: 10px;
}

.submit-btn {
  margin-bottom: 20px;
}

.message-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
</style>
