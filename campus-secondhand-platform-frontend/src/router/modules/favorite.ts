export default [
    {
        path: '/favorite',
        name: 'Favorite',
        component: () => import('@/pages/MyFavorite.vue'),
        meta: { requiresAuth: true }
    }

]