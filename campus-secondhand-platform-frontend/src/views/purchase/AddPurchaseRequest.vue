<template>
  <div class="add-purchase-container">
    <h1>发布求购</h1>
    
    <el-form 
      ref="formRef"
      :model="form"
      :rules="rules"
      label-width="100px"
      class="purchase-form"
    >
      <el-form-item label="标题" prop="title">
        <el-input v-model="form.title" placeholder="请输入求购标题" maxlength="50" show-word-limit />
      </el-form-item>
      
      <el-form-item label="描述" prop="description">
        <el-input 
          v-model="form.description" 
          type="textarea" 
          :rows="4" 
          placeholder="请详细描述您想求购的物品" 
          maxlength="500" 
          show-word-limit 
        />
      </el-form-item>
      
      <el-form-item label="期望价格" prop="price">
        <el-input-number 
          v-model="form.price" 
          :min="0" 
          :precision="2" 
          :step="10" 
          style="width: 200px"
        />
      </el-form-item>
      
      <el-form-item label="校区" prop="campusId">
        <el-select v-model="form.campusId" placeholder="请选择校区">
          <el-option label="主校区" :value="1" />
          <el-option label="南校区" :value="2" />
          <el-option label="北校区" :value="3" />
        </el-select>
      </el-form-item>
      
      <el-form-item label="标签" prop="tags">
        <el-select
          v-model="form.tags"
          multiple
          filterable
          allow-create
          default-first-option
          placeholder="请选择或创建标签"
        >
          <el-option v-for="tag in commonTags" :key="tag" :label="tag" :value="tag" />
        </el-select>
      </el-form-item>
      
      <el-form-item>
        <el-button type="primary" @click="submitForm" :loading="submitting">发布求购</el-button>
        <el-button @click="$router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { addPurchaseRequestApi } from '@/api/purchase'
import type { PurchaseRequestDto } from '@/types/purchase'

const router = useRouter()
const formRef = ref<FormInstance>()
const submitting = ref(false)

const form = reactive<PurchaseRequestDto>({
  title: '',
  description: '',
  price: 0,
  campusId: 1, // 默认主校区
  tags: []
})

const rules = reactive<FormRules>({
  title: [
    { required: true, message: '请输入求购标题', trigger: 'blur' },
    { min: 2, max: 50, message: '标题长度应在2-50个字符之间', trigger: 'blur' }
  ],
  description: [
    { required: true, message: '请输入求购描述', trigger: 'blur' },
    { min: 10, max: 500, message: '描述长度应在10-500个字符之间', trigger: 'blur' }
  ],
  price: [
    { required: true, message: '请输入期望价格', trigger: 'blur' },
    { type: 'number', min: 0, message: '价格不能小于0', trigger: 'blur' }
  ],
  campusId: [
    { required: true, message: '请选择校区', trigger: 'change' }
  ],
  tags: [
    { required: true, message: '请至少选择一个标签', trigger: 'change' },
    { type: 'array', min: 1, max: 5, message: '标签数量应在1-5个之间', trigger: 'change' }
  ]
})

// 常用标签
const commonTags = [
  '电子产品', '书籍', '服装', '家具', '自行车', '运动器材', '化妆品', '乐器', '票券', '其他'
]

const submitForm = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        await addPurchaseRequestApi(form)
        ElMessage.success('求购信息发布成功')
        router.push('/my-purchase-requests')
      } catch (error) {
        ElMessage.error('发布失败，请重试')
      } finally {
        submitting.value = false
      }
    }
  })
}
</script>

<style scoped>
.add-purchase-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.purchase-form {
  margin-top: 20px;
  background-color: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
</style>