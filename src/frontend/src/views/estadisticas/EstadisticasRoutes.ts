export default [
    {
        path: '/estadisticas',
        name: 'Estadisticas',
        component: () => import('@/views/estadisticas/EstadisticasCursos.vue')
    }, {
        path: '/estadisticas/matriculas-por-curso',
        component: () => import('@/views/estadisticas/EstadisticasMatriculasPorCurso.vue')
    }, {
        path: '/estadisticas/estudiantes',
        component: () => import('@/views/estadisticas/EstadisticasEstudiantes.vue')
    }
]