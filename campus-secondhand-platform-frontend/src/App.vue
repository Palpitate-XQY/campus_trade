<!-- src/App.vue -->
<template>
  <MainLayout v-if="showLayout">
    <router-view v-slot="{ Component }">
      <component :is="Component" />
    </router-view>
  </MainLayout>
  <router-view v-else />
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import MainLayout from '@/layouts/MainLayout.vue'

const route = useRoute()

// 判断是否显示布局（登录页不显示导航栏）
const showLayout = computed(() => {
  return route.path !== '/login'
})
</script>

<style>
/* 全局样式 */
body {
  margin: 0;
  font-family: 'Segoe UI', 'Helvetica Neue', sans-serif;
  background-color: #f5f5f5;
}
</style>
