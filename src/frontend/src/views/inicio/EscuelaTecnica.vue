<template>
  <v-app>
    <!-- App Bar Navigation -->
    <v-app-bar elevation="0" flat height="80" class="border-bottom position-fixed" color="error">
      <v-img :src="logo" max-height="50" class="mr-6" />

      <v-container class="fill-height">
        <div class="d-flex align-center ga-4">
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

    <!-- Mobile Navigation Drawer -->
    <v-navigation-drawer v-model="drawer" temporary location="right">
      <v-list>
        <v-list-item to="/publico" @click="drawer = false">
          <v-list-item-title>Inicio</v-list-item-title>
        </v-list-item>
        <v-list-item to="/publico/noticia" @click="drawer = false">
          <v-list-item-title>Noticia</v-list-item-title>
        </v-list-item>
        <v-list-item to="/publico/sobre-nosotros" @click="drawer = false">
          <v-list-item-title>Sobre Nosotros</v-list-item-title>
        </v-list-item>
        <v-list-item to="/publico/escuela-tecnica" @click="drawer = false">
          <v-list-item-title>Escuela Técnica</v-list-item-title>
        </v-list-item>
        <v-list-item to="/publico/programa-especial-de-titulacion" @click="drawer = false">
          <v-list-item-title>Programa Especial de Titulación</v-list-item-title>
        </v-list-item>
      </v-list>
    </v-navigation-drawer>

    <!-- Main Content -->
    <v-main>
      <div class="escuela-tecnica-page">
        <!-- Hero Section -->
        <v-container fluid class="hero-section pa-0">
          <v-row no-gutters class="fill-height">
            <v-col cols="12">
              <div class="hero-content">
                <v-container>
                  <v-row align="center" class="fill-height">
                    <v-col cols="12" md="6">
                      <div class="hero-text">
                        <h1 class="hero-title">
                          <span
                            class="char"
                            v-for="(char, index) in 'Escuela Técnica'.split('')"
                            :key="index"
                            :style="{ '--i': index + 1 }"
                          >
                            {{ char === ' ' ? '\u00A0' : char }}
                          </span>
                        </h1>
                        <p class="hero-subtitle">Universidad Amazónica de Pando</p>
                        <p class="hero-description">
                          Formación técnica especializada en idiomas y tecnología para el desarrollo profesional y personal de nuestra
                          comunidad.
                        </p>
                        <v-row class="hero-stats mt-6">
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">2016</div>
                            <div class="stat-label">Año de Fundación</div>
                          </v-col>
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">4+</div>
                            <div class="stat-label">Idiomas</div>
                          </v-col>
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">10+</div>
                            <div class="stat-label">Cursos Técnicos</div>
                          </v-col>
                        </v-row>
                      </div>
                    </v-col>
                    <v-col cols="12" md="6" class="text-center">
                      <div class="hero-visual">
                        <div class="floating-logo">
                          <div class="logo-container">
                            <div class="logo-circle">
                              <v-img
                                :src="logoEscuelaTecnica"
                                alt="Logo Escuela Técnica UAP"
                                max-width="140"
                                max-height="140"
                                class="logo-image"
                                cover
                              />
                            </div>
                          </div>
                        </div>
                      </div>
                    </v-col>
                  </v-row>
                </v-container>
              </div>
            </v-col>
          </v-row>
        </v-container>

        <!-- Logo Showcase Section -->
        <v-container fluid class="logo-showcase-section">
          <v-container>
            <v-row justify="center" class="my-8">
              <v-col cols="12" md="6" lg="4" class="text-center">
                <v-card elevation="8" class="pa-8 logo-showcase-card">
                  <v-img :src="logoEscuelaTecnica" alt="Logo Escuela Técnica" max-width="200" class="mx-auto mb-6 logo-main" />
                  <h3 class="text-h4 font-weight-bold mb-3 text-primary">Escuela Técnica UAP</h3>
                  <p class="text-h6 text-medium-emphasis mb-4">Formación de excelencia desde 2016</p>
                  <v-divider class="mb-4"></v-divider>
                  <p class="text-body-1">
                    Comprometidos con la educación técnica y el desarrollo profesional de nuestra comunidad amazónica.
                  </p>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Vision y Mision Cards -->
        <v-container fluid class="vision-mission-section">
          <v-container>
            <v-row>
              <v-col cols="12" md="6">
                <div class="card-3d vision-card">
                  <div class="card-bg"></div>
                  <div class="card-wrap">
                    <div class="card-outline"></div>
                    <div class="card-content">
                      <div class="card-icon">
                        <v-icon size="32" color="white">mdi-eye</v-icon>
                      </div>
                      <h3 class="card-title">Visión</h3>
                      <p class="card-description">
                        Ser una Dirección de Educación Superior Tecnológica acreditada y reconocida a nivel departamental y nacional que
                        brinde una educación basada en la investigación, formando profesionales técnicos de excelencia que lideren el
                        mercado laboral regional.
                      </p>
                      <div class="card-features">
                        <v-chip color="white" variant="outlined" size="small">
                          <v-icon start>mdi-trophy</v-icon>
                          Excelencia
                        </v-chip>
                        <v-chip color="white" variant="outlined" size="small">
                          <v-icon start>mdi-leaf</v-icon>
                          Sostenibilidad
                        </v-chip>
                      </div>
                    </div>
                  </div>
                </div>
              </v-col>

              <v-col cols="12" md="6">
                <div class="card-3d mission-card">
                  <div class="card-bg"></div>
                  <div class="card-wrap">
                    <div class="card-outline"></div>
                    <div class="card-content">
                      <div class="card-icon">
                        <v-icon size="32" color="white">mdi-target</v-icon>
                      </div>
                      <h3 class="card-title">Misión</h3>
                      <p class="card-description">
                        Ser un centro tecnológico en la formación de profesionales idóneos, con excelencia académica, pensamiento crítico y
                        compromiso social, que desarrolle la investigación y la tecnología.
                      </p>
                      <div class="card-features">
                        <v-chip color="white" variant="outlined" size="small">
                          <v-icon start>mdi-lightbulb</v-icon>
                          Innovación
                        </v-chip>
                        <v-chip color="white" variant="outlined" size="small">
                          <v-icon start>mdi-handshake</v-icon>
                          Compromiso
                        </v-chip>
                      </div>
                    </div>
                  </div>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Cursos de Idiomas Section -->
        <v-container fluid class="idiomas-section">
          <v-container>
            <div class="section-header">
              <h2>Cursos de Idiomas</h2>
              <p>Programas especializados en diferentes idiomas para ampliar tus horizontes</p>
            </div>

            <v-row>
              <v-col cols="12" sm="6" lg="3" v-for="idioma in idiomas" :key="idioma.id">
                <v-card class="idioma-card fill-height" elevation="8" @click="selectIdioma(idioma.id)" hover>
                  <v-card-text class="pa-6">
                    <div class="text-center mb-4">
                      <div class="idioma-flag">{{ idioma.flag }}</div>
                    </div>
                    <h3 class="text-h5 font-weight-bold mb-2">{{ idioma.nombre }}</h3>
                    <p class="text-body-2 text-medium-emphasis mb-4">{{ idioma.descripcion }}</p>

                    <div class="mb-4">
                      <v-chip v-for="nivel in idioma.niveles" :key="nivel" size="small" class="ma-1" color="primary" variant="outlined">
                        {{ nivel }}
                      </v-chip>
                    </div>
                  </v-card-text>

                  <v-card-actions>
                    <v-btn color="primary" variant="elevated" block append-icon="mdi-arrow-top-right"> Ver Detalles </v-btn>
                  </v-card-actions>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Cursos Técnicos Section -->
        <v-container fluid class="cursos-tecnicos-section">
          <v-container>
            <div class="section-header">
              <h2>Cursos Técnicos</h2>
              <p>Formación especializada en tecnología y habilidades digitales</p>
            </div>

            <v-row>
              <v-col cols="12" sm="6" lg="4" v-for="curso in cursosTecnicos" :key="curso.id">
                <v-card class="curso-card fill-height" elevation="4" hover>
                  <v-card-text class="pa-6">
                    <div class="curso-icon mb-4">
                      <span>{{ curso.icon }}</span>
                    </div>
                    <h3 class="text-h6 font-weight-bold mb-2">{{ curso.nombre }}</h3>
                    <p class="text-body-2 text-medium-emphasis mb-4">{{ curso.descripcion }}</p>

                    <v-divider class="mb-4"></v-divider>

                    <div class="curso-info">
                      <v-row dense>
                        <v-col cols="6">
                          <div class="text-caption text-medium-emphasis">Duración</div>
                          <div class="text-body-2 font-weight-medium">{{ curso.duracion }}</div>
                        </v-col>
                        <v-col cols="6">
                          <div class="text-caption text-medium-emphasis">Modalidad</div>
                          <div class="text-body-2 font-weight-medium">{{ curso.modalidad }}</div>
                        </v-col>
                      </v-row>
                    </div>
                  </v-card-text>

                  <v-card-actions class="pa-6 pt-0">
                    <v-btn color="primary" variant="tonal" block> Más Información </v-btn>
                  </v-card-actions>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Estructura del Programa Section -->
        <v-container fluid class="estructura-section">
          <v-container>
            <div class="section-header">
              <h2>Estructura del Programa de Inglés</h2>
              <p>Sistema modular diseñado para diferentes edades y niveles</p>
            </div>

            <v-row justify="center">
              <v-col cols="12" md="10">
                <div class="programa-tree">
                  <v-row justify="center" class="mb-8">
                    <v-col cols="12" md="6">
                      <v-card color="success" dark class="main-node text-center pa-6" elevation="8">
                        <v-img
                          :src="logoEscuelaTecnica"
                          alt="Logo Escuela Técnica"
                          max-width="60"
                          max-height="60"
                          class="mx-auto mb-3 logo-small"
                        />
                        <h3 class="text-h5 font-weight-bold">Programa Idioma Inglés</h3>
                      </v-card>
                    </v-col>
                  </v-row>

                  <v-row>
                    <v-col cols="12" md="4" v-for="modalidad in modalidades" :key="modalidad.id">
                      <v-card class="fill-height pa-4" elevation="4">
                        <v-card-title class="text-h6 font-weight-bold text-center">
                          {{ modalidad.titulo }}
                        </v-card-title>
                        <v-card-text class="text-center">
                          <p class="text-body-2 mb-4">{{ modalidad.descripcion }}</p>
                          <v-chip color="success" variant="tonal" size="small" class="certification-chip">
                            {{ modalidad.certificacion }}
                          </v-chip>
                        </v-card-text>
                      </v-card>
                    </v-col>
                  </v-row>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Pilares Fundamentales Section -->
        <v-container fluid class="pilares-section">
          <v-container>
            <div class="section-header">
              <h2>Pilares Fundamentales</h2>
              <p>Los principios que guían nuestra formación técnica</p>
            </div>

            <v-row>
              <v-col cols="12" v-for="(pilar, index) in pilaresFundamentales" :key="index">
                <v-card class="pilar-card" elevation="2" hover>
                  <v-card-text class="pa-6">
                    <v-row align="center">
                      <v-col cols="auto">
                        <div class="pilar-number">{{ String(index + 1).padStart(2, '0') }}</div>
                      </v-col>
                      <v-col>
                        <h3 class="text-h6 font-weight-bold mb-2">{{ pilar.titulo }}</h3>
                        <p class="text-body-2 text-medium-emphasis mb-0">{{ pilar.descripcion }}</p>
                      </v-col>
                      <v-col cols="auto">
                        <div class="pilar-icon">{{ pilar.icon }}</div>
                      </v-col>
                    </v-row>
                  </v-card-text>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Contact Section -->
        <v-container fluid class="contact-section">
          <v-container>
            <v-row align="center">
              <v-col cols="12" md="8">
                <div class="contact-info">
                  <h2 class="text-h3 font-weight-bold mb-4">¿Listo para comenzar?</h2>
                  <p class="text-h6 mb-8">Únete a la Escuela Técnica y potencia tu futuro profesional</p>

                  <v-row>
                    <v-col cols="12" md="6" v-for="contacto in contactDetails" :key="contacto.icon">
                      <div class="contact-item d-flex ga-4">
                        <v-icon size="24" color="amber">{{ contacto.icon }}</v-icon>
                        <div>
                          <div class="font-weight-bold text-amber mb-1">{{ contacto.titulo }}</div>
                          <p class="text-body-2 mb-0" v-html="contacto.descripcion"></p>
                        </div>
                      </div>
                    </v-col>
                  </v-row>
                </div>
              </v-col>

              <v-col cols="12" md="4" class="text-center">
                <div class="contact-cta">
                  <v-btn color="amber" size="large" variant="elevated" class="mb-4" block> Inscríbete Ahora </v-btn>
                  <v-btn color="white" size="large" variant="outlined" block> Más Información </v-btn>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>
      </div>
    </v-main>
  </v-app>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import logo from '@/assets/images/UAP-DIGITAL-BLANCO.png';
