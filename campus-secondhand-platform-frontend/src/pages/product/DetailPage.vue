<template>
  <div class="product-detail-page">
    <el-card class="detail-card">
      <div class="detail-main">
        <!-- 左侧图片 -->
        <div class="image-preview">
          <!-- 将img标签替换为el-image组件 -->
          <el-image
              :src="resolveImageUrl(product.images?.[0] || product.cover)"
              alt="商品图片"
              @error="handleImageError"
              :preview-src-list="product.images?.map(img => resolveImageUrl(img)) || [resolveImageUrl(product.cover)]"
              :initial-index="0"
              fit="cover"
          />
        </div>

        <!-- 右侧信息 -->
        <div class="info">
          <h2 class="title">{{ product.title }}</h2>
          <p class="price">￥{{ product.price }}</p>
          <p class="time">发布时间：{{ formatDate(product.createdAt) }}</p>
          <div class="tags">
            <el-tag v-for="tag in product.tags" :key="tag" size="small">{{ tag }}</el-tag>
          </div>
          <p class="desc" v-if="product.description">描述：{{ product.description }}</p>

          <div class="user-info">
            <el-avatar :src="resolveImageUrl(product.seller?.avatarUrl)" size="small" @error="handleImageError"/>
            <span class="nickname">{{ product.seller?.nickname }}</span>
          </div>

          <!-- 在actions div中添加举报按钮 -->
          <div class="actions">
            <el-button
                :type="isFavorite ? 'danger' : 'primary'"
                size="small"
                @click="toggleFavorite"
            >
              {{ isFavorite ? '取消收藏' : '收藏' }}
            </el-button>
            <el-button type="info" size="small">留言</el-button>
            <el-button type="danger" size="small" @click="showReportDialog = true">举报</el-button>
          </div>

          <!-- 在template末尾添加举报表单组件 -->
          <ReportForm 
            v-if="product.id" 
            :product-id="product.id" 
            v-model:visible="showReportDialog"
            @success="handleReportSuccess"
          />

        </div>
      </div>
    </el-card>
    <MessageList :product-id="product.id" />
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import { getProductDetail } from '@/api/product.ts'
import type { ProductDetailVO } from '@/types/product.ts'
import MessageList from "@/components/message/MessageList.vue";
import {addFavoriteApi, deleteFavoriteApi, isFavoriteApi} from '@/api/favorite.ts'
const route = useRoute()
const product = ref<ProductDetailVO>({} as ProductDetailVO)
const isFavorite = ref(false)
// 导入举报表单组件
import ReportForm from '@/components/report/ReportForm.vue'

// 添加举报相关状态
const showReportDialog = ref(false)

// 处理举报成功
const handleReportSuccess = () => {
  ElMessage.success('举报已提交，我们会尽快处理')
}
const checkIsFavorite = async () => {
  const res = await isFavoriteApi(product.value.id)
  isFavorite.value = res.data
}

const toggleFavorite = async () => {
  if (isFavorite.value) {
    await deleteFavoriteApi(product.value.id)
  } else {
    await addFavoriteApi(product.value.id)
  }
  checkIsFavorite()
}
const fetchData = async () => {
  const id = route.params.id as string
  const res = await getProductDetail(id)
  product.value = res.data
  console.log(product.value.id)
}

const resolveImageUrl = (path: string | null): string => {
  console.log(path)
  if (!path) return '/default-cover.png'
  return path
}

const handleImageError = (e: Event) => {
  const img = e.target as HTMLImageElement
  const defaultImg = '/default-cover.png';

  // 避免重复设置相同的默认图导致无限循环
  if (img.src !== defaultImg) {
    // 先移除事件监听防止重复触发
    img.removeEventListener('error', handleImageError);
    img.src = defaultImg;
  }
}

const formatDate = (datetime: string) => {
  return new Date(datetime).toLocaleString()
}

onMounted(() => {
  fetchData().then(checkIsFavorite)
})
</script>

<style scoped>
.product-detail-page {
  max-width: 1000px;
  margin: 20px auto;
  padding: 0 20px;
}

.detail-card {
  padding: 20px;
}

.detail-main {
  display: flex;
  gap: 30px;
  flex-wrap: wrap;
}

.image-preview img {
  width: 300px;
  height: 300px;
  object-fit: cover;
  border-radius: 8px;
  background-color: #f2f2f2;
}

.info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.title {
  font-size: 22px;
  font-weight: bold;
  color: #333;
}

.price {
  color: #e4393c;
  font-size: 20px;
  font-weight: 600;
}

.time {
  font-size: 12px;
  color: #888;
}

.tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.desc {
  font-size: 14px;
  color: #555;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 10px;
  font-size: 13px;
  color: #666;
}

.actions {
  margin-top: 15px;
  display: flex;
  gap: 10px;
}
</style>
