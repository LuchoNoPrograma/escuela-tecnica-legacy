export default [{
    path: '/curso',
    name: 'Administracion de Cursos',
    component: () => import('@/views/adm-cursos/AdmCursoVentana.vue'),
    children: [
        {
            path: 'administrar-cursos',
            name: 'Adminitrar Cursos',
            component: () => import('@/views/adm-cursos/AdmCursoLista.vue')
        },
        {
            path: 'administrar-InscritoTutores/:idCurso',
            name: 'Adminitrar Inscritos y Tutores',
            component: () => import('@/views/adm-cursos/AdmCursoInscritoTutores.vue')
        }

    ]
}
]
