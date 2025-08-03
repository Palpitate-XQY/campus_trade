import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { NotificationVO } from '@/types/notification'

// 获取通知列表
export function getNotificationListApi(page = 1, size = 10) {
    return request.get<ApiResponse<{
        total: number
        pages: number
        current: number
        size: number
        records: NotificationVO[]
    }>>('/notification/list', {
        params: { page, size }
    })
}

// 标记通知为已读
export function readNotificationApi(id: number) {
    return request.put<ApiResponse<void>>(`/notification/read/${id}`)
}