import logoEscuelaTecnica from '@/assets/images/logoEscuelaTecnica2.png';
import { MenuOutlined } from '@ant-design/icons-vue';
import { useDisplay } from 'vuetify';

const { mdAndUp } = useDisplay();
const drawer = ref(false);

// Data
const idiomas = ref([
  {
    id: 'ingles',
    nombre: 'Inglés',
    descripcion: 'Programa Técnico Universitario Medio y Superior',
    flag: '🇺🇸',
    niveles: ['KIDS (8-11 años)', 'JUNIOR (12-16 años)', 'Técnico Superior']
  },
  {
    id: 'espanol',
    nombre: 'Español',
    descripcion: 'Para estudiantes extranjeros',
    flag: '🇪🇸',
    niveles: ['Básico', 'Intermedio', 'Avanzado']
  },
  {
    id: 'portugues',
    nombre: 'Portugués',
    descripcion: 'Conexión con nuestros vecinos brasileños',
    flag: '🇧🇷',
    niveles: ['Básico', 'Intermedio', 'Conversacional']
  },
  {
    id: 'kabiñena',
    nombre: 'Kabineña',
    descripcion: 'Lengua originaria de la región',
    flag: '🏞️',
    niveles: ['Iniciación', 'Cultural', 'Preservación']
  }
]);

