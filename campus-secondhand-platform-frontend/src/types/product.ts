export interface ProductVO {
    id: number
    title: string
    cover: string | null
    price: number
    tags: string[]
    createdAt: string
}
export interface ProductDetailVO {
    id: number
    title: string
    description?: string
    price: number
    images: string[]
    tags: string[]
    seller: UserSimpleVO
    createdAt: string // 建议后端改为 ISO 字符串
    campusId: number
}
export interface ProductListParams {
    page: number
    size: number
    keyword?: string
}
