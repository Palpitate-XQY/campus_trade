<template>
  <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
    <el-form-item label="用户名" prop="username">
      <el-input v-model="form.username" placeholder="请输入用户名" />
    </el-form-item>
    <el-form-item label="密码" prop="password">
      <el-input v-model="form.password" placeholder="请输入密码" show-password />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" :loading="loading" @click="onSubmit" style="width: 100%">
        登录
      </el-button>
    </el-form-item>
  </el-form>
</template>


<script setup lang="ts">
import { ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { loginApi } from '@/api/auth'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/userStore'
import { useRouter } from 'vue-router'
const router = useRouter()

const emit = defineEmits(['login-success'])

const formRef = ref<FormInstance>()
const loading = ref(false)
const form = ref({
  username: '',
  password: ''
})

const rules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const userStore = useUserStore()

const onSubmit = async () => {
  loading.value = true

  try {
    await formRef.value?.validate()
  } catch (validationError) {
    loading.value = false
    return
  }

  try {
    const res = await loginApi(form.value)
    userStore.setToken(res.data.token)
    userStore.setUserInfo(res.data.user)
    ElMessage.success('登录成功')
    console.log('准备跳转至首页') // 新增日志
    router.push('/')
  } catch (err: any) {
    ElMessage.error(err?.response?.data?.message || err?.message || '登录失败')
  } finally {
    loading.value = false
  }
}

</script>
