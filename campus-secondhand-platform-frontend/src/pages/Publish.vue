<template>
  <div class="publish-page">
    <el-form :model="form" label-width="100px" ref="formRef">
      <el-form-item label="标题">
        <el-input v-model="form.title" placeholder="请输入商品标题" />
      </el-form-item>

      <el-form-item label="描述">
        <el-input type="textarea" v-model="form.description" rows="5" placeholder="请输入商品描述" />
      </el-form-item>

      <el-form-item label="价格">
        <el-input-number v-model="form.price" :min="0" />
      </el-form-item>

      <el-form-item label="校区">
        <el-select v-model="form.campusId" placeholder="请选择校区">
          <el-option
              v-for="campus in campusOptions"
              :key="campus.id"
              :label="campus.name"
              :value="campus.id" />
        </el-select>
      </el-form-item>

<!--      <el-form-item label="标签">-->
<!--        <el-select v-model="form.tags" multiple placeholder="请选择标签">-->
<!--          <el-option v-for="tag in tagOptions"-->
<!--                     :key="tag.id"-->
<!--                     :label="tag.name"-->
<!--                     :value="tag.name"  />-->
<!--        </el-select>-->
<!--      </el-form-item>-->
      <!-- 标签选择器：支持选择和自定义输入 -->
      <el-form-item label="标签">
        <el-select
            v-model="form.tags"
            multiple
            placeholder="请选择或输入标签"
            allow-create
            filterable
            :reserve-keyword="true"
        >

        <el-option
            v-for="tag in tagOptions"
            :key="tag.id"
            :label="tag.name"
            :value="tag.name"
        />
        </el-select>
      </el-form-item>

      <el-form-item label="图片">
        <el-upload
            action="/api/upload"
            list-type="picture-card"
            :on-success="handleUploadSuccess"
            :on-remove="handleRemove"
            :limit="5"
            :headers="uploadHeaders"
            name="img"
        >
          <el-icon><Plus /></el-icon>
        </el-upload>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="submit">发布商品</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import {ref, reactive, onMounted, computed} from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { addProductApi } from '@/api/product'
import {number} from "yup";
import {getCampusListApi} from "@/api/campus.ts";
import {getTagListApi} from "@/api/tag.ts";
import router from "@/router";

const form = reactive({
  title: '',
  description: '',
  price: 0,
  campusId: null,
  tags: [] as string[],
  images: [] as string[]
})

const formRef = ref()

const token =ref(localStorage.getItem('token')||'')

const uploadHeaders=computed(()=>({
  Authorization: 'Bearer ' + token.value,
}))

const campusOptions = ref<{id: string,name: string}[]>([])

const tagOptions = ref<{ id: string; name: string }[]>([])

async function loadCampus(){
  try {
    const res = await getCampusListApi()
    if(res.code === 200){
      campusOptions.value=res.data
    }
  }catch (err){
    console.error("加载校区失败")
  }
}

async function loadTags(){
  try {
    const res=await getTagListApi()
    if(res.code === 200){
      tagOptions.value=res.data
      console.log(tagOptions.value)
    }
  }catch (err){
    console.error("加载标签失败")
  }
}
function handleUploadSuccess(response: any) {
  if (response.code === 200 && response.data) {
    form.images.push(response.data)
  } else {
    console.log("上传失败")
  }
}

function handleRemove(file: any) {
  const index = form.images.findIndex(img => img === file.response?.data)
  if (index !== -1) {
    form.images.splice(index, 1)
  }
}

async function submit() {
  try {
    await addProductApi(form)
    console.log("成功")
    formRef.value?.resetFields()
    ElMessage.success('商品添加成功')
    router.push(`/my/products`)
  } catch (err) {
    console.log(err)
  }
}

onMounted(()=>{
  loadCampus()
  loadTags()
})
</script>

<style scoped>
.publish-page {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
}
</style>
