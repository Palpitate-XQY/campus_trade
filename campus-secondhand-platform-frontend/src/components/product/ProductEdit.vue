<template>
  <div class="edit-page">
    <el-form :model="form" label-width="100px" ref="formRef">
      <el-form-item label="标题">
        <el-input v-model="form.title" />
      </el-form-item>

      <el-form-item label="描述">
        <el-input type="textarea" v-model="form.description" rows="5" />
      </el-form-item>

      <el-form-item label="价格">
        <el-input-number v-model="form.price" :min="0" />
      </el-form-item>

      <el-form-item label="校区">
        <el-select v-model="form.campusId">
          <el-option
              v-for="campus in campusOptions"
              :key="campus.id"
              :label="campus.name"
              :value="campus.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="标签">
        <el-select v-model="form.tags" multiple allow-create default-first-option>
          <el-option
              v-for="tag in tagOptions"
              :key="tag"
              :label="tag"
              :value="tag"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="图片">
        <el-upload
            action="/api/upload"
            list-type="picture-card"
            :on-success="handleUploadSuccess"
            :on-remove="handleRemove"
            :headers="uploadHeaders"
            :file-list="fileList"
            name="img"
        >
          <el-icon><Plus /></el-icon>
        </el-upload>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="submit">保存修改</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { getProductDetail, updateProductApi } from '@/api/product'
import { getCampusListApi } from '@/api/campus'
import { getTagListApi } from '@/api/tag'

const route = useRoute()
const router = useRouter()

const form = reactive({
  id: '', // 更新所需 ID
  title: '',
  description: '',
  price: 0,
  campusId: null,
  tags: [] as string[],
  images: [] as string[]
})

const formRef = ref()
const fileList = ref<any[]>([])

const token = ref(localStorage.getItem('token') || '')
const uploadHeaders = computed(() => ({
  Authorization: 'Bearer ' + token.value
}))

const campusOptions = ref<{ id: number; name: string }[]>([])
const tagOptions = ref<string[]>([])

const fetchFormData = async () => {
  const res = await getProductDetail(route.params.id as string)
  Object.assign(form, res.data)
  form.id = route.params.id
  fileList.value = (form.images || []).map((url: string) => ({
    name: url,
    url: url.startsWith('http') ? url : `http://localhost:8080${url}`
  }))
}

const fetchOptions = async () => {
  const campusRes = await getCampusListApi()
  campusOptions.value = campusRes.data
  const tagRes = await getTagListApi()
  tagOptions.value = tagRes.data.map(t => t.name)
}

const handleUploadSuccess = (res: any) => {
  if (res.code === 200) form.images.push(res.data)
}
const handleRemove = (file: any) => {
  form.images = form.images.filter(url => url !== file.response?.data)
}

const submit = async () => {
  await updateProductApi(form)
  ElMessage.success('商品更新成功')
  router.push(`/my/products`)
}

onMounted(() => {
  fetchFormData()
  fetchOptions()
})
</script>

<style scoped>
.edit-page {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
}
</style>
