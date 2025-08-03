export default [
    {
        path: '/publish',
        name: 'Publish',
        component: ()=> import('@/pages/Publish.vue') // 👈 注册路由
    }
]