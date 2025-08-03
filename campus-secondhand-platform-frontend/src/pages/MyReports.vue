<template>
  <div class="my-reports-page">
    <h2>我的举报</h2>
    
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
            {{ row.status === 'pending' ? '处理中' : '已处理' }}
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
          <el-button type="text" @click="viewDetail(row)">查看详情</el-button>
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
            {{ currentReport.status === 'pending' ? '处理中' : '已处理' }}
          </el-tag>
        </p>
        <template v-if="currentReport.status === 'processed'">
          <p><strong>处理时间：</strong>{{ formatDate(currentReport.processedAt || '') }}</p>
          <p><strong>处理人：</strong>{{ currentReport.processorName }}</p>
          <p><strong>处理结果：</strong>{{ currentReport.processorComment }}</p>
        </template>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getMyReportsApi } from '@/api/report'
import type { ReportVO } from '@/types/report'

const reports = ref<ReportVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const detailVisible = ref(false)
const currentReport = ref<ReportVO | null>(null)

const fetchReports = async () => {
  try {
    const res = await getMyReportsApi(currentPage.value, pageSize.value)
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

const viewDetail = (report: ReportVO) => {
  currentReport.value = report
  detailVisible.value = true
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
.my-reports-page {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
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