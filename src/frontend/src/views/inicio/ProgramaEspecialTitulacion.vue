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
      <div class="pet-page">
        <!-- Hero Section -->
        <v-container fluid class="hero-section pa-0">
          <v-row no-gutters class="fill-height">
            <v-col cols="12">
              <div class="hero-content">
                <v-container>
                  <v-row align="center" class="fill-height">
                    <v-col cols="12" md="7">
                      <div class="hero-text">
                        <div class="hero-badge mb-4">
                          <v-chip color="white" variant="elevated" size="large" class="font-weight-bold">
                            <v-icon start color="red">mdi-school</v-icon>
                            Resolución N° 098/2016
                          </v-chip>
                        </div>
                        <h1 class="hero-title">
                          <span
                            class="char"
                            v-for="(char, index) in 'Programa Especial'.split('')"
                            :key="index"
                            :style="{ '--i': index + 1 }"
                          >
                            {{ char === ' ' ? '\u00A0' : char }}
                          </span>
                          <br />
                          <span class="hero-subtitle-text">de Titulación</span>
                        </h1>
                        <p class="hero-subtitle">Universidad Amazónica de Pando</p>
                        <p class="hero-description">
                          Una alternativa efectiva para egresados que culminaron su plan de estudios pero no lograron titularse en su
                          momento. ¡Tu título profesional te espera!
                        </p>

                        <div class="hero-actions mt-8">
                          <v-btn
                            color="success"
                            size="large"
                            variant="elevated"
                            class="mr-4 mb-4 green-button"
                            @click="contactWhatsApp('main')"
                          >
                            <v-icon start color="white">mdi-whatsapp</v-icon>
                            Solicitar Información
                          </v-btn>
                          <v-btn
                            color="transparent"
                            size="x-large"
                            variant="outlined"
                            class="mb-4 white-border"
                            @click="scrollToSection('requisitos')"
                          >
                            <v-icon start>mdi-file-document</v-icon>
                            Ver Requisitos
                          </v-btn>
                        </div>

                        <v-row class="hero-stats mt-8">
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">1788+</div>
                            <div class="stat-label">Estudiantes Beneficiados</div>
                          </v-col>
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">5</div>
                            <div class="stat-label">Modalidades</div>
                          </v-col>
                          <v-col cols="4" class="text-center">
                            <div class="stat-number">5 meses</div>
                            <div class="stat-label">Duración Máxima</div>
                          </v-col>
                        </v-row>
                      </div>
                    </v-col>

                    <v-col cols="12" md="5" class="text-center">
                      <div class="hero-visual">
                        <div class="floating-logo-container">
                          <div class="logo-main-circle">
                            <v-img :src="logoPET" alt="Logo PET" max-width="200" max-height="200" class="pet-logo-main" />
                          </div>
                          <div class="floating-elements">
                            <div class="floating-element element-1">🎓</div>
                            <div class="floating-element element-2">📚</div>
                            <div class="floating-element element-3">🏆</div>
                            <div class="floating-element element-4">✨</div>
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

        <!-- ¿Qué es el PET? Section -->
        <v-container fluid class="what-is-pet-section">
          <div class="institutional-bg-pattern"></div>
          <v-container>
            <div class="section-header mb-12">
              <h2 class="titulo-llamativo mb-4">¿Qué es el PET?</h2>
              <p>Una segunda oportunidad para alcanzar tu título profesional</p>
            </div>

            <v-row>
              <v-col cols="12" lg="6">
                <div class="info-card-3d">
                  <div class="info-card-bg"></div>
                  <div class="info-card-wrap">
                    <div class="info-card-content">
                      <div class="info-icon mb-6">
                        <v-img :src="logoPET" alt="Logo PET" max-width="80" max-height="80" />
                      </div>
                      <h3 class="info-title mb-4">Programa Oficial</h3>
                      <p class="info-description mb-6">
                        Iniciativa académica creada mediante <strong>Resolución N.º 098/2016</strong>
                        del Honorable Consejo Universitario de la UAP, diseñada específicamente para brindar una alternativa efectiva de
                        titulación.
                      </p>
                      <div class="info-highlights">
                        <div class="highlight-item">
                          <v-icon color="red" class="mr-2">mdi-check-circle</v-icon>
                          <span>Reconocimiento oficial</span>
                        </div>
                        <div class="highlight-item">
                          <v-icon color="red" class="mr-2">mdi-check-circle</v-icon>
                          <span>Título en Provisión Nacional</span>
                        </div>
                        <div class="highlight-item">
                          <v-icon color="red" class="mr-2">mdi-check-circle</v-icon>
                          <span>Acompañamiento académico</span>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </v-col>

              <v-col cols="12" lg="6">
                <div class="target-audience-card">
                  <h3 class="text-h4 font-weight-bold mb-6 text-blue">¿A quiénes está dirigido?</h3>

                  <div class="audience-grid">
                    <v-card class="audience-item" elevation="4">
                      <v-card-text class="pa-6">
                        <div class="audience-icon mb-4">
                          <v-icon size="40" color="blue">mdi-account-school</v-icon>
                        </div>
                        <h4 class="text-h6 font-weight-bold mb-3">Egresados UAP</h4>
                        <p class="text-body-2 mb-3">
                          Egresados de la Universidad Amazónica de Pando que hayan finalizado su plan de estudios hace
                          <strong>3 años o más</strong>.
                        </p>
                        <v-chip color="blue" variant="tonal" size="small">3+ años</v-chip>
                      </v-card-text>
                    </v-card>

                    <v-card class="audience-item" elevation="4">
                      <v-card-text class="pa-6">
                        <div class="audience-icon mb-4">
                          <v-icon size="40" color="red">mdi-school-outline</v-icon>
                        </div>
                        <h4 class="text-h6 font-weight-bold mb-3">Otras Universidades</h4>
                        <p class="text-body-2 mb-3">
                          Egresados de otras universidades del sistema público que hayan finalizado su plan de estudios hace
                          <strong>más de 5 años</strong>.
                        </p>
                        <v-chip color="red" variant="tonal" size="small">5+ años</v-chip>
                      </v-card-text>
                    </v-card>
                  </div>

                  <v-alert type="info" variant="tonal" class="mt-6" border="start" border-color="blue">
                    <strong>Importante:</strong> Solo se admite a postulantes cuyas carreras estén habilitadas en la UAP.
                  </v-alert>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Modalidades Section -->
        <v-container fluid class="modalidades-section">
          <div class="institutional-bg-pattern-2"></div>
          <v-container>
            <div class="section-header mb-12">
              <h2>Modalidades de Titulación</h2>
              <p>Elige la modalidad que mejor se adapte a tu perfil profesional</p>
            </div>

            <v-row>
              <v-col cols="12" sm="6" lg="3" v-for="modalidad in modalidades" :key="modalidad.id">
                <v-card class="modalidad-card fill-height" elevation="8" :class="modalidad.featured ? 'featured' : ''" hover>
                  <div v-if="modalidad.featured" class="featured-badge">
                    <v-chip color="red" variant="elevated" size="small">
                      <v-icon start>mdi-star</v-icon>
                      Más Popular
                    </v-chip>
                  </div>

                  <v-card-text class="pa-6 text-center">
                    <div class="modalidad-icon mb-4">
                      <v-icon :color="modalidad.color" size="60">{{ modalidad.icon }}</v-icon>
                    </div>
                    <h3 class="text-h5 font-weight-bold mb-3">{{ modalidad.nombre }}</h3>
                    <p class="text-body-2 text-medium-emphasis mb-4">{{ modalidad.descripcion }}</p>

                    <v-divider class="mb-4"></v-divider>

                    <div class="modalidad-details">
                      <div class="detail-item mb-2">
                        <v-icon size="16" color="success" class="mr-2">mdi-clock</v-icon>
                        <span class="text-caption">{{ modalidad.duracion }}</span>
                      </div>
                      <div class="detail-item mb-2">
                        <v-icon size="16" color="info" class="mr-2">mdi-target</v-icon>
                        <span class="text-caption">{{ modalidad.enfoque }}</span>
                      </div>
                    </div>
                  </v-card-text>

                  <v-card-actions class="pa-6 pt-0">
                    <v-btn
                      color="success"
                      variant="elevated"
                      block
                      class="green-button"
                      @click="contactWhatsApp('modalidad', modalidad.nombre)"
                    >
                      <v-icon start color="white">mdi-whatsapp</v-icon>
                      Consultar
                    </v-btn>
                  </v-card-actions>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Requisitos Section -->
        <v-container fluid class="requisitos-section" id="requisitos">
          <div class="institutional-bg-pattern-3"></div>
          <v-container>
            <div class="section-header mb-12">
              <h2 class="titulo-llamativo mb-4">Requisitos de Admisión</h2>
              <p>Documentación necesaria para iniciar tu proceso de titulación</p>
            </div>

            <v-row>
              <v-col cols="12" lg="8">
                <div class="requisitos-grid">
                  <v-card v-for="(requisito, index) in requisitos" :key="index" class="requisito-card mb-4" elevation="2" hover>
                    <v-card-text class="pa-4">
                      <v-row align="center">
                        <v-col cols="auto">
                          <div class="requisito-number">{{ String(index + 1).padStart(2, '0') }}</div>
                        </v-col>
                        <v-col>
                          <h4 class="text-h6 font-weight-bold mb-1">{{ requisito.nombre }}</h4>
                          <p class="text-body-2 text-medium-emphasis mb-0">{{ requisito.descripcion }}</p>
                        </v-col>
                        <v-col cols="auto">
                          <v-icon :color="requisito.importante ? 'red' : 'blue'" size="24">
                            {{ requisito.importante ? 'mdi-alert-circle' : 'mdi-file-document' }}
                          </v-icon>
                        </v-col>
                      </v-row>
                    </v-card-text>
                  </v-card>
                </div>
              </v-col>

              <v-col cols="12" lg="4">
                <v-card class="requisitos-summary" elevation="8">
                  <v-card-text class="pa-6 text-center text-white">
                    <v-icon size="80" color="white" class="mb-4">mdi-file-check</v-icon>
                    <h3 class="text-h5 font-weight-bold mb-4">Documentos Importantes</h3>
                    <p class="text-body-1 mb-6">
                      Todos los documentos deben estar <strong>debidamente legalizados</strong>
                      para ser válidos en el proceso.
                    </p>

                    <v-btn
                      color="success"
                      size="large"
                      variant="elevated"
                      block
                      class="mb-4 green-button"
                      @click="contactWhatsApp('requisitos')"
                    >
                      <v-icon start color="white">mdi-whatsapp</v-icon>
                      Asesoría Personalizada
                    </v-btn>

                    <v-btn color="transparent" variant="outlined" block class="white-border">
                      <v-icon start>mdi-download</v-icon>
                      Descargar Lista
                    </v-btn>
                  </v-card-text>
                </v-card>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Evaluación Section -->
        <v-container fluid class="evaluacion-section">
          <v-container>
            <div class="section-header mb-12">
              <h1 class="titulo-llamativo mb-4">Evaluación y Aprobación</h1>
              <p>Conoce cómo será evaluado tu trabajo de titulación</p>
            </div>

            <v-row justify="center">
              <v-col cols="12" md="10">
                <div class="evaluacion-card">
                  <v-row>
                    <v-col cols="12" md="8">
                      <div class="evaluacion-content">
                        <h3 class="text-h4 font-weight-bold mb-6 text-blue">Sistema de Evaluación</h3>

                        <div class="evaluacion-breakdown">
                          <div class="evaluation-item">
                            <div class="evaluation-bar">
                              <div class="bar-fill" style="width: 60%"></div>
                              <span class="bar-label">60%</span>
                            </div>
                            <div class="evaluation-info">
                              <h4 class="text-h6 font-weight-bold">Informe Escrito</h4>
                              <p class="text-body-2">Documento técnico que demuestre dominio del tema</p>
                            </div>
                          </div>

                          <div class="evaluation-item">
                            <div class="evaluation-bar">
                              <div class="bar-fill red" style="width: 40%"></div>
                              <span class="bar-label">40%</span>
                            </div>
                            <div class="evaluation-info">
                              <h4 class="text-h6 font-weight-bold">Defensa Oral</h4>
                              <p class="text-body-2">Presentación y sustentación ante tribunal</p>
                            </div>
                          </div>
                        </div>

                        <v-divider class="my-6"></v-divider>

                        <div class="grading-info">
                          <h4 class="text-h6 font-weight-bold mb-4">Escala de Calificación</h4>
                          <div class="grade-items">
                            <v-chip color="success" variant="tonal" class="ma-1"> 51-70: Suficiente </v-chip>
                            <v-chip color="info" variant="tonal" class="ma-1"> 71-85: Sobresaliente </v-chip>
                            <v-chip color="warning" variant="tonal" class="ma-1"> 86-100: Excelente </v-chip>
                          </div>
                        </div>
                      </div>
                    </v-col>

                    <v-col cols="12" md="4" class="text-center">
                      <div class="nota-minima-card">
                        <div class="nota-circle">
                          <span class="nota-number">51</span>
                          <span class="nota-label">puntos</span>
                        </div>
                        <h4 class="text-h6 font-weight-bold mt-4 mb-2">Nota Mínima</h4>
                        <p class="text-body-2">Para aprobar tu modalidad de titulación</p>
                      </div>
                    </v-col>
                  </v-row>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Beneficios Section -->
        <v-container fluid class="beneficios-section">
          <div class="institutional-bg-pattern-4"></div>
          <v-container>
            <div class="section-header mb-12">
              <h2 class="titulo-llamativo mb-4">Beneficios del Programa</h2>
              <p>Las ventajas de elegir el PET para tu titulación</p>
            </div>

            <v-row>
              <v-col cols="12" sm="6" lg="4" v-for="beneficio in beneficios" :key="beneficio.id">
                <div class="beneficio-card">
                  <div class="beneficio-icon">
                    <v-icon :color="beneficio.color" size="50">{{ beneficio.icon }}</v-icon>
                  </div>
                  <h3 class="beneficio-title">{{ beneficio.titulo }}</h3>
                  <p class="beneficio-description">{{ beneficio.descripcion }}</p>
                </div>
              </v-col>
            </v-row>
          </v-container>
        </v-container>

        <!-- Contact CTA Section -->
        <v-container fluid class="contact-cta-section">
          <v-container>
            <v-row justify="center">
              <v-col cols="12" md="10" lg="8">
                <v-card class="contact-cta-card" elevation="12" color="red">
                  <v-card-text class="pa-8 text-center text-white">
                    <v-img :src="logoPET" alt="Logo PET" max-width="100" max-height="100" class="mx-auto mb-6 pet-logo-white" />

                    <h2 class="titulo-llamativo mb-4">¡Tu título te está esperando!</h2>
                    <p class="parrafo-llamativo mb-8">
                      No dejes pasar más tiempo. <span class="resalta">Inicia tu proceso de titulación hoy mismo</span> y obtén el
                      reconocimiento profesional que mereces.
                    </p>

                    <div class="contact-buttons">
                      <v-btn
                        class="mb-4 whatsapp-btn"
                        color="success"
                        size="x-large"
                        variant="elevated"
                        @click="contactWhatsApp('responsable')"
                      >
                        <v-icon start color="white">mdi-whatsapp</v-icon>
                        Contactar Responsable PET
                      </v-btn>

                      <v-btn class="mb-4 whatsapp-btn" color="success" size="x-large" variant="elevated" @click="contactWhatsApp('jefe')">
                        <v-icon start color="white">mdi-whatsapp</v-icon>
                        Contactar Jefe de Unidad
                      </v-btn>
                    </div>

                    <div class="contact-info mt-8">
                      <v-row>
                        <v-col cols="12" md="6">
                          <div class="contact-person">
                            <h4 class="responsable-info">Responsable PET</h4>
                            <p class="responsable-info">+591 71117639</p>
                          </div>
                        </v-col>
                        <v-col cols="12" md="6">
                          <div class="contact-person">
                            <h4 class="responsable-info">Jefe de Unidad CPEyFP</h4>
                            <p class="responsable-info">+591 74775853</p>
                          </div>
                        </v-col>
                      </v-row>
                    </div>
                  </v-card-text>
                </v-card>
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
import logoPET from '@/assets/images/PET.png';
import { MenuOutlined } from '@ant-design/icons-vue';
import { useDisplay } from 'vuetify';