const cursosTecnicos = ref([
  {
    id: 1,
    nombre: 'Computación Básica',
    descripcion: 'Fundamentos de informática y ofimática',
    duracion: '3 meses',
    modalidad: 'Presencial',
    icon: '💻'
  },
  {
    id: 2,
    nombre: 'Mantenimiento y Reparación de Computadoras',
    descripcion: 'Especialización en hardware y diagnóstico',
    duracion: '6 meses',
    modalidad: 'Teórico-Práctico',
    icon: '🔧'
  },
  {
    id: 3,
    nombre: 'Diseño Gráfico',
    descripcion: 'Creatividad digital y diseño visual',
    duracion: '4 meses',
    modalidad: 'Presencial',
    icon: '🎨'
  },
  {
    id: 4,
    nombre: 'Edición de Audio y Video',
    descripcion: 'Producción multimedia profesional',
    duracion: '5 meses',
    modalidad: 'Práctico',
    icon: '🎬'
  },
  {
    id: 5,
    nombre: 'Robótica con Arduino',
    descripcion: 'Programación y automatización',
    duracion: '4 meses',
    modalidad: 'Experimental',
    icon: '🤖'
  },
  {
    id: 6,
    nombre: 'Computación Ofimática',
    descripcion: 'Suite de oficina y productividad',
    duracion: '2 meses',
    modalidad: 'Intensivo',
    icon: '📊'
  }
]);

