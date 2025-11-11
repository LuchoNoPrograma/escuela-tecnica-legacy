export default [{
    path: '/categoria',
    name: 'Administracion de categorias',
    component: () => import('@/views/adm-categoria/AdmCategoriaVentana.vue'),
    children:[
        {
            path: 'administrar-categorias',
            name: 'Adminitrar Categoria',
            component: () => import('@/views/adm-categoria/AdmCategoriaForm.vue')
        }
    ]
}]