import {request} from '@/utils/request'
import type { ProductListParams, ProductVO } from '@/types/product'
import type { PageResult, ApiResponse } from '@/types/common'
import type {ProductDetailVO} from "../types/product.ts";


export const getProductList = (params: ProductListParams) => {
    return request.get<ApiResponse<PageResult<ProductVO>>>('/product/list', { params })
}

export function getProductDetail(id: string | number) {
    return request.get<ApiResponse<ProductDetailVO>>(`/product/${id}`)
}


export function addProductApi(data: any) {
    return request.post('/product/add', data)
}
// 获取我的发布商品列表
export function getMyProductListApi(params: { page: number, size: number }) {
    return request.get('/product/my', { params })
}

export function deleteProductApi(id: string|number) {
    return request.delete(`/product/${id}`)
}

export function updateProductApi(data: any){
    return request.put(`/product/${data.id}`, data)
}
