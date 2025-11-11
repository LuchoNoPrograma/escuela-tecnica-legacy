<script setup lang="ts">
import { onMounted, ref } from 'vue';
import type { NoticiaDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import InicioNoticiaCard from '@/views/inicio/InicioNoticiaCard.vue';
import HeroSection from '@/views/inicio/HeroSection.vue';
const listaNoticia = ref<NoticiaDto[]>([]);

onMounted(async () => {
  try {
    const res = await axiosService.get<NoticiaDto[]>('/noticia');
    if (res.status === 200) {
      listaNoticia.value = res.data;
      console.log('Noticias cargadas:', listaNoticia.value);
    }
  } catch (e) {
    console.error('Error cargando noticias:', e);
  }
});
</script>

<template>
  <v-carousel class="mt-8" :height="'80vh'" cycle>
    <v-carousel-item v-for="noticia in listaNoticia" :key="noticia.idNoticia">
      <v-row class="fill-height justify-center align-center">
        <v-col cols="12" md="10" lg="8" class="d-flex">
          <InicioNoticiaCard class="h-100 carousel-card" :noticia="noticia" />
        </v-col>
      </v-row>
    </v-carousel-item>
  </v-carousel>
</template>

<style scoped lang="scss">
/* Hace que la “ventana” interna del carousel ocupe 80% de la altura del viewport */
.v-carousel .v-window {
  height: 80vh !important;
}

/* Cada card dentro del carrusel ocupa todo el slide */
.carousel-card .news-item {
  height: 100%;
  display: flex;
  flex-direction: row;
}

/* Imagen vs contenido: 2/3 para la imagen, 1/3 para el texto */
.carousel-card .news-image {
  flex: 2;
}

.carousel-card .news-content {
  flex: 1;
  padding: 20px;
  overflow: auto;
}
</style>
