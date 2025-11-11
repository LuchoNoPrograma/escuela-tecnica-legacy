<script setup lang="ts">
import { formatoFechaMesLiteral } from '@/utils/formatos';
import { onMounted, type PropType, ref } from 'vue';
import type { NoticiaDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import imgDefault from '@/assets/images/img_default.png';

const props = defineProps({
  noticia: {
    type: Object as PropType<NoticiaDto>,
    required: true
  }
});

const imgUrl = ref(imgDefault);
const enlaceNoticia = ref(`${props.noticia.enlace}`);

onMounted(async () => {
  try {
    const response = await axiosService.get(`/noticia/img/${props.noticia.idNoticia}`, { responseType: 'blob' });
    if (response.status === 200) {
      imgUrl.value = URL.createObjectURL(response.data);
    }
  } catch (e) {
    console.error('Error cargando imagen de noticia:', e);
  }
});
</script>

<template>
  <div class="news-item">
    <div class="news-image">
      <img :src="imgUrl" alt="News Image" />
    </div>
    <div class="news-content">
      <h2>{{ props.noticia.titulo }}</h2>
      <div class="news-meta">
        <span>Fecha: </span>
        <span>{{ formatoFechaMesLiteral(props.noticia.fecha) }}</span>
      </div>
      <p>{{ props.noticia.resumen }}</p>
      <a :href="enlaceNoticia" class="read-more">Ir a la noticia</a>
    </div>
  </div>
</template>

<style scoped lang="scss">
.news-item {
  display: flex;
  flex-direction: row;
  height: 100%; /* Importantísimo para que llene el slide */
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  background-color: white;
  overflow: hidden;
  transition:
    transform 0.2s,
    box-shadow 0.2s;
}
.news-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.news-image {
  flex: 1; /* 2/3 del ancho en el carrusel (se refuerza en CSS del padre) */
  display: flex;
  align-items: center;
  justify-content: center;
}
.news-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.news-content {
  flex: 1; /* 1/3 del ancho en el carrusel */
  padding: 20px;
  overflow: auto;
}
.news-meta {
  font-size: 14px;
  color: gray;
  margin-bottom: 10px;
}
.news-content h2 {
  margin: 0 0 10px;
  font-size: 24px;
}
.news-content p {
  margin: 10px 0;
  font-size: 16px;
  color: #333;
}
.read-more {
  color: red;
  text-decoration: none;
  font-weight: bold;
}
</style>