const { mdAndUp } = useDisplay();
const drawer = ref(false);

// Data
const modalidades = ref([
  {
    id: 1,
    nombre: 'Tesis',
    descripcion: 'Investigación original que aporta nuevo conocimiento al área de estudio',
    icon: 'mdi-book-open-variant',
    color: 'blue',
    duracion: 'Hasta 5 meses',
    enfoque: 'Investigación',
    featured: true
  },
  {
    id: 2,
    nombre: 'Proyecto de Grado',
    descripcion: 'Proyecto práctico que resuelve una problemática específica',
    icon: 'mdi-clipboard-text',
    color: 'green',
    duracion: 'Hasta 5 meses',
    enfoque: 'Aplicación práctica'
  },
  {
    id: 3,
    nombre: 'Trabajo Dirigido',
    descripcion: 'Actividad profesional supervisada en una institución',
    icon: 'mdi-account-tie',
    color: 'orange',
    duracion: 'Hasta 5 meses',
    enfoque: 'Experiencia laboral'
  },
  {
    id: 4,
    nombre: 'Pasantía',
    descripcion: 'Modalidad específica para Técnico Superior',
    icon: 'mdi-school',
    color: 'purple',
    duracion: 'Hasta 5 meses',
    enfoque: 'Técnico Superior'
  }
]);

