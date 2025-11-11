// src/views/adm-sobreNosotros/AdministrarSobreNosotrosRoutes.ts
export default [
  {
    path: '/adm-sobre-nosotros',
    name: 'Administrar Sobre Nosotros',
    component: () => import('@/views/adm-sobreNosotros/SobreNosotros.vue'),
    children: [
      // {
      //   path: 'editar',
      //   name: 'Editar Sobre Nosotros',
      //   component: () => import('@/views/adm-sobreNosotros/SobreNosotrosEdit.vue')
      // }
    ]
  }
];
