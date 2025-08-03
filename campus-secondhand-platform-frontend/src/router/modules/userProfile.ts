export default [
    {
        path: '/my',
        name: 'userProfile',
        component: () => import('@/pages/UserProfile.vue'),
        meta: { requiresAuth: true }
    }
]