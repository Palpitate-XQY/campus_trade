<template>
  <div class="user-management-page">
    <h2>用户管理</h2>
    
    <div class="filter-bar">
      <el-input
        v-model="keyword"
        placeholder="搜索用户名/昵称/邮箱"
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
      
      <el-select v-model="statusFilter" placeholder="状态筛选" clearable @change="handleFilterChange" style="width: 150px">
        <el-option label="正常" value="active" />
        <el-option label="禁用" value="disabled" />
      </el-select>
    </div>
    
    <el-table v-if="users.length > 0" :data="users" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="nickname" label="昵称" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="isVerified" label="认证状态">
        <template #default="{row}">
          <el-tag :type="row.isVerified === 1 ? 'success' : 'info'">
            {{ row.isVerified === 1 ? '已认证' : '未认证' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态">
        <template #default="{row}">
          <el-tag :type="row.status === 'active' ? 'success' : 'danger'">
            {{ row.status === 'active' ? '正常' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="注册时间">
        <template #default="{row}">
          {{ formatDate(row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{row}">
          <el-button type="text" @click="viewDetail(row)">查看</el-button>
          <el-button 
            v-if="row.status === 'active'" 
            type="text" 
            @click="handleDisableUser(row)"
          >禁用</el-button>
          <el-button 
            v-else 
            type="text" 
            @click="handleEnableUser(row)"
          >启用</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <el-empty v-else description="暂无用户数据" />
    
    <el-pagination
      v-if="total > 0"
      layout="prev, pager, next"
      :total="total"
      :page-size="pageSize"
      :current-page="currentPage"
      @current-change="handlePageChange"
      class="pagination"
    />
    
    <!-- 用户详情对话框 -->
    <el-dialog v-model="detailVisible" title="用户详情" width="500px">
      <div v-if="currentUser" class="user-detail">
        <p><strong>ID：</strong>{{ currentUser.id }}</p>
        <p><strong>用户名：</strong>{{ currentUser.username }}</p>
        <p><strong>昵称：</strong>{{ currentUser.nickname }}</p>
        <p><strong>邮箱：</strong>{{ currentUser.email }}</p>
        <p><strong>认证状态：</strong>
          <el-tag :type="currentUser.isVerified === 1 ? 'success' : 'info'">
            {{ currentUser.isVerified === 1 ? '已认证' : '未认证' }}
          </el-tag>
        </p>
        <p><strong>状态：</strong>
          <el-tag :type="currentUser.status === 'active' ? 'success' : 'danger'">
            {{ currentUser.status === 'active' ? '正常' : '禁用' }}
          </el-tag>
        </p>
        <p><strong>注册时间：</strong>{{ formatDate(currentUser.createdAt) }}</p>
        <p><strong>发布商品数：</strong>{{ currentUser.productCount || 0 }}</p>
        <p><strong>被举报次数：</strong>{{ currentUser.reportCount || 0 }}</p>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import { getUserListApi, getUserDetailApi, disableUserApi, enableUserApi } from '@/api/admin'
import type { UserAdminVO, UserDetailAdminVO } from '@/types/admin'

const users = ref<UserAdminVO[]>([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const keyword = ref('')
const statusFilter = ref('')
const detailVisible = ref(false)
const currentUser = ref<UserDetailAdminVO | null>(null)

const fetchUsers = async () => {
  try {
    const res = await getUserListApi(
      currentPage.value, 
      pageSize.value, 
      keyword.value || undefined, 
      statusFilter.value || undefined
    )
    users.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    ElMessage.error('获取用户列表失败')
  }
}

const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchUsers()
}

const handleFilterChange = () => {
  currentPage.value = 1
  fetchUsers()
}

const viewDetail = async (user: UserAdminVO) => {
  try {
    const res = await getUserDetailApi(user.id)
    currentUser.value = res.data
    detailVisible.value = true
  } catch (error) {
    ElMessage.error('获取用户详情失败')
  }
}

const handleDisableUser = (user: UserAdminVO) => {
  ElMessageBox.confirm(
    `确定要禁用用户 ${user.username} 吗？`,
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    try {
      await disableUserApi(user.id)
      ElMessage.success('禁用成功')
      fetchUsers()
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const handleEnableUser = (user: UserAdminVO) => {
  ElMessageBox.confirm(
    `确定要启用用户 ${user.username} 吗？`,
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    try {
      await enableUserApi(user.id)
      ElMessage.success('启用成功')
      fetchUsers()
    } catch (error) {
      ElMessage.error('操作失败')
    }
  }).catch(() => {})
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

onMounted(() => {
  fetchUsers()
})
</script>

<style scoped>
.user-management-page {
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

.user-detail p {
  margin-bottom: 10px;
}
</style>