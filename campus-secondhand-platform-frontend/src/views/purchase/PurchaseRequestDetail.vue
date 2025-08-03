<template>
  <div class="purchase-detail-container" v-loading="loading">
    <div v-if="purchase" class="purchase-detail">
      <div class="purchase-header">
        <h1>{{ purchase.title }}</h1>
        <div class="purchase-status">
          <el-tag :type="getStatusType(purchase.status)">{{ getStatusLabel(purchase.status) }}</el-tag>
        </div>
      </div>
      
      <div class="purchase-price">¥ {{ purchase.price.toFixed(2) }}</div>
      
      <div class="purchase-tags">
        <el-tag v-for="tag in purchase.tags" :key="tag" class="tag">{{ tag }}</el-tag>
      </div>
      
      <div class="purchase-description">
        <h3>求购描述</h3>
        <p>{{ purchase.description }}</p>
      </div>
      
      <div class="purchase-info">
        <div class="info-item">
          <span class="label">发布时间：</span>
          <span>{{ formatTime(purchase.createdAt) }}</span>
        </div>
      </div>
      
      <div class="purchase-actions" v-if="isOwner">
        <el-button type="warning" @click="handleClose" :disabled="purchase.status !== 'open'">关闭求购</el-button>
        <el-button type="danger" @click="handleDelete">删除求购</el-button>
      </div>
    </div>
    
    <el-empty v-else-if="!loading" description="求购信息不存在" />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getPurchaseRequestDetailApi, closePurchaseRequestApi, deletePurchaseRequestApi } from '@/api/purchase'
import type { PurchaseDetailVO } from '@/types/purchase'
import { useUserStore } from '@/store/userStore'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const purchase = ref<PurchaseDetailVO | null>(null)
const loading = ref(true)

const purchaseId = computed(() => Number(route.params.id))

// 判断当前用户是否为求购发布者
const isOwner = computed(() => {
  // 这里需要后端返回发布者ID，暂时无法判断
  // 可以在后端PurchaseDetailVO中添加requesterId字段
  return true // 临时设置为true，实际应该比较用户ID
})

const fetchPurchaseDetail = async () => {
  loading.value = true
  try {
    const res = await getPurchaseRequestDetailApi(purchaseId.value)
    purchase.value = res.data
  } catch (error) {
    ElMessage.error('获取求购详情失败')
  } finally {
    loading.value = false
  }
}

const handleClose = async () => {
  try {
    await ElMessageBox.confirm('确定要关闭此求购吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await closePurchaseRequestApi(purchaseId.value)
    ElMessage.success('求购已关闭')
    fetchPurchaseDetail()
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error('操作失败')
    }
  }
}

const handleDelete = async () => {
  try {
    await ElMessageBox.confirm('确定要删除此求购吗？此操作不可恢复！', '警告', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'error'
    })
    
    await deletePurchaseRequestApi(purchaseId.value)
    ElMessage.success('求购已删除')
    router.push('/purchase-requests')
  } catch (error: any) {
    if (error !== 'cancel') {
      ElMessage.error('操作失败')
    }
  }
}

const getStatusLabel = (status: string) => {
  const statusMap: Record<string, string> = {
    'open': '进行中',
    'closed': '已关闭',
    'completed': '已完成'
  }
  return statusMap[status] || status
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, string> = {
    'open': 'success',
    'closed': 'info',
    'completed': 'warning'
  }
  return typeMap[status] || ''
}

const formatTime = (dateStr: string) => {
  const date = new Date(dateStr)
  return date.toLocaleString()
}

onMounted(() => {
  fetchPurchaseDetail()
})
</script>

<style scoped>
.purchase-detail-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.purchase-detail {
  background-color: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.purchase-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.purchase-header h1 {
  margin: 0;
  font-size: 24px;
  color: #333;
}

.purchase-price {
  color: #f56c6c;
  font-weight: bold;
  font-size: 24px;
  margin-bottom: 15px;
}

.purchase-tags {
  margin-bottom: 20px;
}

.tag {
  margin-right: 8px;
}

.purchase-description {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 4px;
}

.purchase-description h3 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #333;
}

.purchase-description p {
  margin: 0;
  white-space: pre-wrap;
  color: #666;
}

.purchase-info {
  margin-bottom: 20px;
}

.info-item {
  margin-bottom: 8px;
  color: #666;
}

.label {
  font-weight: bold;
  color: #333;
}

.purchase-actions {
  display: flex;
  gap: 10px;
  margin-top: 20px;
}
</style>