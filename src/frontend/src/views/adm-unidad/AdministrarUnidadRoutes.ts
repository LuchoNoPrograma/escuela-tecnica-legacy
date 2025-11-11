export default [{
    path: '/unidad',
    name: 'Administracion de unidad',
    component: () => import('@/views/adm-unidad/AdmUnidadVentana.vue'),
    children: [
        {
            path: 'administrar-unidad',
            name: 'Adminitrar unidad',
            component: () => import('@/views/adm-unidad/AdmUnidadForm.vue')
        }
    ]
}]