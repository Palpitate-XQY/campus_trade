<template>
  <div class="dashboard-page">
    <h2>管理员控制台</h2>
    
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>用户总数</span>
              <el-icon><User /></el-icon>
            </div>
          </template>
          <div class="card-value">{{ stats.totalUsers || 0 }}</div>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>商品总数</span>
              <el-icon><Goods /></el-icon>
            </div>
          </template>
          <div class="card-value">{{ stats.totalProducts || 0 }}</div>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>未处理举报</span>
              <el-icon><Warning /></el-icon>
            </div>
          </template>
          <div class="card-value">{{ stats.reportUnhandled || 0 }}</div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>今日新增商品</span>
              <el-icon><Plus /></el-icon>
            </div>
          </template>
          <div class="card-value">{{ stats.productsToday || 0 }}</div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>今日消息数</span>
              <el-icon><ChatDotRound /></el-icon>
            </div>
          </template>
          <div class="card-value">{{ stats.messagesToday || 0 }}</div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="quick-links">
      <el-col :span="8">
        <el-card shadow="hover" @click="navigateTo('/admin/users')">
          <div class="link-card">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card shadow="hover" @click="navigateTo('/admin/products')">
          <div class="link-card">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="8">
        <el-card shadow="hover" @click="navigateTo('/admin/reports')">
          <div class="link-card">
            <el-icon><Warning /></el-icon>
            <span>举报管理</span>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Goods, Warning, Plus, ChatDotRound } from '@element-plus/icons-vue'
import { getStatisticsOverviewApi } from '@/api/admin'
import type { StatisticsOverviewVO } from '@/types/admin'

const router = useRouter()
const stats = ref<StatisticsOverviewVO>({
  totalUsers: 0,
  totalProducts: 0,
  productsToday: 0,
  messagesToday: 0,
  reportUnhandled: 0
})

const fetchStats = async () => {
  try {
    const res = await getStatisticsOverviewApi()
    stats.value = res.data
  } catch (error) {
    ElMessage.error('获取统计数据失败')
  }
}

const navigateTo = (path: string) => {
  router.push(path)
}

onMounted(() => {
  fetchStats()
})
</script>

<style scoped>
.dashboard-page {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.stats-cards {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-value {
  font-size: 36px;
  font-weight: bold;
  text-align: center;
  color: #409EFF;
}

.quick-links {
  margin-top: 40px;
}

.link-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
  cursor: pointer;
}

.link-card .el-icon {
  font-size: 32px;
  margin-bottom: 10px;
}
</style>