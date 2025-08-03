export default [
    {
        path: '/notifications',
        name: 'Notifications',
        component: () => import('@/views/notification/NotificationList.vue'),
        meta: {
            requiresAuth: true,
            title: '我的通知'
        }
    }
    ]
