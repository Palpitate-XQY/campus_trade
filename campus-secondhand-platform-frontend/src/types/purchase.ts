export interface PurchaseRequestDto {
    title: string
    description: string
    price: number
    campusId: number
    tags: string[]
}

export interface PurchaseSimpleVO {
    id: number
    title: string
    price: number
    campusId: number
    tags: string[]
}

export interface PurchaseDetailVO {
    id: number
    title: string
    description: string
    price: number
    tags: string[]
    status: string
    campusId: number
    createdAt: string
}