const modalidades = ref([
  {
    id: 1,
    titulo: 'Modalidad Regular',
    descripcion: 'Sistema Regular (3 años)',
    certificacion: 'Título a Nivel Técnico Universitario Medio'
  },
  {
    id: 2,
    titulo: 'Modalidad Acelerado',
    descripcion: 'Sistema acelerado',
    certificacion: 'Título a Nivel Técnico Universitario Superior'
  },
  {
    id: 3,
    titulo: 'Formación Continua',
    descripcion: 'English Kids and Junior',
    certificacion: 'Certificación a la culminación de módulos'
  }
]);

const pilaresFundamentales = ref([
  {
    titulo: 'Implementación de Programas Técnicos',
    descripcion: 'Consolidar la implementación de la Escuela Técnica con Programas Técnicos y Formación Continua',
    icon: '🏗️'
  },
  {
    titulo: 'Alianzas Estratégicas',
    descripcion: 'Consolidar alianzas estratégicas con instituciones públicas y privadas para fortalecer las ofertas formativas',
    icon: '🤝'
  },
  {
    titulo: 'Procesos Académicos',
    descripcion: 'Desarrollar procesos académicos y administrativos de los Programas Técnicos y Formación Permanente',
    icon: '📚'
  },
  {
    titulo: 'Formación Continua',
    descripcion: 'Fortalecer e Implementar Cursos de Formación Continua en la UAP',
    icon: '🔄'
  }
]);

