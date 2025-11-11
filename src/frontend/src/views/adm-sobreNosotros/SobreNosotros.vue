<!-- src/views/adm-sobreNosotros/SobreNosotros.vue -->
<script setup lang="ts">
import InicioMenu from '@/views/inicio/InicioMenu.vue';
import ImprovedFooter from '@/views/inicio/ImproveFooter.vue';
import HeroBanner from '@/layouts/component/sobre-nosotros/HeroBanner.vue';
import AboutTimeline from '@/layouts/component/sobre-nosotros/AboutTimeline.vue';
import AntecedentesSection from '@/layouts/component/sobre-nosotros/AntecedentesSection.vue';
import OrganigramaSection from '@/layouts/component/sobre-nosotros/OrganigramaSection.vue';
import AboutUs from '@/layouts/component/sobre-nosotros/AboutUs.vue';
// import Cards3d from '@/layouts/component/sobre-nosotros/Cards3d.vue';

/* Ejemplo: si más adelante cargarás datos desde tu API
import { onMounted, ref } from 'vue'
import axiosService from '@/service/axiosService'

const texto = ref<string>('')

onMounted(async () => {
  const { data } = await axiosService.get('/sobre-nosotros')
  texto.value = data.descripcion
})
*/
const features = [
  {
    step: 'Step 1',
    title: 'Learn the Basics',
    content: 'Start your Web3 journey by learning the basics of blockchain.',
    image: 'https://images.unsplash.com/photo-1723958929247-ef054b525153?q=80&w=2070&auto=format&fit=crop'
  },
  {
    step: 'Step 2',
    title: 'Deep Dive',
    content: 'Dive deep into blockchain fundamentals and smart contract development.',
    image: 'https://images.unsplash.com/photo-1723931464622-b7df7c71e380?q=80&w=2070&auto=format&fit=crop'
  },
  {
    step: 'Step 3',
    title: 'Build Projects',
    content: 'Graduate with hands-on Web3 experience through building decentralized applications.',
    image: 'https://images.unsplash.com/photo-1725961476494-efa87ae3106a?q=80&w=2070&auto=format&fit=crop'
  }
];
</script>

<template>
  <v-layout>
    <!-- Barra superior -->
    <InicioMenu />

    <v-main class="pt-12">
      <!-- Banner héroe “Quiénes somos” -->
      <HeroBanner class="mb-12" />
      <FeatureSteps
        :features="features"
        title="Your Journey Starts Here"
        :autoPlayInterval="4000"
        imageHeight="h-[500px]"
        className="mb-16"
      />

      <!-- Tarjetas: Descripción · Misión · Visión -->
      <v-container class="py-12">
        <v-row justify="center" align="stretch" dense>
          <v-col cols="12" sm="6" md="4" class="d-flex justify-center mb-10">
            <div class="info-card">
              <div class="blob"></div>
              <div class="bg pa-7 d-flex flex-column align-center">
                <v-icon size="40" color="red-darken-2" class="mb-3">mdi-domain</v-icon>
                <h3 class="card-title mb-2">¿Quiénes somos?</h3>
                <div class="card-divider mb-4"></div>
                <p class="card-text">
                  Somos el Centro de Proyectos Especiales y Formación Permanente (CPEyFP) de la Universidad Amazónica de Pando, dedicado a
                  la innovación, la investigación aplicada y la capacitación continua para el desarrollo amazónico.
                </p>
              </div>
            </div>
          </v-col>

          <v-col cols="12" sm="6" md="4" class="d-flex justify-center mb-10">
            <div class="info-card">
              <div class="blob"></div>
              <div class="bg pa-7 d-flex flex-column align-center">
                <v-icon size="40" color="red-darken-2" class="mb-3">mdi-flag</v-icon>
                <h3 class="card-title mb-2">Misión</h3>
                <div class="card-divider mb-4"></div>
                <p class="card-text">
                  Desarrollar proyectos innovadores y programas de formación permanente que contribuyan al progreso social, cultural y
                  económico de la Amazonía boliviana.
                </p>
              </div>
            </div>
          </v-col>

          <v-col cols="12" sm="6" md="4" class="d-flex justify-center mb-10">
            <div class="info-card">
              <div class="blob"></div>
              <div class="bg pa-7 d-flex flex-column align-center">
                <v-icon size="40" color="red-darken-2" class="mb-3">mdi-eye</v-icon>
                <h3 class="card-title mb-2">Visión</h3>
                <div class="card-divider mb-4"></div>
                <p class="card-text">
                  Ser referentes nacionales en capacitación continua y ejecución de proyectos de alto impacto, promoviendo la sostenibilidad
                  emprendimiento regional.
                </p>
              </div>
            </div>
          </v-col>
        </v-row>
      </v-container>
      <AboutUs />
      <AntecedentesSection />

      <OrganigramaSection />
      <!-- Línea de tiempo de hitos -->
      <AboutTimeline />
      <!-- Footer reutilizado -->
      <ImprovedFooter />
    </v-main>
  </v-layout>
</template>

<style scoped lang="scss">
/* ---------- Tarjeta glassmorphism con blob animado ---------- */
.info-card {
  position: relative;
  width: 320px;
  min-height: 360px;
  border-radius: 14px;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow:
    20px 20px 60px #bebebe,
    -20px -20px 60px #ffffff;
}

/* panel interior */
.bg {
  position: absolute;
  top: 5px;
  left: 5px;
  width: calc(100% - 10px);
  height: calc(100% - 10px);
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(24px);
  border-radius: 10px;
  outline: 2px solid white;
  z-index: 2;
}

.blob {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 180px;
  height: 180px;
  border-radius: 50%;
  background-color: #e53935;
  filter: blur(14px);
  opacity: 0.9;
  z-index: 1;
  animation: blob-bounce 5s infinite ease;
}

@keyframes blob-bounce {
  0% {
    transform: translate(-100%, -100%);
  }
  25% {
    transform: translate(0%, -100%);
  }
  50% {
    transform: translate(0%, 0%);
  }
  75% {
    transform: translate(-100%, 0%);
  }
  100% {
    transform: translate(-100%, -100%);
  }
}

/* ---------- Texto tarjeta -------------------------------- */
.card-title {
  font-size: 22px;
  font-weight: 700;
  color: #1976d2;
  text-align: center;
}
.card-divider {
  width: 34px;
  height: 3px;
  background: #e53935;
  border-radius: 4px;
  margin-inline: auto;
}
.card-text {
  font-size: 16px;
  line-height: 1.6;
  text-align: justify;
  color: #444;
}

/* Responsive */
@media (max-width: 599px) {
  .info-card {
    width: 100%;
    max-width: 330px;
    min-height: 380px;
  }
}
</style>
