import AdministrarCategoriaRoutes from '@/views/adm-categoria/AdministrarCategoriaRoutes';
import AdministrarCursosRoutes from '@/views/adm-cursos/AdministrarCursosRoutes';
import AdministrarNoticiaRoutes from '@/views/adm-noticia/AdministrarNoticiaRoutes';
import AdministrarPersonaRoutes from '@/views/adm-persona/AdministrarPersonaRoutes';
import AdministrarSobreNosotrosRoutes from '@/views/adm-sobreNosotros/AdministrarSobreNosotrosRoutes';
import AdministrarUnidadRoutes from '@/views/adm-unidad/AdministrarUnidadRoutes'; // << nuevo
import AdmRolRoutes from '@/views/adm-rol/AdmRolRoutes';
import AdministrarTutorRoutes from '@/views/adm-tutor/AdministrarTutorRoutes';
import EstadisticasRoutes from '@/views/estadisticas/EstadisticasRoutes';

const RutasProtegidas = {
  path: '/main',
  meta: {
    requiresAuth: true
  },
  redirect: '/main/dashboard/default',
  component: () => import('@/layouts/dashboard/DashboardLayout.vue'),
  children: [
    /* === RUTAS GENERALES DEL DASHBOARD === */
    {
      name: 'Plataforma',
      path: 'plataforma',
      component: () => import('@/views/plataforma/Plataforma.vue')
    },
    {
      name: 'Starter',
      path: 'starter',
      component: () => import('@/views/StarterPage.vue')
    },

    /* === BLOQUES DE ADMINISTRACIÓN (spread) === */
    ...AdministrarPersonaRoutes,
    ...AdministrarCategoriaRoutes,
    ...AdministrarCursosRoutes,
    ...AdmRolRoutes,
    ...AdministrarTutorRoutes,
    ...AdministrarNoticiaRoutes,
    ...AdministrarSobreNosotrosRoutes,
    ...EstadisticasRoutes
  ]
};

export default RutasProtegidas;
