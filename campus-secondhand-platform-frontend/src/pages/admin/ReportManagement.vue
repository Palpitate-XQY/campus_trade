<template>
  <div class="report-management-page">
    <h2>举报管理</h2>
    
    <div class="filter-bar">
      <el-select v-model="statusFilter" placeholder="状态筛选" clearable @change="handleFilterChange">
        <el-option label="待处理" value="pending" />
        <el-option label="已处理" value="processed" />
      </el-select>
    </div>
    
    <el-table v-if="reports.length > 0" :data="reports" style="width: 100%">
      <el-table-column prop="productTitle" label="商品标题" />
      <el-table-column prop="reason" label="举报原因">
        <template #default="{row}">
          <el-tag :type="getReasonType(row.reason)">{{ getReasonLabel(row.reason) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态">
        <template #default="{row}">
          <el-tag :type="row.status === 'pending' ? 'warning' : 'success'">
            {{ row.status === 'pending' ? '待处理' : '已处理' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="举报时间">
        <template #default="{row}">
          {{ formatDate(row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作">
        <template #default="{row}">
          <el-button type="text" @click="viewDetail(row)">查看</el-button>
          <el-button 
            v-if="row.status === 'pending'" 
            type="text" 
            @click="handleReport(row)"
          >处理</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-empty v-else description="暂无举报记录" />
    
    <el-pagination
      v-if="total > 0"
      layout="prev, pager, next"
      :total="total"
      :page-size="pageSize"
      :current-page="currentPage"
      @current-change="handlePageChange"
      class="pagination"
    />
    
    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="举报详情" width="500px">
      <div v-if="currentReport" class="report-detail">
        <p><strong>商品：</strong>{{ currentReport.productTitle }}</p>
        <p><strong>举报原因：</strong>{{ getReasonLabel(currentReport.reason) }}</p>
        <p><strong>详细说明：</strong>{{ currentReport.description }}</p>
        <p><strong>举报时间：</strong>{{ formatDate(currentReport.createdAt) }}</p>
        <p><strong>状态：</strong>
          <el-tag :type="currentReport.status === 'pending' ? 'warning' : 'success'">
            {{ currentReport.status === 'pending' ? '待处理' : '已处理' }}
          </el-tag>
        </p>
        <template v-if="currentReport.status === 'processed'">
          <p><strong>处理时间：</strong>{{ formatDate(currentReport.processedAt || '') }}</p>
          <p><strong>处理人：</strong>{{ currentReport.processorName }}</p>
          <p><strong>处理结果：</strong>{{ currentReport.processorComment }}</p>
        </template>
      </div>
    </el-dialog>
    
    <!-- 处理对话框 -->
    <el-dialog v-model="processVisible" title="处理举报" width="500px">
      <el-form v-if="currentReport" :model="processForm" label-width="80px">
        <el-form-item label="处理意见">
          <el-input 
            v-model="processForm.comment" 
            type="textarea" 
            :rows="4" 
            placeholder="请输入处理意见"
          />
        </el-form-item>
        
        <el-form-item label="处理操作">
          <el-radio-group v-model="processForm.action">
            <el-radio label="ignore">忽略举报</el-radio>
            <el-radio label="warn">警告卖家</el-radio>
            <el-radio label="remove">下架商品</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="processVisible = false">取消</el-button>
        <el-button type="primary" @click="submitProcess" :loading="submitting">确认处理</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getAllReportsApi, processReportApi } from '@/api/report'
import type { ReportVO } from '@/types/report'

const reports = ref<ReportVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const statusFilter = ref('')
const detailVisible = ref(false)
const processVisible = ref(false)
const currentReport = ref<ReportVO | null>(null)
const submitting = ref(false)

const processForm = ref({
  comment: '',
  action: 'ignore'
})

const fetchReports = async () => {
  try {
    const res = await getAllReportsApi(currentPage.value, pageSize.value, statusFilter.value || undefined)
    reports.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取举报列表失败')
  }
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchReports()
}

const handleFilterChange = () => {
  currentPage.value = 1
  fetchReports()
}

const viewDetail = (report: ReportVO) => {
  currentReport.value = report
  detailVisible.value = true
}

const handleReport = (report: ReportVO) => {
  currentReport.value = report
  processForm.value = {
    comment: '',
    action: 'ignore'
  }
  processVisible.value = true
}

const submitProcess = async () => {
  if (!currentReport.value) return
  
  submitting.value = true
  try {
    await processReportApi(
      currentReport.value.id, 
      processForm.value.comment, 
      processForm.value.action
    )
    ElMessage.success('处理成功')
    processVisible.value = false
    fetchReports()
  } catch (error) {
    ElMessage.error('处理失败')
  } finally {
    submitting.value = false
  }
}

const getReasonLabel = (reason: string) => {
  const reasonMap: Record<string, string> = {
    'fake': '虚假信息',
    'prohibited': '违禁物品',
    'copyright': '侵权',
    'fraud': '诈骗',
    'other': '其他'
  }
  return reasonMap[reason] || reason
}

const getReasonType = (reason: string) => {
  const typeMap: Record<string, string> = {
    'fake': 'warning',
    'prohibited': 'danger',
    'copyright': 'info',
    'fraud': 'danger',
    'other': ''
  }
  return typeMap[reason] || ''
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

onMounted(() => {
  fetchReports()
})
</script>

<style scoped>
.report-management-page {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}

.filter-bar {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.report-detail p {
  margin-bottom: 10px;
}
</style>