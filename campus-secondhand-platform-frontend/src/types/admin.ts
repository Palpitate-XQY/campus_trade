// 统计概览数据
export interface StatisticsOverviewVO {
  totalUsers: number
  totalProducts: number
  productsToday: number
  messagesToday: number
  reportUnhandled: number
}

// 管理员用户列表项
export interface UserAdminVO {
  id: number
  username: string
  nickname: string
  email: string
  isVerified: number
  campusId: number
  role: string
  status: string // active / disabled
  createdAt: string
}

// 管理员用户详情
export interface UserDetailAdminVO extends UserAdminVO {
  productCount: number
  reportCount: number
}

// 管理员商品列表项
export interface ProductAdminVO {
  id: number
  title: string
  price: number
  status: string
  createdAt: string
  sellerUsername: string
  tags: string[]
}

// 商品审核请求
export interface ProductAuditDto {
  approved: boolean
  reason: string
}