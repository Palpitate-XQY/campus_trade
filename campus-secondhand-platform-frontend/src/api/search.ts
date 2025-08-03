import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { PageResult } from '@/types/common'
import type { ProductVO } from '@/types/product'

// 搜索商品
export function searchProduct(params: { page: number, size: number, keyword: string }) {
  return request.get<ApiResponse<PageResult<ProductVO>>>('/search/product', { params })
}

// 获取搜索建议
export function getSuggestions(prefix: string) {
  return request.get<ApiResponse<string[]>>('/search/suggestion', { params: { prefix } })
}