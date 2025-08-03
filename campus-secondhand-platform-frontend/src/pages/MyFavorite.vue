<template>
  <div class="favorite-page">
    <h2>我的收藏</h2>

    <div v-if="favorites.length" class="card-grid">
      <ProductCard v-for="item in favorites" :key="item.id" :product="item" />
    </div>

    <el-empty v-else description="暂无收藏商品" />

    <!-- 添加加载更多按钮 -->
    <div class="load-more" v-if="hasMore">
      <el-button type="primary" :loading="loading" @click="loadMore">加载更多</el-button>
    </div>

    <div class="pagination">
      <el-pagination
          background
          layout="prev, pager, next"
          :page-size="pageSize"
          :total="total"
          v-model:current-page="currentPage"
          @current-change="fetchFavorites"
      />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { getMyFavoriteListApi } from '@/api/favorite'
import type { ProductVO } from '@/types/product'
import ProductCard from "@/components/product/ProductCard.vue";

const favorites = ref<ProductVO[]>([])
const currentPage = ref(1)
const pageSize = 8
const total = ref(0)
const loading = ref(false)

// 计算是否还有更多数据可加载
const hasMore = computed(() => {
  return favorites.value.length < total.value
})

const fetchFavorites = async (resetList = true) => {
  loading.value = true
  try {
    const res = await getMyFavoriteListApi(currentPage.value, pageSize)
    if (resetList) {
      favorites.value = res.data.records
    } else {
      // 追加数据而不是替换
      favorites.value = [...favorites.value, ...res.data.records]
    }
    total.value = res.data.total
  } catch (error) {
    console.error('获取收藏列表失败', error)
  } finally {
    loading.value = false
  }
}

// 加载更多收藏
const loadMore = async () => {
  if (loading.value || !hasMore.value) return
  
  currentPage.value += 1
  await fetchFavorites(false) // 传入false表示不重置列表，而是追加数据
}

onMounted(() => fetchFavorites())
</script>

<style scoped>
.favorite-page {
  padding: 20px;
}
.card-grid {
  display: flex;
  flex-wrap: wrap;
}
.pagination {
  margin-top: 20px;
  text-align: center;
}

/* 加载更多按钮样式 */
.load-more {
  display: flex;
  justify-content: center;
  margin: 20px 0;
}
</style>
