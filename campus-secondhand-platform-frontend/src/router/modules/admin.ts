export default [
  {
    path: '/admin',
    name: 'AdminDashboard',
    component: () => import('@/pages/admin/Dashboard.vue'),
    meta: {
      requiresAuth: true,
      requiresAdmin: true
    }
  },
  {
    path: '/admin/users',
    name: 'UserManagement',
    component: () => import('@/pages/admin/UserManagement.vue'),
    meta: {
      requiresAuth: true,
      requiresAdmin: true
    }
  },
  {
    path: '/admin/products',
    name: 'ProductManagement',
    component: () => import('@/pages/admin/ProductManagement.vue'),
    meta: {
      requiresAuth: true,
      requiresAdmin: true
    }
  }
]