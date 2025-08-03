// src/store/userStore.ts
import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { UserInfo } from '@/types/user'

export const useUserStore = defineStore('user', () => {
    const token = ref<string | null>(localStorage.getItem('token'))
    const user = ref<UserInfo | null>(null)

    const setToken = (t: string) => {
        token.value = t
        localStorage.setItem('token', t)
    }

    const setUserInfo = (u: UserInfo) => {
        user.value = u
    }

    const logout = () => {
        token.value = null
        user.value = null
        localStorage.removeItem('token')
    }

    return {
        token,
        user,
        setToken,
        setUserInfo,
        logout
    }
})
