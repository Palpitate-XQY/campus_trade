export default [
    {
        path: '/',
        name: 'Home',
        component: () => import('@/pages/home/HomePage.vue'),
        meta: {
            requiresAuth: false
        }
    },
    {
        path: '/product/:id',
        name: 'ProductDetail',
        component: () => import('@/pages/product/DetailPage.vue')
    }

]