const contactDetails = ref([
  {
    icon: 'mdi-phone',
    titulo: 'Teléfonos',
    descripcion: '(591-3) 842 2135 - 842 2136 - 842 2193'
  },
  {
    icon: 'mdi-map-marker',
    titulo: 'Ubicación',
    descripcion: 'Campus Universitario Av. Las Palmas<br>Cobija - Pando - Bolivia'
  },
  {
    icon: 'mdi-office-building',
    titulo: 'Edificio Rectorado',
    descripcion: 'Calle Bruno Racua lado Plaza Potosí'
  }
]);

// Methods
const selectIdioma = (idiomaId: string) => {
  console.log(`Idioma seleccionado: ${idiomaId}`);
  // Implementar lógica para mostrar más detalles
};
</script>

<style scoped lang="scss">
@import '@/assets/scss/variables';

// Header styles (from your original component)
.btn-header {
  transition: all 0.45s ease;
  text-transform: uppercase !important;
  font-weight: 600 !important;

  &:hover {
    background-color: $azul-cobalto;
    transform: translateY(-5px);
  }
}

// Main styles
.escuela-tecnica-page {
  min-height: 100vh;
}

// Hero Section
.hero-section {
  background: linear-gradient(135deg, #1e40af 0%, #7c3aed 100%);
  color: white;
  padding: 120px 0 80px;
  position: relative;
  overflow: hidden;

  &::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: url("data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='hero-pattern' x='0' y='0' width='200' height='200' patternUnits='userSpaceOnUse'><circle cx='100' cy='100' r='3' fill='%23ffffff' opacity='0.1'/></pattern></defs><rect width='1000' height='1000' fill='url(%23hero-pattern)'/></svg>");
    opacity: 0.5;
  }
}

.hero-content {
  position: relative;
  z-index: 2;
}

.hero-title {
  font-size: 4rem;
  font-weight: 800;
  margin-bottom: 1rem;
  line-height: 1.1;

  @media (max-width: 768px) {
    font-size: 2.5rem;
  }
}

.char {
  display: inline-block;
  opacity: 0;
  transform: translateY(20px);
  animation: charSlideIn 0.8s ease forwards;
  animation-delay: calc(var(--i) * 0.1s);
}

