const rutasAuth = {
    path: '/auth',
    component: () => import('@/layouts/blank/BlankLayout.vue'),
    meta: {
        requiereAutenticacion: false
    },
    children: [
        {
            name: 'Login',
            path: '/auth/iniciar-sesion',
            component: () => import('@/views/auth/auth1/LoginPage1.vue')
        },
        {
            name: 'Register',
            path: '/auth/register1',
            component: () => import('@/views/auth/auth1/RegisterPage1.vue')
        },
        {
            name: 'Forgot Password',
            path: '/auth/forgot-pwd1',
            component: () => import('@/views/auth/auth1/ForgotPwd1.vue')
        },
        {
            name: 'Check Mail',
            path: '/auth/check-mail1',
            component: () => import('@/views/auth/auth1/CheckMail1.vue')
        },
        {
            name: 'Reset Password',
            path: '/auth/reset-pwd1',
            component: () => import('@/views/auth/auth1/ResetPwd1.vue')
        },
        {
            name: 'Code Verification',
            path: '/auth/code-verify1',
            component: () => import('@/views/auth/auth1/CodeVerification1.vue')
        },
        {
            name: 'Coming Soon 1',
            path: '/pages/comingsoon1',
            component: () => import('@/views/pages/maintenance/comingsoon/Comingsoon1.vue')
        },
        {
            name: 'Error 404',
            path: '/pages/error',
            component: () => import('@/views/pages/maintenance/error/Error404Page.vue')
        },
        {
            name: 'Error 500',
            path: '/pages/error500',
            component: () => import('@/views/pages/maintenance/error/Error500Page.vue')
        }
    ]
};

export default rutasAuth;
