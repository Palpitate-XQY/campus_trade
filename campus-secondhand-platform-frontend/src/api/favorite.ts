import {request} from '@/utils/request'
import type { ApiResponse } from '@/types/common'
import type { ProductSimpleVO } from '@/types/product'

export function addFavoriteApi(productId: string) {
    return request.post<ApiResponse<void>>(`/favorite/${productId}`)
}

export function deleteFavoriteApi(productId: string) {
    return request.delete<ApiResponse<void>>(`/favorite/${productId}`)
}

export function isFavoriteApi(productId: string) {
    return request.get<ApiResponse<boolean>>(`/favorite/isFavourite/${productId}`)
}

export function getMyFavoriteListApi(page = 1, size = 10) {
    return request.get<ApiResponse<{ list: ProductSimpleVO[]; total: number }>>('/favorite/my', {
        params: { page, size }
    })
}
