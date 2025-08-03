export interface ReportCreateDto {
  productId: string
  reason: string
  description: string
}

export interface ReportVO {
  id: number
  productId: string
  productTitle: string
  reason: string
  description: string
  status: string // 'pending' | 'processed'
  createdAt: string
  processedAt?: string
  processorId?: string
  processorName?: string
  processorComment?: string
}