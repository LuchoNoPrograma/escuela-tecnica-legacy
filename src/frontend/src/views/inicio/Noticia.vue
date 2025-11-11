<template>
  <v-app>
    <!-- App Bar Navigation -->
    <v-app-bar elevation="0" flat height="80" class="border-bottom position-fixed" color="error">
      <v-img :src="logo" max-height="50" class="mr-6" />

      <v-container class="fill-height">
        <div class="d-flex align-center ga-4">
          <template v-if="mdAndUp">
            <v-btn class="btn-header" variant="text" size="large" to="/publico">Inicio</v-btn>
            <v-btn class="btn-header" variant="text" size="large" to="/publico/noticia">Noticia</v-btn>
            <v-btn class="btn-header" variant="text" size="large" to="/publico/sobre-nosotros">Sobre Nosotros</v-btn>
            <v-btn class="btn-header" variant="text" size="large" to="/publico/escuela-tecnica">Escuela Técnica</v-btn>
            <v-btn class="btn-header" variant="text" size="large" to="/publico/programa-especial-de-titulacion"
              >Programa Especial de Titulación</v-btn
            >
          </template>
          <template v-else>
            <v-btn icon rounded="sm" variant="text" size="small" @click.stop="drawer = !drawer">
              <MenuOutlined style="font-size: 20px" />
            </v-btn>
          </template>
        </div>
      </v-container>
    </v-app-bar>

    <!-- Mobile Drawer -->
    <v-navigation-drawer v-model="drawer" temporary location="right">
      <v-list>
        <v-list-item to="/publico" @click="drawer = false"><v-list-item-title>Inicio</v-list-item-title></v-list-item>
        <v-list-item to="/publico/noticia" @click="drawer = false"><v-list-item-title>Noticia</v-list-item-title></v-list-item>
        <v-list-item to="/publico/sobre-nosotros" @click="drawer = false"
          ><v-list-item-title>Sobre Nosotros</v-list-item-title></v-list-item
        >
        <v-list-item to="/publico/escuela-tecnica" @click="drawer = false"
          ><v-list-item-title>Escuela Técnica</v-list-item-title></v-list-item
        >
        <v-list-item to="/publico/programa-especial-de-titulacion" @click="drawer = false"
          ><v-list-item-title>Programa Especial de Titulación</v-list-item-title></v-list-item
        >
      </v-list>
    </v-navigation-drawer>

    <!-- Main content with top margin to avoid header overlap -->
    <v-main class="mt-12">
      <v-container class="mt-8">
        <!-- Hero Section -->
        <section class="hero-section mb-12">
          <div class="hero-content">
            <div class="hero-text">
              <h1 class="hero-title">📰 Últimas Noticias</h1>
              <p class="hero-subtitle">Mantente informado sobre las últimas novedades y acontecimientos importantes</p>
              <div class="hero-stats">
                <div class="stat-item">
                  <span class="stat-number">{{ noticias.length }}</span>
                  <span class="stat-label">Noticias</span>
                </div>
                <div class="stat-item">
                  <span class="stat-number">{{ noticiasRecientes }}</span>
                  <span class="stat-label">Esta semana</span>
                </div>
              </div>
            </div>
            <div class="hero-decoration">
              <div class="floating-shape shape-1"></div>
              <div class="floating-shape shape-2"></div>
              <div class="floating-shape shape-3"></div>
            </div>
          </div>
        </section>

        <!-- Filtros y búsqueda -->
        <section class="filters-section mb-8">
          <v-row justify="center">
            <v-col cols="12" md="8">
              <v-text-field
                v-model="filtroTexto"
                prepend-inner-icon="mdi-magnify"
                label="Buscar noticias..."
                variant="outlined"
                clearable
                class="search-field"
                @input="filtrarNoticias"
              />
            </v-col>
          </v-row>
        </section>

        <!-- Barra de carga -->
        <v-row justify="center" v-if="loading">
          <v-col cols="12" md="8">
            <div class="loading-container">
              <v-progress-circular indeterminate color="primary" size="64" />
              <p class="loading-text">Cargando noticias...</p>
            </div>
          </v-col>
        </v-row>

        <!-- Mensaje de error -->
        <v-alert type="error" v-if="error" dismissible class="error-alert">
          <div class="error-content">
            <v-icon class="error-icon">mdi-alert-circle</v-icon>
            <div>
              <strong>Error al cargar las noticias</strong>
              <p>{{ error }}</p>
            </div>
          </div>
        </v-alert>

        <!-- Mensaje sin resultados -->
        <div v-if="!loading && !error && noticiasFiltradas.length === 0" class="no-results">
          <v-icon size="80" color="grey">mdi-newspaper-variant-outline</v-icon>
          <h3>No se encontraron noticias</h3>
          <p>Intenta ajustar tu búsqueda o revisa más tarde</p>
        </div>

        <!-- Listado de tarjetas de noticia -->
        <section v-if="!loading && !error && noticiasFiltradas.length > 0" class="news-grid">
          <v-row>
            <v-col v-for="noticia in noticiasFiltradas" :key="noticia.idNoticia" cols="12" sm="6" md="4">
              <v-card class="news-card" hover @click="abrirDetalle(noticia)">
                <!-- Imagen con sistema de carga mejorado -->
                <div class="news-image-container">
                  <img
                    :src="imageUrls[noticia.idNoticia] || imgDefault"
                    class="news-image"
                    :alt="noticia.titulo"
                    @error="handleImageError"
                  />
                  <div class="image-overlay">
                    <v-icon class="overlay-icon">mdi-eye</v-icon>
                  </div>
                </div>

                <v-card-title class="news-title">{{ noticia.titulo }}</v-card-title>
                <v-card-subtitle class="news-date">
                  <v-icon size="16" class="mr-1">mdi-calendar</v-icon>
                  {{ formatoFechaMesLiteral(noticia.fecha) }}
                </v-card-subtitle>
                <v-card-text class="news-summary">{{ truncateText(noticia.resumen || '', 120) }}</v-card-text>
                <v-card-actions class="news-actions">
                  <v-btn color="primary" variant="text" class="action-btn">
                    <v-icon class="mr-1">mdi-eye</v-icon>
                    Leer más
                  </v-btn>
                  <v-spacer />
                  <v-btn v-if="noticia.enlace" color="success" variant="text" :href="noticia.enlace" target="_blank" class="action-btn">
                    <v-icon class="mr-1">mdi-link</v-icon>
                    Enlace
                  </v-btn>
                </v-card-actions>
              </v-card>
            </v-col>
          </v-row>
        </section>

        <!-- Dialogo de detalle mejorado -->
        <v-dialog v-model="dialog" max-width="900" class="news-dialog">
          <v-card v-if="noticiaSeleccionada" class="dialog-card">
            <div class="dialog-header">
              <img :src="imageUrls[noticiaSeleccionada.idNoticia] || imgDefault" class="dialog-image" :alt="noticiaSeleccionada.titulo" />
              <div class="dialog-header-overlay">
                <v-btn icon class="close-btn" @click="dialog = false">
                  <v-icon>mdi-close</v-icon>
                </v-btn>
              </div>
            </div>

            <div class="dialog-content">
              <v-card-title class="dialog-title">{{ noticiaSeleccionada.titulo }}</v-card-title>
              <v-card-subtitle class="dialog-date">
                <v-icon size="16" class="mr-1">mdi-calendar</v-icon>
                {{ formatoFechaMesLiteral(noticiaSeleccionada.fecha) }}
              </v-card-subtitle>
              <v-card-text class="dialog-text">
                <div v-html="formatContent(noticiaSeleccionada.resumen || '')"></div>
              </v-card-text>
              <v-card-actions class="dialog-actions">
                <v-btn
                  v-if="noticiaSeleccionada.enlace"
                  color="success"
                  variant="elevated"
                  :href="noticiaSeleccionada.enlace"
                  target="_blank"
                  class="action-btn-primary"
                >
                  <v-icon class="mr-2">mdi-open-in-new</v-icon>
                  Visitar enlace externo
                </v-btn>
                <v-spacer />
                <v-btn color="grey" variant="text" @click="dialog = false">Cerrar</v-btn>
              </v-card-actions>
            </div>
          </v-card>
        </v-dialog>
      </v-container>
    </v-main>
  </v-app>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue';
