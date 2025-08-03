<template>
  <div class="navbar">
    <div class="container">
      <div class="logo" @click="goToHome">校园二手交易平台</div>
      <div class="nav-links">
        <router-link to="/" class="nav-item">首页</router-link>
        <template v-if="isLoggedIn">
          <router-link to="/my" class="nav-item">个人中心</router-link>
          <router-link to="/my/products" class="nav-item">我的发布</router-link>
          <router-link to="/favorite" class="nav-item">我的收藏</router-link>
          <router-link to="/publish" class="nav-item">发布商品</router-link>
          <router-link to="/notifications" class="nav-item">我的通知</router-link>
          <router-link to="/my-reports" class="nav-item">我的举报</router-link>
          <span class="nav-item" @click="logout">退出登录</span>
        </template>
        <template v-else>
          <router-link to="/login" class="nav-item">登录</router-link>
        </template>
        <!-- 管理员菜单 -->
        <template v-if="isAdmin">
          <el-dropdown>
            <span class="nav-item admin-menu">
              管理菜单 <el-icon><arrow-down /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="goToAdmin('/admin/reports')">举报管理</el-dropdown-item>
                <!-- 可以添加更多管理菜单项 -->
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/userStore'
import { ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()

const isLoggedIn = computed(() => !!userStore.token)
const isAdmin = computed(() => userStore.user?.role === 'ADMIN')

const goToHome = () => {
  router.push('/')
}

const goToAdmin = (path: string) => {
  router.push(path)
}

const logout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.navbar {
  background-color: #409EFF;
  color: white;
  padding: 0;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 60px;
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  cursor: pointer;
}

.nav-links {
  display: flex;
  align-items: center;
}

.nav-item {
  color: white;
  margin-left: 20px;
  text-decoration: none;
  cursor: pointer;
  font-size: 0.9rem;
  transition: opacity 0.3s;
}

.nav-item:hover {
  opacity: 0.8;
}

.admin-menu {
  display: flex;
  align-items: center;
}

.admin-menu .el-icon {
  margin-left: 5px;
}
</style>