const requisitos = ref([
  {
    nombre: 'Solicitud Escrita',
    descripcion: 'Dirigida al Vicerrector de la UAP',
    importante: true
  },
  {
    nombre: 'Certificado de Conclusión',
    descripcion: 'Documento que acredite la finalización de estudios',
    importante: false
  },
  {
    nombre: 'Certificados de Calificaciones',
    descripcion: 'Legalizados por la universidad de origen',
    importante: false
  },
  {
    nombre: 'Historial Académico',
    descripcion: 'Plan de estudios legalizado',
    importante: false
  },
  {
    nombre: 'Certificado de Solvencia',
    descripcion: 'Universitaria actualizada',
    importante: false
  },
  {
    nombre: 'Título de Bachiller',
    descripcion: 'Fotocopia legalizada',
    importante: false
  },
  {
    nombre: 'Certificado de Nacimiento',
    descripcion: 'Original actualizado',
    importante: false
  },
  {
    nombre: 'Documentos Personales',
    descripcion: 'Cédula de identidad y otros',
    importante: false
  }
]);

const beneficios = ref([
  {
    id: 1,
    titulo: 'Flexibilidad Temporal',
    descripcion: 'Ideal para quienes no pudieron titularse en su momento por diferentes circunstancias',
    icon: 'mdi-clock-outline',
    color: 'blue'
  },
  {
    id: 2,
    titulo: 'Acompañamiento Académico',
    descripcion: 'Tendrás un tutor especializado que te guiará durante todo el proceso',
    icon: 'mdi-account-supervisor',
    color: 'green'
  },
  {
    id: 3,
    titulo: 'Título Oficial',
    descripcion: 'Reconocimiento oficial con título en Provisión Nacional válido en todo el país',
    icon: 'mdi-certificate',
    color: 'red'
  },
  {
    id: 4,
    titulo: 'Modalidades Variadas',
    descripcion: 'Múltiples opciones para adaptarse a tu perfil y disponibilidad',
    icon: 'mdi-format-list-bulleted',
    color: 'purple'
  },
  {
    id: 5,
    titulo: 'Proceso Ágil',
    descripcion: 'Duración máxima de 5 meses desde la aprobación del perfil',
    icon: 'mdi-speedometer',
    color: 'orange'
  },
  {
    id: 6,
    titulo: 'Reconocimiento Profesional',
    descripcion: 'Obtén el reconocimiento que mereces por tu formación académica',
    icon: 'mdi-trophy',
    color: 'amber'
  }
]);

