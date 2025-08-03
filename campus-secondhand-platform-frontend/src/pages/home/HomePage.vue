<template>
  <div class="home-page">
    <div class="container">
      <!-- 添加搜索框 -->
      <div class="search-container">
        <el-autocomplete
          v-model="searchKeyword"
          :fetch-suggestions="fetchSuggestions"
          placeholder="搜索商品"
          clearable
          @select="handleSelect"
          @keyup.enter="handleSearch"
          class="search-input"
        >
          <template #append>
            <el-button @click="handleSearch">
              <el-icon><Search /></el-icon>
            </el-button>
          </template>
          <template #default="{ item }">
            <div class="suggestion-item">{{ item.value }}</div>
          </template>
        </el-autocomplete>
      </div>

      <div class="product-list">
        <el-row :gutter="20">
          <el-col v-for="product in products" :key="product.id"  :xs="24"
                  :sm="12"
                  :md="8"
                  :lg="6"
                  :xl="6" >
            <el-card class="product-card" shadow="hover" @click="goToDetail(product.id)">
              <!-- 将img标签替换为el-image组件 -->
              <img
                :src="resolveImageUrl(product.cover)" 
                class="product-image" 
                alt="商品封面" 
                @error="handleImageError($event)"
                :preview-src-list="[resolveImageUrl(product.cover)]"
                :initial-index="0"
                fit="cover"
                @click.stop
              />
              <div class="product-info">
                <h3 class="product-title">{{ product.title }}</h3>
                <p class="product-price">￥{{ product.price }}</p>
                <p class="product-time">{{ formatDate(product.createdAt) }}</p>
                <div class="product-tags">
                  <el-tag
                      v-for="tag in product.tags"
                      :key="tag"
                      size="small"
                      effect="plain"
                      type="info"
                      class="tag-item"
                  >
                    {{ tag }}
                  </el-tag>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>

      <!-- 保留加载更多和分页部分 -->
      <div class="load-more" v-if="hasMore">
        <el-button type="primary" :loading="loading" @click="loadMore">加载更多</el-button>
      </div>

      <div class="pagination">
        <el-pagination
            v-model:current-page="params.page"
            :page-size="params.size"
            :total="total"
            background
            layout="prev, pager, next"
            @current-change="fetchData"
        />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { getProductList } from '@/api/product'
import { searchProduct, getSuggestions } from '@/api/search'
import type { ProductVO } from '@/types/product'
import { useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'

const router = useRouter()
const products = ref<ProductVO[]>([])
const total = ref(0)
const loading = ref(false)
const searchKeyword = ref('')

const params = ref({
  page: 1,
  size: 12, // 增加每页显示数量
  keyword: ''
})

// 计算是否还有更多数据可加载
const hasMore = computed(() => {
  return products.value.length < total.value
})

const fetchData = async (resetList = true) => {
  loading.value = true
  try {
    // 根据是否有搜索关键词决定使用哪个API
    const api = params.value.keyword ? searchProduct : getProductList
    const res = await api(params.value)
    const pageData = res.data
    
    if (resetList) {
      products.value = pageData.records
    } else {
      // 追加数据而不是替换
      products.value = [...products.value, ...pageData.records]
    }
    
    total.value = Number(pageData.total)
  } catch (error) {
    console.error('获取商品列表失败', error)
  } finally {
    loading.value = false
  }
}

// 加载更多商品
const loadMore = async () => {
  if (loading.value || !hasMore.value) return
  
  params.value.page += 1
  await fetchData(false) // 传入false表示不重置列表，而是追加数据
}

// 处理搜索
const handleSearch = () => {
  params.value.keyword = searchKeyword.value
  params.value.page = 1 // 重置页码
  fetchData()
}

// 获取搜索建议
const fetchSuggestions = async (queryString: string, callback: (data: Array<{value: string}>) => void) => {
  if (queryString.trim() === '') {
    callback([])
    return
  }
  
  try {
    const res = await getSuggestions(queryString)
    const suggestions = res.data || []
    callback(suggestions.map(item => ({ value: item })))
  } catch (error) {
    console.error('获取搜索建议失败', error)
    callback([])
  }
}

// 选择搜索建议
const handleSelect = (item: { value: string }) => {
  searchKeyword.value = item.value
  handleSearch()
}

const resolveImageUrl = (path: string | null): string => {
  if (!path) return '/default-cover.png'
  return path.startsWith('http') ? path : `http://localhost:8080${path}`
}

// 处理图片加载失败
const handleImageError = (e: Event) => {
  const imgElement = e.target as HTMLImageElement;
  // 防止默认图本身也加载失败导致无限循环
  if (imgElement.src.indexOf('default-cover.png') === -1) {
    imgElement.src = '/default-cover.png'; // 默认图路径（需确保存在）
  }
};

const formatDate = (datetime: string): string => {
  return new Date(datetime).toLocaleDateString()
}

const goToDetail = (id: string) => {
  router.push(`/product/${id}`)
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
:deep(.el-row) {
  display: flex !important;
  flex-wrap: wrap !important;
  width: 100% !important; /* 占满父容器 */
  margin: 0 -10px !important; /* 配合 gutter=20 */
}
.home-page {
  padding: 20px 0; /* 去掉左右内边距，由container控制 */
  background-color: #f5f5f5; /* 背景色铺满全屏 */
}

/* 新增容器：限制最大宽度并居中 */
.container {
  max-width: 1200px; /* 最大宽度，避免大屏幕上卡片过宽 */
  margin: 0 auto; /* 水平居中 */
  padding: 0 20px; /* 保留左右内边距 */
}

/* 搜索框样式 */
.search-container {
  margin-bottom: 20px;
  display: flex;
  justify-content: center;
}

.search-input {
  width: 100%;
  max-width: 600px;
}

.suggestion-item {
  padding: 5px 0;
}

.product-list {
  margin-bottom: 30px;
}

/* 增大卡片尺寸 */
.product-card {
  cursor: pointer;
  border: 1px solid #f0f0f0;
  border-radius: 10px;
  padding: 15px; /* 增加内边距 */
  transition: transform 0.3s ease; /* 优化hover动画 */
  margin-bottom: 20px;
}

.product-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

/* 增大图片尺寸 */
.product-image {
  width: 100%;
  height: 220px; /* 从160px增加到220px */
  object-fit: cover;
  border-radius: 8px;
  background-color: #f9f9f9;
}

.product-info {
  padding-top: 10px;
}

/* 增大文字尺寸 */
.product-title {
  font-size: 17px; /* 从15px增大 */
  font-weight: 500;
  margin-bottom: 8px;
  color: #333;
  line-height: 1.5;
  height: 42px; /* 固定高度，避免文字多少导致卡片高度不一 */
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2; /* 最多显示2行 */
  -webkit-box-orient: vertical;
}

.product-price {
  color: #e4393c;
  font-weight: bold;
  font-size: 14px;
  margin-bottom: 4px;
}

.product-time {
  font-size: 12px;
  color: #aaa;
  margin-bottom: 6px;
}

.product-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
}

.tag-item {
  font-size: 11px;
  color: #666;
  border-color: #ddd;
  border-radius: 8px;
  padding: 2px 6px;
}

.pagination {
  display: flex;
  justify-content: center;
  padding-top: 20px;
}

/* 加载更多按钮样式 */
.load-more {
  display: flex;
  justify-content: center;
  margin: 20px 0;
}
</style>

