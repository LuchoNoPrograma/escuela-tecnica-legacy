export default [{
    path: '/noticia',
    name: 'Administracion de noticias',
    component: () => import('@/views/adm-persona/AdmPersonaVentana.vue'),
    children:[
        {
            path: 'administrar-noticias',
            name: 'Adminitrar Noticias',
            component: () => import('@/views/adm-noticia/AdmNoticiaForm.vue')
        }
    ]
}]