// Methods
const contactWhatsApp = (type: string, modalidad?: string) => {
  let message = '';
  let phone = '';

  if (type === 'main' || type === 'modalidad' || type === 'requisitos') {
    phone = '59171117639'; // Responsable PET
    if (type === 'modalidad' && modalidad) {
      message = `Hola, me interesa obtener información sobre la modalidad de ${modalidad} del Programa Especial de Titulación (PET).`;
    } else if (type === 'requisitos') {
      message = 'Hola, necesito asesoría personalizada sobre los requisitos para el Programa Especial de Titulación (PET).';
    } else {
      message = 'Hola, me interesa obtener información sobre el Programa Especial de Titulación (PET).';
    }
  } else if (type === 'jefe') {
    phone = '59174775853'; // Jefe de Unidad
    message = 'Hola, me interesa obtener información sobre el Programa Especial de Titulación (PET).';
  }

  const whatsappUrl = `https://wa.me/${phone}?text=${encodeURIComponent(message)}`;
  window.open(whatsappUrl, '_blank');
};

const scrollToSection = (sectionId: string) => {
  const element = document.getElementById(sectionId);
  if (element) {
    element.scrollIntoView({ behavior: 'smooth' });
  }
};
</script>

<style scoped lang="scss">
@import '@/assets/scss/variables';

:root {
  --pet-red: #bf0811;
  --pet-blue: #004694;
  --pet-white: #ffffff;
  --pet-green: #059669;
  --pet-gray-50: #f8fafc; // ✅ CORRECTO
  --pet-gray-100: #f1f5f9;
  --pet-gray-900: #0f172a;
}

