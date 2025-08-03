<template>
  <div class="no-permission">
    <el-result
      icon="error"
      title="无权限访问"
      sub-title="您没有权限访问此页面"
    >
      <template #extra>
        <el-button type="primary" @click="goBack">返回上一页</el-button>
      </template>
    </el-result>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

const goBack = () => {
  router.back()
}
</script>

<style scoped>
.no-permission {
  display: flex;
  justify-content: center;
  align-items: center;
  height: calc(100vh - 60px); /* 减去导航栏高度 */
  background-color: #f5f5f5;
}
</style>