<!-- src/components/ImprovedFooter.vue -->
<template>
  <v-footer class="bg-slate-900 text-white pa-0">
    <v-container class="px-6 py-12">
      <v-row class="d-flex flex-wrap" dense>
        <!-- Logo y descripción -->
        <v-col cols="12" md="6" lg="3" class="mb-8 lg:mb-0">
          <div class="logo-container mb-6">
            <VImg :src="logo" alt="Universidad Amazónica de Pando" class="footer-logo" contain />
          </div>
          <h3 class="text-lg font-semibold mb-3">Centro de Proyectos Especiales y Formación Permanente</h3>
          <p class="text-slate-300 text-sm leading-relaxed">comprometido con la excelencia académica y el desarrollo regional.</p>
        </v-col>

        <!-- Información de contacto -->
        <v-col cols="12" md="6" lg="3" class="mb-8 lg:mb-0">
          <h4 class="text-lg font-semibold mb-4 text-blue-400">Contacto</h4>
          <div class="space-y-3">
            <div class="d-flex align-start">
              <v-icon class="mr-2 text-blue-400">mdi-map-marker</v-icon>
              <div>
                <p class="text-slate-300 text-sm">Av. Las Palmas</p>
                <p class="text-slate-300 text-sm">Campus Universitario</p>
                <p class="text-slate-300 text-sm">Cobija, Bolivia</p>
              </div>
            </div>
            <div class="d-flex align-center">
              <v-icon class="mr-2 text-blue-400">mdi-phone</v-icon>
              <p class="text-slate-300 text-sm">+591 74775853</p>
            </div>
            <div class="d-flex align-center">
              <v-icon class="mr-2 text-blue-400">mdi-email</v-icon>
              <p class="text-slate-300 text-sm">cpeyfp.da@uap.edu.bo</p>
            </div>
            <div class="d-flex align-center">
              <v-icon class="mr-2 text-blue-400">mdi-web</v-icon>
              <p class="text-slate-300 text-sm">www.uap.edu.bo</p>
            </div>
          </div>
        </v-col>

        <!-- Enlaces rápidos -->
        <v-col cols="12" md="6" lg="3" class="mb-8 lg:mb-0">
          <h4 class="text-lg font-semibold mb-4 text-blue-400">Enlaces Rápidos</h4>
          <ul class="list-none pa-0">
            <li v-for="(link, i) in quickLinks" :key="i" class="mb-2">
              <RouterLink :to="link.href" class="text-slate-300 hover:text-white text-sm">
                {{ link.text }}
              </RouterLink>
            </li>
          </ul>
        </v-col>

        <!-- Servicios y redes sociales -->
        <v-col cols="12" md="6" lg="3">
          <h4 class="text-lg font-semibold mb-4 text-blue-400">Servicios</h4>
          <ul class="list-none pa-0 mb-6">
            <li v-for="(srv, i) in services" :key="i" class="mb-2">
              <RouterLink :to="srv.href" class="text-slate-300 hover:text-white text-sm">
                {{ srv.text }}
              </RouterLink>
            </li>
          </ul>
          <div>
            <h5 class="text-sm font-semibold mb-3 text-blue-400">Síguenos</h5>
            <div class="d-flex">
              <a :href="facebookLink" target="_blank" class="text-slate-400 hover:text-blue-400 mr-4">
                <v-icon>mdi-facebook</v-icon>
              </a>
              <a :href="twitterLink" target="_blank" class="text-slate-400 hover:text-blue-400 mr-4">
                <v-icon>mdi-twitter</v-icon>
              </a>
              <a :href="instagramLink" target="_blank" class="text-slate-400 hover:text-blue-400 mr-4">
                <v-icon>mdi-instagram</v-icon>
              </a>
              <a :href="linkedinLink" target="_blank" class="text-slate-400 hover:text-blue-400">
                <v-icon>mdi-linkedin</v-icon>
              </a>
            </div>
          </div>
        </v-col>
      </v-row>

      <!-- Línea divisoria -->
      <v-divider class="my-8" color="grey darken-3" />

      <v-row align="center" justify="space-between" class="flex-column flex-md-row">
        <div class="text-slate-400 text-sm mb-4 mb-md-0">© 2024 Universidad Amazónica de Pando. Todos los derechos reservados.</div>
        <div class="d-flex">
          <RouterLink to="/privacidad" class="text-slate-400 hover:text-white text-sm mr-6"> Política de Privacidad </RouterLink>
          <RouterLink to="/terminos" class="text-slate-400 hover:text-white text-sm mr-6"> Términos de Uso </RouterLink>
          <RouterLink to="/accesibilidad" class="text-slate-400 hover:text-white text-sm"> Accesibilidad </RouterLink>
        </div>
      </v-row>
    </v-container>
  </v-footer>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { RouterLink } from 'vue-router';
import { VFooter, VContainer, VRow, VCol, VDivider, VIcon, VImg } from 'vuetify/components';

// Importar la imagen para que Vite la gestione
import logo from '@/assets/images/cpeyfp_logo.png';

const facebookLink = 'https://www.facebook.com/share/16VPwi9bgz/?mibextid=wwXIfr';
const twitterLink = 'https://twitter.com/intent/tweet?url=https://uap.edu.bo';
const instagramLink = 'https://www.instagram.com/uap_oficial';
const linkedinLink = 'https://www.linkedin.com/school/uap/';

const quickLinks = [
  { text: 'Programas Académicos', href: '/programas' },
  { text: 'Proyectos Especiales', href: '/proyectos' },
  { text: 'Formación Permanente', href: '/formacion' },
  { text: 'Investigación', href: '/investigacion' },
  { text: 'Admisiones', href: '/admisiones' },
  { text: 'Biblioteca', href: '/biblioteca' }
];

const services = [
  { text: 'Campus Virtual', href: '/campus-virtual' },
  { text: 'Certificaciones', href: '/certificaciones' },
  { text: 'Extensión Universitaria', href: '/extension' },
  { text: 'Convenios', href: '/convenios' }
];
</script>

<style scoped lang="scss">
.bg-slate-900 {
  background-color: #0f172a !important;
}
.text-slate-300 {
  color: #cbd5e1 !important;
}
.text-slate-400 {
  color: #94a3b8 !important;
}
.text-white {
  color: #fff !important;
}
.text-blue-400 {
  color: #60a5fa !important;
}
.list-none {
  list-style: none;
}
.rounded-circle {
  border-radius: 50%;
}

/* Nuevo: contenedor y tamaño de logo */
.logo-container {
  display: flex;
  justify-content: center;
  align-items: center;
}
.footer-logo {
  width: 180px;
  height: 180px;
}

/* Espaciados */
.px-6 {
  padding-left: 1.5rem;
  padding-right: 1.5rem;
}
.py-12 {
  padding-top: 3rem;
  padding-bottom: 3rem;
}
.mb-8 {
  margin-bottom: 2rem;
}
.mb-6 {
  margin-bottom: 1.5rem;
}
.mb-4 {
  margin-bottom: 1rem;
}
.mr-4 {
  margin-right: 1rem;
}
</style>
