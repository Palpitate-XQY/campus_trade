export default [
    {
        path: '/purchase-requests',
        name: 'PurchaseRequests',
        component: () => import('@/views/purchase/PurchaseRequestList.vue'),
        meta: {
            title: '求购列表'
        }
    },
    {
        path: '/purchase-request/:id',
        name: 'PurchaseRequestDetail',
        component: () => import('@/views/purchase/PurchaseRequestDetail.vue'),
        meta: {
            title: '求购详情'
        }
    },
    {
        path: '/my-purchase-requests',
        name: 'MyPurchaseRequests',
        component: () => import('@/views/purchase/MyPurchaseRequests.vue'),
        meta: {
            requiresAuth: true,
            title: '我的求购'
        }
    },
    {
        path: '/add-purchase-request',
        name: 'AddPurchaseRequest',
        component: () => import('@/views/purchase/AddPurchaseRequest.vue'),
        meta: {
            requiresAuth: true,
            title: '发布求购'
        }
    }
]