import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { ReportCreateDto, ReportVO } from '@/types/report'

// 创建举报
export function createReportApi(data: ReportCreateDto) {
  return request.post<ApiResponse<void>>('/report/create', data)
}

// 获取我的举报列表
export function getMyReportsApi(page = 1, size = 10) {
  return request.get<ApiResponse<{
    total: number
    pages: number
    current: number
    size: number
    records: ReportVO[]
  }>>('/report/my', {
    params: { page, size }
  })
}

// 管理员获取所有举报列表
export function getAllReportsApi(page = 1, size = 10, status?: string) {
  return request.get<ApiResponse<{
    total: number
    pages: number
    current: number
    size: number
    records: ReportVO[]
  }>>('/admin/report/list', {
    params: { page, size, status }
  })
}

// 处理举报
export function processReportApi(id: number, processorComment: string, action: string) {
  return request.put<ApiResponse<void>>(`/admin/report/${id}/resolve`, {
    processorComment,
    action
  })
}