import { useDisplay } from 'vuetify';
import { MenuOutlined } from '@ant-design/icons-vue';
import logo from '@/assets/images/UAP-DIGITAL-BLANCO.png';
import imgDefault from '@/assets/images/img_default.png';
import type { NoticiaDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import { formatoFechaMesLiteral } from '@/utils/formatos';

const noticias = ref<NoticiaDto[]>([]);
const noticiasFiltradas = ref<NoticiaDto[]>([]);
const loading = ref(true);
const error = ref<string>('');
const dialog = ref(false);
const noticiaSeleccionada = ref<NoticiaDto | null>(null);
const drawer = ref(false);
const filtroTexto = ref('');
const imageUrls = ref<Record<number, string>>({});
const { mdAndUp } = useDisplay();

// Computed para estadísticas
const noticiasRecientes = computed(() => {
  const hace7Dias = new Date();
  hace7Dias.setDate(hace7Dias.getDate() - 7);
  return noticias.value.filter((n) => new Date(n.fecha) >= hace7Dias).length;
});

const truncateText = (texto: string, longitud: number) => {
  return texto.length > longitud ? texto.slice(0, longitud).trim() + '...' : texto;
};

const formatContent = (contenido: string) => {
  return contenido.replace(/\n/g, '<br>');
};

const filtrarNoticias = () => {
  if (!filtroTexto.value) {
    noticiasFiltradas.value = noticias.value;
    return;
  }

  const filtro = filtroTexto.value.toLowerCase();
  noticiasFiltradas.value = noticias.value.filter(
    (noticia) => noticia.titulo.toLowerCase().includes(filtro) || (noticia.resumen && noticia.resumen.toLowerCase().includes(filtro))
  );
};

const abrirDetalle = (noticia: NoticiaDto) => {
  noticiaSeleccionada.value = noticia;
  dialog.value = true;
};

const handleImageError = (event: Event) => {
  const img = event.target as HTMLImageElement;
  img.src = imgDefault;
};

// Carga de imágenes usando el mismo sistema que InicioNoticiaCard
const cargarImagenNoticia = async (idNoticia: number) => {
  try {
    const response = await axiosService.get(`/noticia/img/${idNoticia}`, { responseType: 'blob' });
    if (response.status === 200) {
      imageUrls.value[idNoticia] = URL.createObjectURL(response.data);
    }
  } catch (e) {
    console.error(`Error cargando imagen de noticia ${idNoticia}:`, e);
    // No asignamos nada, se usará la imagen por defecto
  }
};

const cargarNoticias = async () => {
  loading.value = true;
  error.value = '';
  try {
    const res = await axiosService.get<NoticiaDto[]>('/noticia');
    if (res.status === 200) {
      noticias.value = res.data;
      noticiasFiltradas.value = res.data;

      // Cargar imágenes para cada noticia
      await Promise.allSettled(noticias.value.map((noticia) => cargarImagenNoticia(noticia.idNoticia)));

      console.log('Noticias cargadas:', noticias.value);
      console.log('URLs de imágenes:', imageUrls.value);
    }
  } catch (e: any) {
    error.value = e.message || 'Error de conexión';
  } finally {
    loading.value = false;
  }
};

onMounted(cargarNoticias);
</script>

<style scoped lang="scss">
// Hero Section
.hero-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 24px;
  padding: 60px 40px;
  color: white;
  position: relative;
  overflow: hidden;
}

