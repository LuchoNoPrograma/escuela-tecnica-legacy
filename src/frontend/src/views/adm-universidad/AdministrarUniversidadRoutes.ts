export default [{
    path: '/persona',
    name: 'Administracion de universidad',
    component: () => import('@/views/adm-universidad/AdmUniversidadVentana.vue'),
    children: [
        {
            path: 'administrar-institucion',
            name: 'Adminitrar institucion',
            component: () => import('@/views/adm-universidad/AdmUniversidadForm.vue')
        }
    ]
}]