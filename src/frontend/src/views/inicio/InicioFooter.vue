<script setup lang="ts">
import cpeyfp_logo from '@/assets/images/cpeyfp_logo.png';
</script>

<template>
  <v-footer class="bg-dark text-white py-md-8 py-4 flex-column position-relative">
    <v-row>
      <v-col cols="3">
        <v-img :src="cpeyfp_logo" alt="logo" cover />
      </v-col>
      <v-col cols="3">
        <div class="pr-lg-6">
          <h5 class="text-h5 mb-md-4 mb-4">Dirección</h5>
          <div class="d-flex flex-column footer-list">
            <p class="text-h6">Av. Las Palmas</p>
            <p class="text-h6">Campus Universitario</p>
          </div>
        </div>
      </v-col>
      <v-col cols="3">
        <div class="pr-lg-6">
          <h5 class="text-h5 mb-md-4 mb-4">Contactos</h5>
          <div class="d-flex flex-column footer-list">
            <p class="text-h6">No disponible</p>
          </div>
        </div>
      </v-col>
      <v-col cols="3">
        <div class="pr-lg-6">
          <h5 class="text-h5 mb-md-10 mb-4">CENTRO DE PROYECTOS ESPECIALES Y FORMACIÓN PERMANENTE</h5>
        </div>
      </v-col>
      <v-col cols="3">
        <v-container>
        </v-container>
      </v-col>
    </v-row>
  </v-footer>
</template>
<style lang="scss">
.bg-dark {
  background: #1f1f1f;
}
.footer-list {
  a,p {
    color: rgb(var(--v-theme-secondary));
    &:hover {
      color: #ddd;
      text-decoration: none;
    }
    + a {
      margin-top: 20px;
      @media (max-width: 991px) {
        margin-top: 10px;
      }
    }
  }
}
.sub-footer {
  background: #141414;
}
.footerMedia {
  width: 65%;
  max-width: 600px;
  position: absolute;
  top: -16%;
  right: 0;
  @media (max-width: 1264px) {
    width: 60%;
    max-width: 520px;
  }
}
.roadmapFooter {
  position: relative;
  .v-container {
    position: relative;
    z-index: 1;
  }
  &::after {
    content: '';
    position: absolute;
    width: 100%;
    height: 80%;
    bottom: 0px;
    right: -16px;
    background: linear-gradient(transparent 0%, rgb(31, 31, 31) 70%);
  }
}
</style>