.hero-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  position: relative;
  z-index: 2;
}

.hero-title {
  font-size: 3.5rem;
  font-weight: 800;
  margin-bottom: 20px;
  background: linear-gradient(45deg, #fff, #f0f0f0);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.hero-subtitle {
  font-size: 1.2rem;
  margin-bottom: 30px;
  opacity: 0.9;
}

.hero-stats {
  display: flex;
  gap: 40px;
}

.stat-item {
  text-align: center;
}

.stat-number {
  display: block;
  font-size: 2.5rem;
  font-weight: 700;
  color: #ffd700;
}

.stat-label {
  font-size: 0.9rem;
  opacity: 0.8;
}

.hero-decoration {
  position: relative;
  width: 200px;
  height: 200px;
}

.floating-shape {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
  animation: float 6s ease-in-out infinite;
}

.shape-1 {
  width: 80px;
  height: 80px;
  top: 20px;
  left: 20px;
  animation-delay: 0s;
}

.shape-2 {
  width: 120px;
  height: 120px;
  top: 60px;
  right: 30px;
  animation-delay: 2s;
}

.shape-3 {
  width: 60px;
  height: 60px;
  bottom: 20px;
  left: 80px;
  animation-delay: 4s;
}

@keyframes float {
  0%,
  100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-20px);
  }
}

