export default [{
    path: '/persona',
    name: 'Administracion de personas',
    component: () => import('@/views/adm-persona/AdmPersonaVentana.vue'),
    children:[
        {
            path: 'administrar-personas',
            name: 'Adminitrar Personas',
            component: () => import('@/views/adm-persona/AdmPersonaForm.vue')
        }
    ]
}]