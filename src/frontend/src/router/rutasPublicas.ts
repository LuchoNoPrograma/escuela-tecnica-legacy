// src/router/rutasPublicas.ts
import EstadisticasRoutes from '@/views/estadisticas/EstadisticasRoutes';

const rutasPublicas = {
  path: '/publico',
  meta: {
    requiereAutenticacion: false
  },
  component: () => import('@/layouts/blank/BlankLayout.vue'),
  children: [
    /* Página principal (Landing)  ─ /publico                         */
    {
      name: 'Landingpage',
      path: '',
      component: () => import('@/views/inicio/Inicio.vue')
    },

    /* Noticias                   ─ /publico/noticia                  */
    {
      name: 'Noticia',
      path: 'noticia',
      component: () => import('@/views/inicio/Noticia.vue')
    },

    /* Sobre Nosotros             ─ /publico/sobre-nosotros           */
    {
      name: 'SobreNosotros',
      path: 'sobre-nosotros',
      component: () => import('@/views/adm-sobreNosotros/SobreNosotros.vue')
    },

    /* Escuela Técnica            ─ /publico/escuela-tecnica          */
    {
      name: 'EscuelaTecnica',
      path: 'escuela-tecnica',
      component: () => import('@/views/inicio/EscuelaTecnica.vue')
    },

    /* Programa Especial de Titulación ─ /publico/programa-especial-de-titulacion */
    {
      name: 'ProgramaEspecialTit',
      path: 'programa-especial-de-titulacion',
      component: () => import('@/views/inicio/ProgramaEspecialTitulacion.vue')
    },

    /* Bloque de estadísticas (spread)                                */
    ...EstadisticasRoutes
  ]
};

export default rutasPublicas;
