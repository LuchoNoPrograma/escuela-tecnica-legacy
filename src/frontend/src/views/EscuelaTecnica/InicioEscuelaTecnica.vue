<!-- src/views/inicio/InicioMenu.vue -->
<script setup lang="ts">
import { ref } from 'vue';
import logo from '@/assets/images/UAP-DIGITAL-BLANCO.png';
import { LineOutlined, MenuOutlined } from '@ant-design/icons-vue';
import { useDisplay } from 'vuetify';

const { mdAndUp } = useDisplay();
const drawer = ref(false);
</script>

<template>
  <v-app-bar elevation="0" flat height="80" class="border-bottom position-fixed" color="error">
    <v-img :src="logo" max-height="50" class="mr-6" />

    <v-container class="fill-height">
      <div class="d-flex align-center ga-4">
        <!-- <template v-if="mdAndUp">
          <v-btn class="btn-header" variant="text" size="large" to="/dashboard/default"> Inicio </v-btn>
          <v-btn class="btn-header" variant="text" size="large" to="/dashboard/default"> Noticia </v-btn>
          <v-btn class="btn-header" variant="text" size="large" to="/publico/adm-sobre-nosotros"> Sobre Nosotros </v-btn>
          <v-btn class="btn-header" variant="text" size="large" to="/components/buttons"> Escuela Técnica </v-btn>
          <v-btn class="btn-header" variant="text" size="large" to="/components/buttons"> Programa Especial de Titulación </v-btn>
        </template> -->
        <template v-if="mdAndUp">
          <v-btn class="btn-header" variant="text" size="large" to="/publico"> Inicio </v-btn>

          <v-btn class="btn-header" variant="text" size="large" to="/publico/noticia"> Noticia </v-btn>

          <v-btn class="btn-header" variant="text" size="large" to="/publico/sobre-nosotros"> Sobre Nosotros </v-btn>

          <v-btn class="btn-header" variant="text" size="large" to="/publico/escuela-tecnica"> Escuela Técnica </v-btn>
          <v-btn class="btn-header" variant="text" size="large" to="/publico/programa-especial-de-titulacion">
            Programa Especial de Titulación
          </v-btn>
        </template>
        <template v-else>
          <v-btn icon rounded="sm" variant="text" size="small" @click.stop="drawer = !drawer">
            <MenuOutlined style="font-size: 20px" />
          </v-btn>
        </template>
      </div>
    </v-container>
  </v-app-bar>

  <v-navigation-drawer v-model="drawer" temporary location="top" style="height: 210px" floating v-if="!mdAndUp">
    <v-list color="primary">
      <v-list-item to="/dashboard/default">
        <template #prepend><LineOutlined /></template>
        <v-list-item-title class="ml-3">Dashboard</v-list-item-title>
      </v-list-item>
      <v-list-item to="/components/buttons">
        <template #prepend><LineOutlined /></template>
        <v-list-item-title class="ml-3">Components</v-list-item-title>
      </v-list-item>
      <v-list-item to="/main/adm-sobre-nosotros">
        <template #prepend><LineOutlined /></template>
        <v-list-item-title class="ml-3">Sobre Nosotros</v-list-item-title>
      </v-list-item>
      <v-list-item to="https://codedthemes.gitbook.io/mantis-vuetify/">
        <template #prepend><LineOutlined /></template>
        <v-list-item-title class="ml-3">Documentation</v-list-item-title>
      </v-list-item>
      <v-list-item to="https://store.vuetifyjs.com/products/mantis-vuetify-admin-template">
        <template #prepend><LineOutlined /></template>
        <v-list-item-title class="ml-3">Purchase Now</v-list-item-title>
      </v-list-item>
    </v-list>
  </v-navigation-drawer>
</template>

<style scoped lang="scss">
@import '@/assets/scss/variables';

.btn-header {
  transition: all 0.45s ease;
  text-transform: uppercase !important;
  font-weight: 600 !important;

  &:hover {
    background-color: $azul-cobalto;
    transform: translateY(-5px);
  }
}
</style>