// Header styles
.btn-header {
  transition: all 0.45s ease;
  text-transform: uppercase !important;
  font-weight: 600 !important;

  &:hover {
    background-color: $azul-cobalto;
    transform: translateY(-5px);
  }
}
.whatsapp-btn {
  background: linear-gradient(90deg, #25d366 0%, #128c7e 100%) !important;
  color: #fff !important;
  font-weight: bold;
  font-size: 1.15rem;
  letter-spacing: 1px;
  box-shadow: 0 4px 16px 0 rgba(18, 140, 126, 0.18);
  border-radius: 12px;
  transition:
    transform 0.15s,
    box-shadow 0.15s;
}

.whatsapp-btn:hover {
  transform: translateY(-2px) scale(1.03);
  box-shadow: 0 8px 24px 0 rgba(18, 140, 126, 0.28);
  background: linear-gradient(90deg, #128c7e 0%, #25d366 100%) !important;
}
.responsable-info {
  color: #1900a4 !important; /* O el color oscuro que prefieras */
  font-weight: 500;
  font-size: 1.1rem;
  letter-spacing: 0.5px;
}

// Main styles
.pet-page {
  min-height: 100vh;
}

// Hero Section
.hero-section {
  background: linear-gradient(135deg, var(--pet-red) 0%, var(--pet-blue) 100%);
  color: #004694;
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
    background: url("data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='hero-pattern' x='0' y='0' width='150' height='150' patternUnits='userSpaceOnUse'><circle cx='75' cy='75' r='2' fill='%23ffffff' opacity='0.1'/><circle cx='25' cy='25' r='1' fill='%23ffffff' opacity='0.05'/><circle cx='125' cy='125' r='1' fill='%23ffffff' opacity='0.05'/></pattern></defs><rect width='1000' height='1000' fill='url(%23hero-pattern)'/></svg>");
    opacity: 0.6;
  }
}

.hero-content {
  position: relative;
  z-index: 2;
}

.hero-badge {
  animation: slideInDown 1s ease forwards;
}

.hero-title {
  font-size: 4.5rem;
  font-weight: 900;
  margin-bottom: 1rem;
  line-height: 1.1;

  @media (max-width: 768px) {
    font-size: 2.8rem;
  }
}

.hero-subtitle-text {
  color: #bf0811;
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.3);
}

.char {
  display: inline-block;
  opacity: 0;
  transform: translateY(30px);
  animation: charSlideIn 0.8s ease forwards;
  animation-delay: calc(var(--i) * 0.08s);
}

.hero-subtitle {
  font-size: 1.6rem;
  font-weight: 600;
  margin-bottom: 1.5rem;
  opacity: 0.95;
}

.hero-description {
  font-size: 1.3rem;
  line-height: 1.7;
  opacity: 0.9;
  max-width: 600px;
}

.hero-actions {
  animation: slideInUp 1s ease forwards 0.8s;
  opacity: 0;
}

.white-border {
  border-color: white !important;
  color: white !important;
  background-color: #bf0811;
}

.stat-number {
  font-size: 2.8rem;
  font-weight: 700;
  color: #fbbf24;
  display: block;
}

.stat-label {
  font-size: 0.95rem;
  opacity: 0.85;
}

// Hero Visual
.hero-visual {
  position: relative;
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.floating-logo-container {
  position: relative;
  animation: float 6s ease-in-out infinite;
}

.logo-main-circle {
  width: 250px;
  height: 250px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  backdrop-filter: blur(20px);
  border: 3px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 25px 50px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.05);
    box-shadow: 0 30px 60px rgba(0, 0, 0, 0.3);
  }
}

.pet-logo-main {
  filter: brightness(1.2) contrast(1.1) drop-shadow(0 4px 12px rgba(0, 0, 0, 0.3));
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.1);
  }
}

.pet-logo-white {
  filter: brightness(1.3) drop-shadow(0 4px 8px rgba(0, 0, 0, 0.2));
}

.floating-elements {
  position: absolute;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

.floating-element {
  position: absolute;
  font-size: 2.5rem;
  animation: floatElement 8s ease-in-out infinite;
  opacity: 0.7;
}

.element-1 {
  top: 10%;
  left: 10%;
  animation-delay: 0s;
}

.element-2 {
  top: 20%;
  right: 15%;
  animation-delay: 2s;
}

.element-3 {
  bottom: 20%;
  left: 15%;
  animation-delay: 4s;
}

.element-4 {
  bottom: 10%;
  right: 10%;
  animation-delay: 6s;
}

// Section Headers
.section-header {
  text-align: center;
  margin-bottom: 4rem;
  color: rgb(255, 0, 0);

  h1 {
    font-size: 2.8rem;
    font-weight: 900;
    background: linear-gradient(90deg, #ff512f 0%, #dd2476 100%);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    text-shadow: 2px 2px 8px rgba(0, 0, 0, 0.15);
    margin-bottom: 1rem;
    letter-spacing: 2px;

    @media (max-width: 768px) {
      font-size: 2.5rem;
    }
  }

  p {
    font-size: 1.3rem;
    color: var(--pet-gray-900);
    max-width: 600px;
    margin: 0 auto;
    font-weight: 500;
  }
}

// ¿Qué es el PET? Section
.what-is-pet-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, var(--pet-gray-50) 50%, rgb(46, 4, 255) 100%);
  position: relative;
  overflow: hidden;
}

// Background Patterns con colores institucionales
.institutional-bg-pattern {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: radial-gradient(circle at 20% 20%, rgba(0, 2, 148, 0.758) 0%, transparent 50%),
    radial-gradient(circle at 80% 80%, rgba(227, 8, 19, 0.796) 0%, transparent 50%),
    linear-gradient(45deg, transparent 45%, rgba(223, 10, 10, 0.03) 50%, transparent 55%);
  opacity: 0.8;
}

