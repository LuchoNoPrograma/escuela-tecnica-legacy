export default [{
    path: '/rol',
    name: 'Administracion de Rol',
    component: () => import('@/views/adm-rol/AdmRolVentana.vue'),
    children: [
        {
            name: 'lista de rol',
            path: 'lista',
            component: () => import('@/views/adm-rol/AdmRolLista.vue')
        }
    ]
}]