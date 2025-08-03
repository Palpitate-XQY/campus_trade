import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { 
  StatisticsOverviewVO, 
  UserAdminVO, 
  UserDetailAdminVO, 
  ProductAdminVO,
  ProductAuditDto
} from '@/types/admin'

// 统计概览
export function getStatisticsOverviewApi() {
  return request.get<ApiResponse<StatisticsOverviewVO>>('/admin/statistics/overview')
}

// 用户管理
export function getUserListApi(page = 1, size = 10, keyword?: string, status?: string) {
  return request.get<ApiResponse<{
    total: number
    pages: number
    current: number
    size: number
    records: UserAdminVO[]
  }>>('/admin/user/list', {
    params: { page, size, keyword, status }
  })
}

export function getUserDetailApi(id: number) {
  return request.get<ApiResponse<UserDetailAdminVO>>(`/admin/user/${id}`)
}

export function disableUserApi(id: number) {
  return request.put<ApiResponse<void>>(`/admin/user/${id}/disable`)
}

export function enableUserApi(id: number) {
  return request.put<ApiResponse<void>>(`/admin/user/${id}/enable`)
}

// 商品管理
export function getProductListApi(page = 1, size = 10, keyword?: string, status?: string, sellerId?: number) {
  return request.get<ApiResponse<{
    total: number
    pages: number
    current: number
    size: number
    records: ProductAdminVO[]
  }>>('/admin/product/list', {
    params: { page, size, keyword, status, sellerId }
  })
}

export function deleteProductApi(id: number) {
  return request.delete<ApiResponse<void>>(`/admin/product/${id}`)
}

export function auditProductApi(id: number, data: ProductAuditDto) {
  return request.put<ApiResponse<void>>(`/admin/product/${id}/audit`, data)
}