.institutional-bg-pattern-2 {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: url("data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 200 200'><defs><pattern id='institutional-pattern' x='0' y='0' width='40' height='40' patternUnits='userSpaceOnUse'><circle cx='20' cy='20' r='2' fill='%23004694' opacity='0.1'/><rect x='18' y='18' width='4' height='4' fill='%23BF0811' opacity='0.05'/></pattern></defs><rect width='200' height='200' fill='url(%23institutional-pattern)'/></svg>"),
    linear-gradient(135deg, rgba(0, 2, 148, 0.758) 0%, rgba(227, 8, 19, 0.796) 100%);
  opacity: 0.7;
}

.institutional-bg-pattern-3 {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 120px; /* Altura fija para que solo aparezca en la parte superior */
  background-image: linear-gradient(60deg, rgba(0, 2, 148, 0.758) 25%, transparent 25%, transparent 75%, rgba(227, 8, 19, 0.796) 75%),
    linear-gradient(-60deg, rgba(191, 8, 17, 0.03) 25%, transparent 25%, transparent 75%, rgba(191, 8, 17, 0.03) 75%);
  background-size: 100% 120px; /* Ocupa todo el ancho pero altura fija */
  background-repeat: no-repeat; /* Sin repetición */
  opacity: 1;
}

.institutional-bg-pattern-4 {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: radial-gradient(circle at 25% 75%, rgba(0, 2, 148, 0.758) 0%, transparent 50%),
    radial-gradient(circle at 75% 25%, rgba(227, 8, 19, 0.796) 0%, transparent 50%),
    url("data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 100 100'><defs><pattern id='dots' x='0' y='0' width='20' height='20' patternUnits='userSpaceOnUse'><circle cx='10' cy='10' r='1.5' fill='%23004694' opacity='0.08'/></pattern></defs><rect width='100' height='100' fill='url(%23dots)'/></svg>");
  opacity: 0.9;
}

// Info Card 3D
.info-card-3d {
  --radius: 24px;
  position: relative;
  width: 100%;
  min-height: 500px;
  transform: rotate(-1deg) skewX(0.5deg);
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  cursor: pointer;
}

.info-card-bg::before {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: calc(var(--radius) * 1.1);
  background: var(--pet-blue);
  filter: blur(8px);
  box-shadow:
    -8px 8px 0 0 rgba(227, 8, 19, 0.796),
    -16px 16px 0 0 rgba(0, 2, 148, 0.758),
    -24px 24px 8px 0 rgba(0, 2, 148, 0.758);
}

.info-card-wrap {
  border-radius: var(--radius);
  overflow: hidden;
  height: 100%;
  transform: translate(8px, -8px);
  padding: 4px;
  background: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
  transition: all 0.4s ease;
}

.info-card-content {
  height: 100%;
  border-radius: calc(var(--radius) * 0.85);
  padding: 3rem;
  background: linear-gradient(135deg, var(--pet-white) 0%, var(--pet-gray-50) 100%);
  display: flex;
  flex-direction: column;
  box-shadow: inset 0 2px 10px rgba(0, 2, 148, 0.758);
  color: rgba(0, 2, 148, 0.758);
}

.info-card-3d:hover {
  transform: rotate(0deg) skewX(0deg) scale(1.02);

  .info-card-wrap {
    transform: translate(12px, -12px);
  }
}

.info-icon {
  display: flex;
  justify-content: center;
}

.info-title {
  font-size: 2rem;
  font-weight: 700;
  color: var(--pet-red);
}

.info-description {
  font-size: 1.1rem;
  line-height: 1.7;
  color: rgba(0, 2, 148, 0.758);
}

.info-highlights {
  margin-top: auto;
}

.highlight-item {
  display: flex;
  align-items: center;
  margin-bottom: 1rem;
  font-weight: 500;
  color: rgba(0, 2, 148, 0.758);
}

// Target Audience
.target-audience-card {
  padding: 2rem;
}

.text-blue {
  color: var(--pet-blue) !important;
}

.text-red {
  color: var(--pet-red) !important;
}

.audience-grid {
  display: grid;
  gap: 1.5rem;
  margin-bottom: 2rem;
}

.audience-item {
  border-top: 4px solid;
  border-radius: 16px !important;
  transition: all 0.3s ease;

  &:first-child {
    border-top-color: var(--pet-blue);
  }

  &:last-child {
    border-top-color: var(--pet-red);
  }

  &:hover {
    transform: translateY(-5px);
  }
}

.audience-icon {
  text-align: center;
}

