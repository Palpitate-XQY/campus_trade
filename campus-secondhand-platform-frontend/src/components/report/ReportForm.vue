<template>
  <el-dialog v-model="dialogVisible" title="举报商品" width="500px">
    <el-form :model="form" label-width="80px" ref="formRef" :rules="rules">
      <el-form-item label="举报原因" prop="reason">
        <el-select v-model="form.reason" placeholder="请选择举报原因" style="width: 100%">
          <el-option label="虚假信息" value="fake" />
          <el-option label="违禁物品" value="prohibited" />
          <el-option label="侵权" value="copyright" />
          <el-option label="诈骗" value="fraud" />
          <el-option label="其他" value="other" />
        </el-select>
      </el-form-item>
      
      <el-form-item label="详细说明" prop="description">
        <el-input 
          v-model="form.description" 
          type="textarea" 
          :rows="4" 
          placeholder="请详细描述举报原因"
        />
      </el-form-item>
    </el-form>
    
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="submitReport" :loading="submitting">提交举报</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { createReportApi } from '@/api/report'

const props = defineProps<{
  productId: string
  visible: boolean
}>()

const emit = defineEmits(['update:visible', 'success'])

const dialogVisible = ref(props.visible)
const formRef = ref<FormInstance>()
const submitting = ref(false)

const form = reactive({
  productId: props.productId,
  reason: '',
  description: ''
})

const rules: FormRules = {
  reason: [{ required: true, message: '请选择举报原因', trigger: 'change' }],
  description: [{ required: true, message: '请输入详细说明', trigger: 'blur' }]
}

const submitReport = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        await createReportApi({
          productId: props.productId,
          reason: form.reason,
          description: form.description
        })
        ElMessage.success('举报已提交')
        dialogVisible.value = false
        emit('success')
      } catch (error) {
        ElMessage.error('提交失败，请重试')
      } finally {
        submitting.value = false
      }
    }
  })
}

watch(() => props.visible, (val) => {
  dialogVisible.value = val
})

watch(() => dialogVisible.value, (val) => {
  emit('update:visible', val)
  if (!val) {
    form.reason = ''
    form.description = ''
  }
})
</script>