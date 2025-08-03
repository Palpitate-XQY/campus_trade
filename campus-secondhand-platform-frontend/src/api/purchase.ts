import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { PurchaseRequestDto, PurchaseSimpleVO, PurchaseDetailVO } from '@/types/purchase'

// 添加求购请求
export function addPurchaseRequestApi(data: PurchaseRequestDto) {
    return request.post<ApiResponse<void>>('/purchase-request/add', data)
}

// 获取求购列表
export function getPurchaseRequestListApi(page = 1, size = 10, keywords?: string) {
    return request.get<ApiResponse<{
        total: number
        pages: number
        current: number
        size: number
        records: PurchaseSimpleVO[]
    }>>('/purchase-request/list', {
        params: { page, size, keywords }
    })
}

// 获取求购详情
export function getPurchaseRequestDetailApi(id: number) {
    return request.get<ApiResponse<PurchaseDetailVO>>(`/purchase-request/${id}`)
}

// 获取我的求购列表
export function getMyPurchaseRequestListApi(page = 1, size = 10) {
    return request.get<ApiResponse<{
        total: number
        pages: number
        current: number
        size: number
        records: PurchaseSimpleVO[]
    }>>('/purchase-request/my', {
        params: { page, size }
    })
}

// 关闭求购请求
export function closePurchaseRequestApi(id: number) {
    return request.put<ApiResponse<void>>(`/purchase-request/${id}/close`)
}

// 删除求购请求
export function deletePurchaseRequestApi(id: number) {
    return request.delete<ApiResponse<void>>(`/purchase-request/${id}`)
}