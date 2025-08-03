<template>
  <div class="purchase-container">
    <div class="header">
      <h1>求购列表</h1>
      <el-button type="primary" @click="$router.push('/add-purchase-request')" v-if="userStore.token">
        发布求购
      </el-button>
    </div>
    
    <div class="search-bar">
      <el-input
        v-model="keywords"
        placeholder="搜索求购信息"
        clearable
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button @click="handleSearch">
            <el-icon><Search /></el-icon>
          </el-button>
        </template>
      </el-input>
    </div>
    
    <el-empty v-if="purchaseList.length === 0" description="暂无求购信息" />
    
    <div v-else class="purchase-list">
      <div 
        v-for="item in purchaseList" 
        :key="item.id"
        class="purchase-item"
        @click="$router.push(`/purchase-request/${item.id}`)"
      >
        <div class="purchase-title">{{ item.title }}</div>
        <div class="purchase-price">¥ {{ item.price.toFixed(2) }}</div>
        <div class="purchase-tags">
          <el-tag v-for="tag in item.tags" :key="tag" size="small" class="tag">{{ tag }}</el-tag>
        </div>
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
import { Search } from '@element-plus/icons-vue'
import { getPurchaseRequestListApi } from '@/api/purchase'
import type { PurchaseSimpleVO } from '@/types/purchase'
import { useUserStore } from '@/store/userStore'

const userStore = useUserStore()
const purchaseList = ref<PurchaseSimpleVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const keywords = ref('')

const fetchPurchaseList = async () => {
  try {
    const res = await getPurchaseRequestListApi(
      currentPage.value, 
      pageSize.value, 
      keywords.value || undefined
    )
    purchaseList.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取求购列表失败')
  }
}

const handleSearch = () => {
  currentPage.value = 1
  fetchPurchaseList()
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchPurchaseList()
}

onMounted(() => {
  fetchPurchaseList()
})
</script>

<style scoped>
.purchase-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.search-bar {
  margin-bottom: 20px;
}

.purchase-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  margin-top: 20px;
}

.purchase-item {
  padding: 15px;
  border-radius: 8px;
  background-color: #f9f9f9;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: all 0.3s;
}

.purchase-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.purchase-title {
  font-weight: bold;
  font-size: 16px;
  margin-bottom: 10px;
  color: #333;
}

.purchase-price {
  color: #f56c6c;
  font-weight: bold;
  font-size: 18px;
  margin-bottom: 10px;
}

.purchase-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
}

.tag {
  margin-right: 5px;
}

.pagination {
  margin-top: 30px;
  display: flex;
  justify-content: center;
}
</style>