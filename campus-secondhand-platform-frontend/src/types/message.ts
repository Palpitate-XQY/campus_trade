export interface MessageCreateDto {
    productId: number
    content: string
    replyTo?: number
}

export interface MessageVO {
    id: number
    content: string
    senderUsername: string
    createdAt: string
    replyTo?: number
    replies?: MessageVO[]
}
