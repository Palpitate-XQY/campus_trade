import {request} from '@/utils/request'

// 获取用户信息
export function getUserInfoApi() {
    return request.get('/user/me')
}

// 修改用户信息
export function updateUserInfoApi(data: any) {
    return request.put('/user/me', data)
}

// 修改密码
export function updateUserPasswordApi(data: any) {
    return request.put('/user/password', data)
}
