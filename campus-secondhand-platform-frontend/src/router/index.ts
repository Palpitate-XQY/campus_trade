import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import { whiteList } from './whiteList'
import { useUserStore } from '@/store/userStore'
import { storeToRefs } from 'pinia'

// 自动加载 modules 下所有路由模块
const modules = import.meta.glob('./modules/*.ts', { eager: true }) as Record<string, { default: RouteRecordRaw[] }>

const routes: RouteRecordRaw[] = [
    // 添加无权限路由
    {
        path: '/no-permission',
        name: 'NoPermission',
        component: () => import('@/components/common/NoPermission.vue'),
        meta: {
            requiresAuth: false
        }
    }
]

Object.values(modules).forEach((mod) => {
    console.log("mod:"+mod.default)
    routes.push(...mod.default)
})

const router = createRouter({
    history: createWebHistory(),
    routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
    const userStore = useUserStore()
    const { token, user } = storeToRefs(userStore)

    // 是否登录
    const isLoggedIn = !!token.value

    // 如果路由不需要登录，直接通过
    if (whiteList.includes(to.path)) {
        return next()
    }

    // 如果需要登录但未登录
    if (to.meta.requiresAuth && !isLoggedIn) {
        return next({ path: '/login', query: { redirect: to.fullPath } })
    }
    
    // // 检查管理员权限
    // if (to.meta.requiresAdmin && user.value?.role !== 'ADMIN') {
    //     console.log(user.value)
    //     return next({ path: '/no-permission' })
    // }

    next()
})

export default router
