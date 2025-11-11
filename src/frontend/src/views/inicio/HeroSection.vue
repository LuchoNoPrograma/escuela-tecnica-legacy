<template>
  <section class="hero-section">
    <!-- Background + overlay -->
    <div class="hero-bg">
      <div class="hero-overlay"></div>
    </div>

    <!-- Contenido central -->
    <div class="hero-content">
      <!-- Badget -->
      <div class="hero-badge">
        <v-icon size="16">mdi-award</v-icon>
        Excelencia Académica Certificada
      </div>

      <!-- Título principal -->
      <h1 class="hero-title">
        CENTRO DE PROYECTOS
        <span class="highlight">ESPECIALES</span>
        <span class="subtitle">Y FORMACIÓN PERMANENTE</span>
      </h1>

      <!-- Subtítulo -->
      <p class="hero-subtitle">
        Innovación para el desarrollo continuo. Transformamos vidas a través de la educación de calidad y proyectos que impactan nuestra
        región.
      </p>

      <!-- Estadísticas -->
      <div class="hero-stats">
        <div class="hero-stat">
          <div class="value">500+</div>
          <div class="label">Estudiantes Graduados</div>
        </div>
        <div class="hero-stat">
          <div class="value">15+</div>
          <div class="label">Programas Especializados</div>
        </div>
        <div class="hero-stat">
          <div class="value">98%</div>
          <div class="label">Tasa de Empleabilidad</div>
        </div>
      </div>

      <!-- Botones CTA -->
      <div class="hero-cta">
        <v-btn class="btn-gradient" large to="/programas">
          Explorar Programas
          <v-icon right size="20">mdi-arrow-right</v-icon>
        </v-btn>
        <v-btn class="btn-outline" large to="/admision"> Proceso de Admisión </v-btn>
      </div>

      <!-- Indicador scroll -->
      <v-icon class="hero-scroll">mdi-chevron-down</v-icon>
    </div>

    <!-- Elementos flotantes -->
    <div class="hero-floating red"></div>
    <div class="hero-floating orange"></div>
  </section>
</template>

<script setup lang="ts">
import { onMounted } from 'vue';
import AOS from 'aos';
import 'aos/dist/aos.css';

// Inicializa AOS para animaciones on-scroll si lo necesitas
onMounted(() => {
  AOS.init();
});
</script>

<style scoped lang="scss">
.hero-section {
  position: relative;
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

/* Fondo */
.hero-bg {
  position: absolute;
  inset: 0;
  .hero-img {
    width: 100%;
    height: 100%;
  }
  .hero-overlay {
    position: absolute;
    inset: 0;
    background: linear-gradient(to right, rgba(0, 0, 0, 0.7), rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.3));
  }
}

/* Contenido */
.hero-content {
  position: relative;
  z-index: 10;
  text-align: center;
  padding: 0 1rem;
  max-width: 900px;
}

/* Badge */
.hero-badge {
  display: inline-flex;
  align-items: center;
  background: rgba(220, 38, 38, 0.9);
  color: white;
  padding: 0.5rem 1rem;
  border-radius: 9999px;
  font-size: 0.875rem;
  font-weight: 500;
  margin-bottom: 1.5rem;
  v-icon {
    margin-right: 0.5rem;
  }
}

/* Título */
.hero-title {
  color: white;
  font-size: 2.25rem; /* 4xl */
  font-weight: 700;
  line-height: 1.1;
  margin-bottom: 1rem;

  .highlight {
    display: block;
    background: linear-gradient(to right, #f87171, #fb923c);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
  }
  .subtitle {
    display: block;
    font-size: 1.5rem; /* 3xl */
    margin-top: 0.5rem;
  }
}

/* Subtítulo */
.hero-subtitle {
  color: #e5e7eb;
  font-size: 1.25rem;
  margin-bottom: 2rem;
  max-width: 600px;
  margin-left: auto;
  margin-right: auto;
  line-height: 1.5;
}

/* Estadísticas */
.hero-stats {
  display: grid;
  grid-template-columns: 1fr;
  gap: 1.5rem;
  margin-bottom: 2.5rem;

  @media (min-width: 768px) {
    grid-template-columns: repeat(3, 1fr);
  }

  .hero-stat {
    background: rgba(255, 255, 255, 0.1);
    backdrop-filter: blur(12px);
    border-radius: 0.5rem;
    padding: 1.5rem;
    border: 1px solid rgba(255, 255, 255, 0.2);
    text-align: center;

    .value {
      font-size: 1.875rem;
      font-weight: 700;
      color: #fff;
      margin-bottom: 0.5rem;
    }
    .label {
      color: #e5e7eb;
    }
  }
}

/* CTA */
.hero-cta {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  justify-content: center;
  align-items: center;
  margin-bottom: 3rem;

  @media (min-width: 640px) {
    flex-direction: row;
  }

  .btn-gradient {
    background: linear-gradient(to right, #dc2626, #b91c1c);
    color: white;
    font-weight: 600;
    text-transform: none;
  }
  .btn-outline {
    background: rgba(255, 255, 255, 0.1);
    backdrop-filter: blur(6px);
    color: white;
    border: 1px solid rgba(255, 255, 255, 0.3);
    text-transform: none;
  }
}

/* Scroll */
.hero-scroll {
  color: rgba(255, 255, 255, 0.7);
  font-size: 2rem;
  animation: bounce 2s infinite;
}

/* Flotantes */
.hero-floating {
  position: absolute;
  border-radius: 50%;
  filter: blur(2.5rem);
  animation: pulse 2s infinite;
}
.hero-floating.red {
  top: 5rem;
  left: 2.5rem;
  width: 4rem;
  height: 4rem;
  background: rgba(239, 68, 68, 0.2);
}
.hero-floating.orange {
  bottom: 5rem;
  right: 2.5rem;
  width: 6rem;
  height: 6rem;
  background: rgba(249, 115, 22, 0.2);
  animation-delay: 1s;
}

/* Animaciones */
@keyframes bounce {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-8px);
  }
}
@keyframes pulse {
  0%,
  100% {
    opacity: 0.4;
  }
  50% {
    opacity: 1;
  }
}
</style>
