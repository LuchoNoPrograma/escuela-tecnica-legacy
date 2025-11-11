export default [{
    path: '/tutor',
    name: 'Administracion de tutor',
    component: () => import('@/views/adm-tutor/AdmTutorVentana.vue'),
    children: [
        {
            path: 'administrar-tutor',
            name: 'Adminitrar tutor',
            component: () => import('@/views/adm-tutor/AdmTutorForm.vue')
        }
    ]
}]