// Modalidades Section
.modalidades-section {
  padding: 6rem 0;
  background: var(--pet-white);
  position: relative;
  overflow: hidden;

  .section-header {
    text-align: center;
    margin-bottom: 5rem;
    position: relative;
    z-index: 10;

    h2 {
      font-size: 4.5rem;
      font-weight: 900;
      margin-bottom: 2rem;
      line-height: 1.1;
      background: linear-gradient(135deg, rgb(0, 2, 148, 0.758) 0%, rgb(227, 8, 19, 0.796) 50%, rgb(0, 2, 148, 0.758) 100%);
      background-size: 200% 200%;
      -webkit-background-clip: text;
      -webkit-text-fill-color: transparent;
      background-clip: text;
      animation: gradientShift 4s ease-in-out infinite;
      text-shadow: 2px 2px 4px rgba(0, 2, 148, 0.758);
      letter-spacing: -2px;
      text-transform: uppercase;
      position: relative;

      @media (max-width: 768px) {
        font-size: 3rem;
        letter-spacing: -1px;
      }

      @media (max-width: 480px) {
        font-size: 2.5rem;
        letter-spacing: 0px;
      }

      &::before {
        content: '';
        position: absolute;
        top: -10px;
        left: -10px;
        right: -10px;
        bottom: -10px;
        background: linear-gradient(135deg, rgba(0, 2, 148, 0.758), var(--pet-red));
        border-radius: 20px;
        opacity: 0.1;
        z-index: -1;
        animation: pulse 3s ease-in-out infinite;
      }

      &::after {
        content: '📚';
        position: absolute;
        top: -20px;
        right: -40px;
        font-size: 2rem;
        animation: bounce 2s ease-in-out infinite;

        @media (max-width: 768px) {
          display: none;
        }
      }
    }

    p {
      font-size: 1.4rem;
      color: rgba(235, 225, 225, 0.796);
      max-width: 700px;
      margin: 0 auto;
      font-weight: 600;
      line-height: 1.6;
      position: relative;

      &::before {
        content: '✨';
        margin-right: 0.5rem;
      }

      &::after {
        content: '✨';
        margin-left: 0.5rem;
      }
    }
  }
}

// Animaciones para el título
@keyframes gradientShift {
  0%,
  100% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
}

@keyframes pulse {
  0%,
  100% {
    transform: scale(1);
    opacity: 0.1;
  }
  50% {
    transform: scale(1.05);
    opacity: 0.15;
  }
}

@keyframes bounce {
  0%,
  100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-10px);
  }
}
.titulo-llamativo {
  font-size: 2.5rem;
  font-weight: 900;
  background: linear-gradient(90deg, #c60404 30%, #0104a9 50%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  text-shadow: 2px 2px 8px rgba(0, 0, 0, 0.12);
  letter-spacing: 1.5px;
  text-align: center;
}

.parrafo-llamativo {
  font-size: 1.25rem;
  color: #333;
  text-align: center;
  opacity: 0.95;
  line-height: 1.6;
  max-width: 600px;
  margin: 0 auto;
  text-shadow: 1px 1px 6px rgba(255, 87, 34, 0.08);
}

.resalta {
  color: #17009c;
  font-weight: bold;
  background: #fffbe7;
  padding: 0 0.3em;
  border-radius: 6px;
}

.modalidad-card {
  border-radius: 20px !important;
  transition: all 0.3s ease;
  position: relative;
  overflow: visible;
  background: var(--pet-white);
  border: 2px solid rgba(0, 2, 148, 0.758);
  color: #e2e8f0;
  border: 2px solid rgba(0, 2, 148, 0.758);
  background: linear-gradient(100deg, rgba(0, 2, 148, 0.758) 10%, rgba(227, 8, 19, 0.796) 50%);
  color: #e2e8f0;

  &:hover {
    transform: translateY(-10px);
    border-color: rgba(252, 252, 252, 0.796);
    box-shadow: 0 15px 40px rgba(227, 8, 19, 0.796);
  }

  &.featured {
    border: 2px solid rgba(0, 2, 148, 0.758);
    background: linear-gradient(100deg, rgba(0, 2, 148, 0.758) 10%, rgba(227, 8, 19, 0.796) 50%);
    color: #e2e8f0;
  }
}

.featured-badge {
  position: absolute;
  top: -8px;
  right: 16px;
  z-index: 10;
}

.modalidad-icon {
  margin-bottom: 1rem;
}

.modalidad-details {
  text-align: left;
  color: #e2e8f0;
}

.detail-item {
  display: flex;
  align-items: center;
  color: #e2e8f0;
}

// Requisitos Section
.requisitos-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, var(--pet-gray-50) 0%, rgba(0, 70, 148, 0.05) 100%);
  position: relative;
  overflow: hidden;
}

.requisitos-grid {
  max-height: 600px;
  overflow-y: auto;
  padding-right: 1rem;
  color: #004694;

  /* Scrollbar styling */
  &::-webkit-scrollbar {
    width: 6px;
  }

  &::-webkit-scrollbar-track {
    background: #f1f1f1;
    border-radius: 10px;
  }

  &::-webkit-scrollbar-thumb {
    background: var(--pet-blue);
    border-radius: 10px;
  }
}

.requisito-card {
  border-left: 4px solid rgba(227, 8, 19, 0.796);
  border-radius: 12px !important;
  transition: all 0.3s ease;
  color: #004694;

  &:hover {
    transform: translateX(5px);
    border-left-color: var(--pet-red);
  }
}

.requisito-number {
  font-size: 1.5rem;
  font-weight: 700;
  color: var(--pet-blue);
  width: 40px;
  height: 40px;
  background: rgba(0, 70, 148, 0.1);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.requisitos-summary {
  background: #004694 !important;
  color: var(--pet-blue) !important;
  border: 2px solid var(--pet-blue);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1) !important;

  &::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: url("data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 100 100'><defs><pattern id='docs-pattern' x='0' y='0' width='20' height='20' patternUnits='userSpaceOnUse'><circle cx='10' cy='10' r='1' fill='%23ffffff' opacity='0.1'/><rect x='8' y='8' width='4' height='4' fill='%23ffffff' opacity='0.05'/></pattern></defs><rect width='100' height='100' fill='url(%23docs-pattern)'/></svg>");
    opacity: 0.3;
    pointer-events: none;
  }

  .v-card-text {
    position: relative;
    z-index: 2;
  }

  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 20px 45px rgba(0, 70, 148, 0.4) !important;
  }
}

// Evaluación Section
.evaluacion-section {
  padding: 6rem 0;
  background-color: var(--pet-gray-50);
  color: rgb(164, 107, 107);
}