.hero-subtitle {
  font-size: 1.5rem;
  font-weight: 600;
  margin-bottom: 1.5rem;
  opacity: 0.9;
}

.hero-description {
  font-size: 1.2rem;
  line-height: 1.6;
  opacity: 0.85;
}

.stat-number {
  font-size: 2.5rem;
  font-weight: 700;
  color: #fbbf24;
}

.stat-label {
  font-size: 0.9rem;
  opacity: 0.8;
}

// Hero Visual
.floating-logo {
  animation: float 6s ease-in-out infinite;
}

.logo-container {
  width: 200px;
  height: 200px;
  margin: 0 auto;
}

.logo-circle {
  width: 100%;
  height: 100%;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  backdrop-filter: blur(20px);
  border: 2px solid rgba(255, 255, 255, 0.2);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.05);
    box-shadow: 0 25px 50px rgba(0, 0, 0, 0.3);
  }
}

// Logo Styles
.logo-image {
  filter: brightness(1.2) contrast(1.1) drop-shadow(0 4px 8px rgba(0, 0, 0, 0.3));
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.1);
    filter: brightness(1.4) contrast(1.2) drop-shadow(0 6px 12px rgba(0, 0, 0, 0.4));
  }
}

.logo-main {
  filter: drop-shadow(0 4px 8px rgba(0, 0, 0, 0.1));
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.05);
    filter: drop-shadow(0 6px 12px rgba(0, 0, 0, 0.15));
  }
}

.logo-small {
  filter: brightness(1.2) drop-shadow(0 2px 4px rgba(0, 0, 0, 0.2));
}

// Logo Showcase Section
.logo-showcase-section {
  padding: 4rem 0;
  background: linear-gradient(135deg, rgba(30, 64, 175, 0.02) 0%, rgba(124, 58, 237, 0.02) 100%);
}

.logo-showcase-card {
  border-radius: 24px !important;
  border-top: 4px solid #1e40af;
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-10px);
    box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
  }
}

// Section Headers
.section-header {
  text-align: center;
  margin-bottom: 4rem;

  h2 {
    font-size: 3rem;
    font-weight: 700;
    margin-bottom: 1rem;
    background: linear-gradient(135deg, #1e40af, #7c3aed);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;

    @media (max-width: 768px) {
      font-size: 2rem;
    }
  }

  p {
    font-size: 1.2rem;
    color: #64748b;
  }
}

// Vision Mission Section
.vision-mission-section {
  padding: 6rem 0;
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(10px);
}

// Cards 3D Styles
.card-3d {
  --radius: 24px;
  position: relative;
  width: 100%;
  min-height: 420px;
  transform: rotate(-1deg) skewX(1deg);
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  cursor: pointer;
}

.vision-card {
  --primary: #1e40af;
  --secondary: #60a5fa;
}

.mission-card {
  --primary: #960505;
  --secondary: #d33434;
  transform: rotate(1deg) skewX(-1deg);
}

.card-bg::before {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: calc(var(--radius) * 1.1);
  background: var(--primary);
  filter: blur(8px);
  box-shadow:
    -8px 8px 0 0 rgba(30, 64, 175, 0.4),
    -16px 16px 0 0 rgba(30, 64, 175, 0.3),
    -24px 24px 8px 0 rgba(30, 64, 175, 0.25);
}

.card-wrap {
  border-radius: var(--radius);
  overflow: hidden;
  height: 100%;
  transform: translate(8px, -8px);
  padding: 4px;
  background: linear-gradient(135deg, #f1f5f9 0%, var(--secondary) 100%);
  transition: all 0.4s ease;
}

.card-outline {
  position: absolute;
  overflow: hidden;
  inset: 0;
  opacity: 0;
  border-radius: inherit;
  transition: all 0.6s ease;

  &::before {
    content: '';
    position: absolute;
    inset: 3px;
    width: 150px;
    height: 400px;
    margin: auto;
    background: linear-gradient(to right, transparent 0%, white 50%, transparent 100%);
    animation: spin 4s linear infinite;
    animation-play-state: paused;
  }
}

.card-content {
  height: 100%;
  border-radius: calc(var(--radius) * 0.85);
  padding: 2.5rem;
  background: linear-gradient(135deg, var(--secondary) 0%, var(--primary) 100%);
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  transition: all 0.4s ease;
}

.card-icon {
  width: 60px;
  height: 60px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  backdrop-filter: blur(10px);
}

.card-title {
  font-size: 1.8rem;
  font-weight: 700;
  color: white;
  margin: 0;
}

.card-description {
  font-size: 1rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.95);
  margin: 0;
  flex-grow: 1;
}

.card-features {
  display: flex;
  gap: 1rem;
  margin-top: auto;
}

// Hover effects
.card-3d:hover {
  transform: rotate(0deg) skewX(0deg) scale(1.02);

  .card-wrap {
    transform: translate(12px, -12px);
  }

  .card-outline {
    opacity: 1;

    &::before {
      animation-play-state: running;
    }
  }
}

// Idiomas Section
.idiomas-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, rgba(30, 64, 175, 0.05) 0%, rgba(124, 58, 237, 0.05) 100%);
}

