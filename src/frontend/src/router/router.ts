// src/router/index.ts
import { createRouter, createWebHistory } from 'vue-router';
import type { RouteRecordRaw } from 'vue-router'; // ← solo tipos

/* ---- Módulos de rutas ---- */
import rutasPublicas from './rutasPublicas';
import rutasProtegidas from './rutasProtegidas';
import rutasAuth from './rutasAuth';

/* ---- Pinia stores ---- */
import { useAutenticacionStore } from '@/stores/autenticacionStore';
import { useUIStore } from '@/stores/ui';

/* ------------------------------------------------------------------ */
/*  DEFINICIÓN DE RUTAS                                               */
/* ------------------------------------------------------------------ */
const routes: RouteRecordRaw[] = [
  /* Redirige la raíz a /publico */
  { path: '/', redirect: '/publico' },

  /* Rutas públicas y de auth */
  rutasPublicas,
  rutasAuth,

  /* Rutas protegidas */
  rutasProtegidas,

  /* 404 */
  {
    path: '/:pathMatch(.*)*',
    name: 'Error404',
    component: () => import('@/views/auth/Error404.vue'),
    meta: { requiereAutenticacion: false }
  }
];

export const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
});

/* ------------------------------------------------------------------ */
/*  GUARDIA GLOBAL                                                    */
/* ------------------------------------------------------------------ */
router.beforeEach((to, _from, next) => {
  const authStore = useAutenticacionStore();
  const uiStore = useUIStore();

  const haIniciado = authStore.haIniciadoSesion;
  const requiere = to.matched.some((r) => r.meta.requiresAuth);

  /* Evita bucle con login */
  if (to.path === '/auth/iniciar-sesion') {
    if (haIniciado) return next('/main/plataforma');
    return next();
  }

  /* Usuario no logueado y ruta protegida → login */
  if (!haIniciado && requiere) return next('/auth/iniciar-sesion');

  /* Si está logueado, verifica permisos (meta.autoridades) */
  if (haIniciado) {
    const permisos = authStore.obtenerAutoridades();
    const denegada = to.matched.some((r) => {
      const req = r.meta.autoridades as string[] | undefined;
      return req ? req.some((a) => !permisos.includes(a)) : false;
    });
    if (denegada) return next('/auth/error-prohibido-403');
  }

  uiStore.isLoading = true;
  return next();
});

/* ------------------------------------------------------------------ */
/*  AFTER EACH                                                        */
/* ------------------------------------------------------------------ */
router.afterEach(() => {
  const uiStore = useUIStore();
  uiStore.isLoading = false;

  if (router.currentRoute.value.matched.some((r) => r.meta.requiresAuth)) {
    localStorage.setItem('ultimaRuta', router.currentRoute.value.fullPath);
  }
});

export default router;
