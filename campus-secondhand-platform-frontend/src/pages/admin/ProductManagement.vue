<template>
  <div class="product-management-page">
    <h2>商品管理</h2>
    
    <div class="filter-bar">
      <el-input
        v-model="keyword"
        placeholder="搜索商品标题"
        clearable
        @clear="handleFilterChange"
        @keyup.enter="handleFilterChange"
        style="width: 300px; margin-right: 10px"
      >
        <template #append>
          <el-button @click="handleFilterChange">
            <el-icon><Search /></el-icon>
          </el-button>
        </template>
      </el-input>
      
      <el-select v-model="statusFilter" placeholder="状态筛选" clearable @change="handleFilterChange" style="width: 150px; margin-right: 10px">
        <el-option label="待审核" value="pending" />
        <el-option label="已上架" value="available" />
        <el-option label="已下架" value="unavailable" />
      </el-select>
      
      <el-input
        v-model="sellerIdFilter"
        placeholder="卖家ID"
        clearable
        @clear="handleFilterChange"
        @keyup.enter="handleFilterChange"
        style="width: 150px"
      />
    </div>
    
    <el-table v-if="products.length > 0" :data="products" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="商品标题" />
      <el-table-column prop="price" label="价格">
        <template #default="{row}">
          ¥{{ row.price.toFixed(2) }}
        </template>
      </el-table-column>
      <el-table-column prop="sellerUsername" label="卖家" />
      <el-table-column prop="tags" label="标签">
        <template #default="{row}">
          <el-tag v-for="tag in row.tags" :key="tag" size="small" style="margin-right: 5px">
            {{ tag }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态">
        <template #default="{row}">
          <el-tag :type="getStatusType(row.status)">
            {{ getStatusLabel(row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="发布时间">
        <template #default="{row}">
          {{ formatDate(row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{row}">
          <el-button 
            v-if="row.status === 'pending'" 
            type="text" 
            @click="handleAudit(row, true)"
          >通过</el-button>
          <el-button 
            v-if="row.status === 'pending'" 
            type="text" 
            @click="handleAudit(row, false)"
          >拒绝</el-button>
          <el-button 
            type="text" 
            @click="handleDelete(row)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-empty v-else description="暂无商品数据" />
    
    <el-pagination
      v-if="total > 0"
      layout="prev, pager, next"
      :total="total"
      :page-size="pageSize"
      :current-page="currentPage"
      @current-change="handlePageChange"
      class="pagination"
    />
    
    <!-- 拒绝原因对话框 -->
    <el-dialog v-model="rejectDialogVisible" title="拒绝原因" width="500px">
      <el-form :model="rejectForm">
        <el-form-item label="拒绝原因" :label-width="'80px'">
          <el-input 
            v-model="rejectForm.reason" 
            type="textarea" 
            :rows="4" 
            placeholder="请输入拒绝原因"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="rejectDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="confirmReject">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import { getProductListApi, deleteProductApi, auditProductApi } from '@/api/admin'
import type { ProductAdminVO, ProductAuditDto } from '@/types/admin'

const products = ref<ProductAdminVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const keyword = ref('')
const statusFilter = ref('')
const sellerIdFilter = ref('')
const rejectDialogVisible = ref(false)
const rejectForm = ref({
  reason: ''
})
const currentProduct = ref<ProductAdminVO | null>(null)

const fetchProducts = async () => {
  try {
    const res = await getProductListApi(
      currentPage.value, 
      pageSize.value, 
      keyword.value || undefined, 
      statusFilter.value || undefined, 
      sellerIdFilter.value ? Number(sellerIdFilter.value) : undefined
    )
    products.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取商品列表失败')
  }
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchProducts()
}

const handleFilterChange = () => {
  currentPage.value = 1
  fetchProducts()
}

const handleDelete = (product: ProductAdminVO) => {
  ElMessageBox.confirm(
    `确定要删除商品 ${product.title} 吗？`,
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    try {
      await deleteProductApi(product.id)
      ElMessage.success('删除成功')
      fetchProducts()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

const handleAudit = (product: ProductAdminVO, approved: boolean) => {
  if (approved) {
    // 直接通过审核
    submitAudit(product.id, { approved: true, reason: '' })
  } else {
    // 打开拒绝原因对话框
    currentProduct.value = product
    rejectForm.value.reason = ''
    rejectDialogVisible.value = true
  }
}

const confirmReject = () => {
  if (!currentProduct.value) return
  if (!rejectForm.value.reason.trim()) {
    ElMessage.warning('请输入拒绝原因')
    return
  }
  
  submitAudit(currentProduct.value.id, {
    approved: false,
    reason: rejectForm.value.reason
  })
  rejectDialogVisible.value = false
}

const submitAudit = async (productId: number, data: ProductAuditDto) => {
  try {
    await auditProductApi(productId, data)
    ElMessage.success(data.approved ? '审核通过成功' : '审核拒绝成功')
    fetchProducts()
  } catch (error) {
    ElMessage.error('审核操作失败')
  }
}

const getStatusLabel = (status: string) => {
  const statusMap: Record<string, string> = {
    'pending': '待审核',
    'available': '已上架',
    'unavailable': '已下架'
  }
  return statusMap[status] || status
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, string> = {
    'pending': 'warning',
    'available': 'success',
    'unavailable': 'info'
  }
  return typeMap[status] || ''
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

onMounted(() => {
  fetchProducts()
})
</script>

<style scoped>
.product-management-page {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.filter-bar {
  display: flex;
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}
</style>