.idioma-card {
  transition: all 0.3s ease;
  border-top: 4px solid #1e40af;
  border-radius: 16px !important;

  &:hover {
    transform: translateY(-10px);
  }
}

.idioma-flag {
  font-size: 3rem;
  margin-bottom: 1rem;
}

// Cursos Técnicos Section
.cursos-tecnicos-section {
  padding: 6rem 0;
  background: white;
}

.curso-card {
  transition: all 0.3s ease;
  border: 1px solid rgba(30, 64, 175, 0.1);
  border-radius: 16px !important;

  &:hover {
    transform: translateY(-5px);
    border-color: #1e40af;
  }
}

.curso-icon {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, #1e40af, #7c3aed);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 2rem;
}

// Estructura Section
.estructura-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, rgba(5, 150, 105, 0.05) 0%, rgba(234, 88, 12, 0.05) 100%);
}

.main-node {
  border-radius: 16px !important;
}

.certification-chip {
  white-space: normal;
  height: auto;
  padding: 8px 12px;
}

// Pilares Section
.pilares-section {
  padding: 6rem 0;
  background: white;
}

.pilar-card {
  transition: all 0.3s ease;
  border-left: 4px solid #1e40af;
  border-radius: 16px !important;

  &:hover {
    transform: translateX(10px);
    border-left-color: #7c3aed;
  }
}

.pilar-number {
  font-size: 3rem;
  font-weight: 700;
  color: #1e40af;
  line-height: 1;
}

.pilar-icon {
  font-size: 2.5rem;
}

// Contact Section
.contact-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, #0f172a 0%, #1e40af 100%);
  color: white;
}

.contact-item {
  margin-bottom: 2rem;
}

// Animations
@keyframes charSlideIn {
  0% {
    opacity: 0;
    transform: translateY(20px) scale(0.8);
  }
  100% {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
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

@keyframes spin {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

// Responsive adjustments
@media (max-width: 768px) {
  .hero-section {
    padding: 100px 0 60px;
  }

  .section-header {
    margin-bottom: 2rem;
  }

  .card-content {
    padding: 1.5rem;
  }

  .pilar-number {
    font-size: 2rem;
  }

  .logo-container {
    width: 150px;
    height: 150px;
  }

  .logo-showcase-section {
    padding: 2rem 0;
  }
}

@media (max-width: 480px) {
  .hero-title {
    font-size: 2rem;
  }

  .section-header h2 {
    font-size: 1.8rem;
  }

  .card-content {
    padding: 1rem;
  }

  .curso-card,
  .idioma-card {
    margin-bottom: 1rem;
  }
}
</style>
