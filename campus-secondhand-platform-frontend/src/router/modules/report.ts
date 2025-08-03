export default [
    {
        path: '/my-reports',
        name: 'MyReports',
        component: () => import('@/pages/MyReports.vue'),
        meta: {
            requiresAuth: true
        }
    },
    {
        path: '/admin/reports',
        name: 'ReportManagement',
        component: () => import('@/pages/admin/ReportManagement.vue'),
        meta: {
            requiresAuth: true,
            requiresAdmin: true
        }
    }
]