// Filtros
.filters-section {
  .search-field {
    border-radius: 16px;
    .v-field {
      border-radius: 16px;
    }
  }
}

// Loading
.loading-container {
  text-align: center;
  padding: 60px 20px;
}

.loading-text {
  margin-top: 20px;
  font-size: 1.1rem;
  color: #666;
}

// Error
.error-alert {
  border-radius: 16px;
  .error-content {
    display: flex;
    align-items: center;
    gap: 16px;
  }
  .error-icon {
    font-size: 32px;
  }
}

// No results
.no-results {
  text-align: center;
  padding: 80px 20px;
  color: #666;

  h3 {
    margin: 20px 0 10px;
    font-size: 1.5rem;
  }
}

// News Grid
.news-grid {
  .news-card {
    cursor: pointer;
    transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
    height: 100%;
    border-radius: 16px;
    overflow: hidden;
    border: 1px solid rgba(0, 0, 0, 0.08);

    &:hover {
      transform: translateY(-8px);
      box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);

      .image-overlay {
        opacity: 1;
      }
    }
  }
}

.news-image-container {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.news-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.overlay-icon {
  color: white;
  font-size: 32px;
}

.news-title {
  font-size: 1.1rem;
  font-weight: 600;
  line-height: 1.3;
  padding: 16px 16px 8px;
  white-space: normal;
  word-wrap: break-word;
}

.news-date {
  padding: 0 16px;
  display: flex;
  align-items: center;
  color: #666;
  font-size: 0.9rem;
}

.news-summary {
  padding: 8px 16px;
  color: #555;
  line-height: 1.4;
}

.news-actions {
  padding: 8px 16px 16px;

  .action-btn {
    text-transform: none;
    font-weight: 500;
  }
}

// Dialog
.news-dialog {
  .dialog-card {
    border-radius: 20px;
    overflow: hidden;
  }
}

.dialog-header {
  position: relative;
  height: 300px;
  overflow: hidden;
}

.dialog-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.dialog-header-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(to bottom, rgba(0, 0, 0, 0.3), transparent);
  display: flex;
  justify-content: flex-end;
  align-items: flex-start;
  padding: 16px;
}

.close-btn {
  background: rgba(255, 255, 255, 0.9);
  color: #333;

  &:hover {
    background: white;
  }
}

.dialog-content {
  padding: 24px;
}

.dialog-title {
  font-size: 1.5rem;
  font-weight: 600;
  line-height: 1.3;
  padding: 0 0 8px;
}

.dialog-date {
  display: flex;
  align-items: center;
  color: #666;
  padding: 0 0 16px;
}

.dialog-text {
  padding: 0 0 16px;
  line-height: 1.6;
  color: #555;
}

.dialog-actions {
  padding: 16px 0 0;

  .action-btn-primary {
    text-transform: none;
    font-weight: 500;
  }
}

// Header buttons
.btn-header {
  text-transform: uppercase !important;
  font-weight: 600 !important;
  color: white !important;
}

// Responsive
@media (max-width: 768px) {
  .hero-title {
    font-size: 2.5rem;
  }

  .hero-content {
    flex-direction: column;
    text-align: center;
  }

  .hero-decoration {
    margin-top: 40px;
  }

  .hero-stats {
    justify-content: center;
  }
}
</style>
