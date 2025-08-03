// src/api/auth.ts
import { request } from '@/utils/request'
import type { ApiResponse } from '@/types/api'
import type { UserInfo } from '@/types/user'

interface LoginDto {
    username: string
    password: string
}

interface LoginResult {
    token: string
    user: UserInfo
}

export const loginApi = (data: LoginDto): Promise<LoginResult> => {
    return request.post<ApiResponse<LoginResult>>('/auth/login', data)
}
