<template>
  <div class="notification-container">
    <h1>我的通知</h1>
    
    <el-empty v-if="notifications.length === 0" description="暂无通知" />
    
    <div v-else class="notification-list">
      <div 
        v-for="notification in notifications" 
        :key="notification.id"
        class="notification-item"
        :class="{ 'unread': notification.isRead === 0 }"
        @click="markAsRead(notification)"
      >
        <div class="notification-content">
          <div class="notification-type">{{ getTypeLabel(notification.type) }}</div>
          <div class="notification-text">{{ notification.content }}</div>
          <div class="notification-time">{{ formatTime(notification.createdAt) }}</div>
        </div>
        <div class="notification-status" v-if="notification.isRead === 0">未读</div>
      </div>
    </div>
    
    <el-pagination
      v-if="total > 0"
      layout="prev, pager, next"
      :total="total"
      :page-size="pageSize"
      :current-page="currentPage"
      @current-change="handlePageChange"
      class="pagination"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getNotificationListApi, readNotificationApi } from '@/api/notification'
import type { NotificationVO } from '@/types/notification'

const notifications = ref<NotificationVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)

const fetchNotifications = async () => {
  try {
    const res = await getNotificationListApi(currentPage.value, pageSize.value)
    notifications.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取通知失败')
  }
}

const markAsRead = async (notification: NotificationVO) => {
  if (notification.isRead === 1) return
  
  try {
    await readNotificationApi(notification.id)
    notification.isRead = 1
    ElMessage.success('已标记为已读')
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchNotifications()
}

const getTypeLabel = (type: string) => {
  const typeMap: Record<string, string> = {
    'SYSTEM': '系统通知',
    'PRODUCT': '商品通知',
    'MESSAGE': '留言通知',
    'REPORT': '举报处理'
  }
  return typeMap[type] || '通知'
}

const formatTime = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleString()
}

onMounted(() => {
  fetchNotifications()
})
</script>

<style scoped>
.notification-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.notification-list {
  margin-top: 20px;
}

.notification-item {
  padding: 15px;
  border-radius: 8px;
  background-color: #f9f9f9;
  margin-bottom: 10px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s;
}

.notification-item:hover {
  background-color: #f0f0f0;
}

.notification-item.unread {
  background-color: #ecf5ff;
  border-left: 4px solid #409eff;
}

.notification-content {
  flex: 1;
}

.notification-type {
  font-weight: bold;
  margin-bottom: 5px;
  color: #409eff;
}

.notification-text {
  color: #333;
  margin-bottom: 5px;
}

.notification-time {
  font-size: 12px;
  color: #999;
}

.notification-status {
  background-color: #409eff;
  color: white;
  padding: 2px 8px;
  border-radius: 10px;
  font-size: 12px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}
</style>