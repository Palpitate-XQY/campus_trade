export default [
    {
        path: '/my/products',
        name: 'my-products',
        component: () => import('@/pages/UserMyProduct.vue'),
        meta: { requiresAuth: true }
    },
    {
        path: '/product/edit/:id',
        name: 'ProductEdit',
        component: () => import('@/components/product/ProductEdit.vue'),
        meta: { requiresAuth: true }
    }

]