.evaluacion-section h2 {
  font-size: 3rem;
  font-weight: 800;
  background: linear-gradient(90deg, var(--pet-red), var(--pet-blue));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  text-align: center;
}

.evaluacion-card {
  background-color: rgb(10, 1, 142);
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.05);
  padding: 2rem;
  color: rgb(255, 255, 255);
  border: 2px solid var(--pet-blue);
}

.evaluacion-breakdown {
  margin-bottom: 2rem;
}

.evaluation-item {
  display: flex;
  align-items: center;
  gap: 2rem;
  margin-bottom: 2rem;
}

.evaluation-bar {
  position: relative;
  width: 200px;
  height: 40px;
  background: var(--pet-gray-100);
  border-radius: 20px;
  overflow: hidden;
  border: 2px solid var(--pet-gray-100);
}

.bar-fill {
  height: 100%;
  background: var(--pet-blue);
  border-radius: 20px;
  transition: width 1s ease;

  &.red {
    background: var(--pet-red);
  }
}

.bar-label {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  font-weight: 700;
  color: rgb(254, 254, 254);
  font-size: 1.1rem;
}

.evaluation-info {
  flex: 1;
  color: rgb(255, 255, 255);
}

.nota-minima-card {
  text-align: center;
  padding: 2rem;
}

.nota-circle {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  background: linear-gradient(135deg, var(--pet-red), var(--pet-blue));
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin: 0 auto;
  color: rgb(11, 224, 239);
}

.nota-number {
  font-size: 2.5rem;
  font-weight: 700;
  line-height: 1;
}

.nota-label {
  font-size: 0.9rem;
  opacity: 0.9;
}

.grade-items {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

// Beneficios Section
.beneficios-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, var(--pet-gray-50) 0%, rgba(191, 8, 17, 0.05) 100%);
  position: relative;
  overflow: hidden;
}

.beneficio-card {
  text-align: center;
  padding: 2rem;
  border-radius: 20px;
  background: var(--pet-white);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  height: 100%;
  border: 2px solid var(--pet-gray-100);

  &:hover {
    transform: translateY(-10px);
    box-shadow: 0 15px 40px rgba(0, 0, 0, 0.12);
    border-color: var(--pet-blue);
  }
}

.beneficio-icon {
  margin-bottom: 1.5rem;
}

.beneficio-title {
  font-size: 1.3rem;
  font-weight: 700;
  color: var(--pet-blue);
  margin-bottom: 1rem;
}

.beneficio-description {
  color: var(--pet-gray-900);
  line-height: 1.6;
  font-weight: 500;
}

// Botones verdes personalizados
.green-button {
  background: #004694 !important;
  color: rgb(255, 255, 255) !important;
  font-weight: 700 !important;
  box-shadow: 0 4px 15px rgba(5, 150, 105, 0.3) !important;
  border: none;

  &:hover {
    background: #047857 !important;
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(5, 150, 105, 0.4) !important;
  }

  .v-icon {
    color: white !important;
  }
}

// Contact CTA Section
.contact-cta-section {
  padding: 6rem 0;
  background: linear-gradient(135deg, var(--pet-blue) 0%, var(--pet-red) 100%);
}

.contact-cta-card {
  border-radius: 24px !important;
  transform: translateY(-20px);
}

.contact-buttons {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  justify-content: center;
}

.contact-person {
  text-align: center;
  padding: 1rem;
}

// Animations
@keyframes charSlideIn {
  0% {
    opacity: 0;
    transform: translateY(30px) scale(0.8);
  }
  100% {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

@keyframes slideInDown {
  0% {
    opacity: 0;
    transform: translateY(-30px);
  }
  100% {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes slideInUp {
  0% {
    opacity: 0;
    transform: translateY(30px);
  }
  100% {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes float {
  0%,
  100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-15px);
  }
}

@keyframes floatElement {
  0%,
  100% {
    transform: translateY(0px) translateX(0px) rotate(0deg);
  }
  25% {
    transform: translateY(-10px) translateX(5px) rotate(5deg);
  }
  50% {
    transform: translateY(-20px) translateX(-3px) rotate(-3deg);
  }
  75% {
    transform: translateY(-5px) translateX(8px) rotate(2deg);
  }
}

// Responsive Design
@media (max-width: 768px) {
  .hero-section {
    padding: 100px 0 60px;
  }

  .hero-title {
    font-size: 2.8rem;
  }

  .section-header {
    margin-bottom: 2rem;

    h2 {
      font-size: 2.5rem;
    }
  }

  .info-card-content {
    padding: 2rem;
  }

  .evaluacion-card {
    padding: 2rem;
    color: blue;
    border: 2px solid rgb(0, 2, 148, 0.758);
    background-color: rgb(227, 8, 19, 0.796);
  }

  .evaluation-info h4 {
    color: var(--pet-blue) !important; // Aplica a textos secundarios también
  }

  .evaluation-item {
    flex-direction: column;
    text-align: center;
    gap: 1rem;
  }

  .contact-buttons {
    flex-direction: column;
    align-items: center;
  }

  .audience-grid {
    grid-template-columns: 1fr;
  }

  .requisitos-grid {
    max-height: none;
    overflow-y: visible;
  }
}

@media (max-width: 480px) {
  .hero-title {
    font-size: 2.2rem;
  }

  .section-header h2 {
    font-size: 2rem;
  }

  .logo-main-circle {
    width: 180px;
    height: 180px;
  }

  .floating-element {
    font-size: 2rem;
  }
}
</style>
