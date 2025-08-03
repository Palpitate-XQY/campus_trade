<template>
  <div class="user-profile">
    <!-- 用户信息卡片 -->
    <el-card class="user-info-card">
      <div class="user-info">
        <el-upload
            class="avatar-uploader"
            action="/api/upload"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            :headers="uploadHeaders"
            name="img"
        >
          <el-avatar :src="user.avatarUrl" size="large" />
        </el-upload>
        <div class="info-text">
          <el-input v-model="user.nickname" size="small" placeholder="昵称" />
          <p class="email">{{ user.email }}</p>
        </div>
      </div>
      <div class="info-actions">
        <el-button size="small" type="primary" @click="updateUserInfo">保存修改</el-button>
        <el-button size="small" type="warning" @click="dialogVisible = true">修改密码</el-button>
      </div>
    </el-card>

    <!-- 功能模块 -->
    <!-- 在功能模块卡片中添加 -->
    <el-card class="user-section-card">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-button block @click="goTo('my-products')">我的发布</el-button>
        </el-col>
        <el-col :span="12">
          <el-button block @click="goTo('Favorite')">我的收藏</el-button>
        </el-col>
        <el-col :span="12" class="mt-2">
          <el-button block @click="goTo('MyReports')">我的举报</el-button>
        </el-col>
        <el-col :span="12" class="mt-2">
          <el-button block type="danger" @click="logout">退出登录</el-button>
        </el-col>
      </el-row>
    </el-card>

    <!-- 修改密码弹窗 -->
    <el-dialog v-model="dialogVisible" title="修改密码" width="400px">
      <el-form :model="passwordForm" label-width="100px">
        <el-form-item label="原密码">
          <el-input v-model="passwordForm.oldPassword" type="password" />
        </el-form-item>
        <el-form-item label="新密码">
          <el-input v-model="passwordForm.newPassword" type="password" />
        </el-form-item>
        <el-form-item label="确认新密码">
          <el-input v-model="passwordForm.confirmPassword" type="password" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="updatePassword">确认修改</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getUserInfoApi, updateUserInfoApi, updateUserPasswordApi } from '@/api/user'

const router = useRouter()

// 用户信息
const user = ref({
  avatarUrl: '',
  nickname: '',
  email: ''
})

// 密码修改表单
const passwordForm = ref({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const dialogVisible = ref(false)

onMounted(async () => {
  const res = await getUserInfoApi()
  if (res.code === 200) {
    Object.assign(user.value, res.data)
  }
})

const token = ref(localStorage.getItem('token') || '')
const uploadHeaders = computed(() => ({
  Authorization: 'Bearer ' + token.value,
}))

function handleAvatarSuccess(res: any) {
  if (res.code === 200) {
    user.value.avatar = res.data
    ElMessage.success('头像上传成功')
  }
}

async function updateUserInfo() {
  const res = await updateUserInfoApi({
    nickname: user.value.nickname,
    avatar: user.value.avatar
  })
  if (res.code === 200) {
    ElMessage.success('用户信息已更新')
  }
}

async function updatePassword() {
  if (passwordForm.value.newPassword !== passwordForm.value.confirmPassword) {
    ElMessage.warning('两次密码不一致')
    return
  }
  const res = await updateUserPasswordApi(passwordForm.value)
  if (res.code === 200) {
    ElMessage.success('密码修改成功')
    dialogVisible.value = false
    passwordForm.value = { oldPassword: '', newPassword: '', confirmPassword: '' }
  }
}

function goTo(routeName: string) {
  router.push({ name: routeName })
}

function logout() {
  localStorage.removeItem('token')
  router.push({ name: 'Login' })
}
</script>

<style scoped>
.user-profile {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
}
.user-info {
  display: flex;
  align-items: center;
}
.avatar-uploader {
  margin-right: 16px;
  cursor: pointer;
}
.info-text {
  flex: 1;
}
.email {
  color: #999;
  font-size: 13px;
  margin-top: 4px;
}
.info-actions {
  margin-top: 16px;
  display: flex;
  gap: 10px;
}
.mt-2 {
  margin-top: 16px;
}
</style>
