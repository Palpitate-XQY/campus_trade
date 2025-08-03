<!-- src/pages/auth/LoginPage.vue -->
<template>
  <div class="login-page">
    <h2 class="title">用户登录</h2>
    <LoginForm @login-success="handleLoginSuccess" />
  </div>
</template>

<script setup lang="ts">
import LoginForm from '@/components/auth/LoginForm.vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

function handleLoginSuccess() {
  const redirect = route.query.redirect as string || '/'
  router.push(redirect)
}
</script>

<style scoped>
.login-page {
  max-width: 400px;
  margin: 100px auto;
  padding: 30px;
  border: 1px solid #eee;
  border-radius: 8px;
  background-color: #fff;
}
.title {
  text-align: center;
  margin-bottom: 20px;
}
</style>
