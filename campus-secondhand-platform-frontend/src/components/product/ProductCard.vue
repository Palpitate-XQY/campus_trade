<template>
  <el-card class="product-card" shadow="hover">



    <router-link :to="`/product/${product.id}`" class="product-link">
      <img
          :src="product.cover || defaultCover"
          alt="商品封面"
          class="cover-image"
          @error="handleImageError"
      />
      <div class="product-info">
        <h4 class="title">{{ product.title }}</h4>
        <div class="price">￥{{ product.price }}</div>
        <div class="tags">
          <el-tag
              v-for="tag in product.tags"
              :key="tag"
              size="small"
              type="info"
              effect="plain"
          >
            {{ tag }}
          </el-tag>
        </div>
        <div class="date">
          {{ formatDate(product.createdAt) }}
        </div>
      </div>
    </router-link>
    <div v-if="showActions" class="card-actions">
      <el-button size="small" @click="editProduct">编辑</el-button>
      <el-button size="small" type="danger" @click="deleteProduct">删除</el-button>
    </div>
  </el-card>
</template>

<script setup lang="ts">
import type { ProductVO } from '@/types/product'
import defaultCover from '@/assets/default-cover.png'
import { formatDate } from '@/utils/format'
import { deleteFavoriteApi } from '@/api/favorite'
import { ElMessage, ElMessageBox } from 'element-plus'
import {StarFilled} from "@element-plus/icons-vue";
import router from "@/router";
import {deleteProductApi} from "@/api/product.ts";

const props = defineProps<{
  product: ProductVO
  showActions?: boolean
}>()

const emit = defineEmits<{
  (e: 'refresh'): void
}>()
const handleImageError = (e: Event) => {
  const img = e.target as HTMLImageElement
  if (img.src !== defaultCover) {
    img.src = defaultCover
  }
}
function editProduct() {
  // 跳转到编辑页面，例如：

  router.push(`/product/edit/${props.product.id}`)
}

async function deleteProduct() {
  ElMessageBox.confirm('确认删除该商品？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    const res = await deleteProductApi(props.product.id)
    if (res.code === 200) {
      ElMessage.success('删除成功')
      // 通知父组件刷新
      emit('deleted')
    }
  })
}

const onUnfavorite = async () => {
  try {

    await deleteFavoriteApi(props.product.id)

    emit('refresh')
  } catch (e) {
    // 取消或失败不处理
  }
}
</script>

<style scoped>

.product-card {
  width: 260px;
  margin: 10px;
  position: relative;
}
.cover-image {
  width: 100%;
  height: 160px;
  object-fit: cover;
}
.product-info {
  padding: 10px;
}
.title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 4px;
}
.price {
  color: #f56c6c;
  font-weight: bold;
}
.tags {
  margin-top: 6px;
}
.date {
  font-size: 12px;
  color: #888;
  margin-top: 6px;
}
.product-link {
  text-decoration: none;
  color: inherit;
  display: block;
}
.cancel-btn {
  position: absolute;
  top: 10px;
  right: 10px;
  z-index: 10;
}
</style>
