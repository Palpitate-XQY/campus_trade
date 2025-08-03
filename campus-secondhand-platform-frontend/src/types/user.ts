export interface LoginForm {
    username: string
    password: string
}

export interface LoginResponse {
    token: string
    user: UserInfo
}

export interface UserInfo {
    id: number
    nickname: string
    username: string
    avatar?: string
    role: 'USER' | 'ADMIN'
}
