<template>
  <!-- Sección hero con efecto parallax mejorado -->
  <div class="hero-section">
    <!-- Imagen de fondo con overlay mejorado -->
    <div class="hero-image"></div>

    <!-- Contenido principal -->
    <div class="hero-content">
      <!-- Título con animación y espacio corregido -->
      <h1 class="hero-title">
        <span class="title-part">¿Quiénes</span>
        <span class="highlight-word"> somos?</span>
      </h1>

      <!-- Subtítulo con efecto -->
      <p class="hero-subtitle">
        Centro de Proyectos Especiales y Formación Permanente<br />
        <span class="university-name">Universidad Amazónica de Pando</span>
      </p>

      <!-- Botón CTA con hover effect -->
    </div>
    <!-- Elemento decorativo ondulado -->
    <div class="wave-divider"></div>
  </div>
</template>

<script setup lang="ts">
// Importaciones de iconos si es necesario
</script>

<style scoped lang="scss">
.hero-section {
  position: relative;
  height: 600px;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
}

.hero-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-image: url('@/assets/images/baner1.jpg');
  background-size: cover;
  background-position: center;
  background-attachment: fixed;
  z-index: 0;
  transform: scale(1.05);
  transition: transform 8s ease-out;

  &::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: linear-gradient(135deg, rgba(218, 12, 8, 0.85) 0%, rgba(25, 118, 210, 0.85) 100%);
    z-index: 1;
  }

  &::after {
    content: '';
    position: absolute;
    bottom: 0;
    left: 0;
    width: 100%;
    height: 100px;
    background: linear-gradient(to top, rgba(255, 255, 255, 1) 0%, transparent 100%);
    z-index: 2;
  }
}

.hero-content {
  position: relative;
  z-index: 3;
  text-align: center;
  padding: 0 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.hero-title {
  font-size: 5rem;
  font-weight: 900;
  color: white;
  margin-bottom: 1.5rem;
  line-height: 1.1;
  text-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
  white-space: pre; /* Mantiene los espacios exactos */

  .title-part {
    display: inline-block;
    animation: fadeInUp 1s ease-out;
    margin-right: 0.5rem; /* Espacio adicional entre palabras */
  }

  .highlight-word {
    color: #ffd700;
    display: inline-block;
    position: relative;
    animation: pulse 2s infinite alternate;

    &::after {
      content: '';
      position: absolute;
      bottom: -5px;
      left: 0;
      width: 100%;
      height: 3px;
      background: white;
      transform: scaleX(0);
      transform-origin: right;
      transition: transform 0.5s ease;
    }

    &:hover::after {
      transform: scaleX(1);
      transform-origin: left;
    }
  }
}

.hero-subtitle {
  font-size: 1.5rem;
  color: white;
  margin-bottom: 2.5rem;
  text-shadow: 0 2px 5px rgba(0, 0, 0, 0.2);
  animation: fadeInUp 1s ease-out 0.3s forwards;
  opacity: 0;

  .university-name {
    font-weight: 700;
    color: #ffd700;
  }
}

.cta-button {
  animation: fadeInUp 1s ease-out 0.6s forwards;
  opacity: 0;
  font-weight: 700;
  letter-spacing: 1px;
  transition: all 0.3s ease;

  &:hover {
    transform: translateY(-3px);
    box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2) !important;
  }
}

.wave-divider {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 100px;
  background: url('data:image/svg+xml;utf8,<svg viewBox="0 0 1200 120" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none"><path d="M0,0V46.29c47.79,22.2,103.59,32.17,158,28,70.36-5.37,136.33-33.31,206.8-37.5C438.64,32.43,512.34,53.67,583,72.05c69.27,18,138.3,24.88,209.4,13.08,36.15-6,69.85-17.84,104.45-29.34C989.49,25,1113-14.29,1200,52.47V0Z" fill="%23ffffff" opacity=".25"/><path d="M0,0V15.81C13,36.92,27.64,56.86,47.69,72.05,99.41,111.27,165,111,224.58,91.58c31.15-10.15,60.09-26.07,89.67-39.8,40.92-19,84.73-46,130.83-49.67,36.26-2.85,70.9,9.42,98.6,31.56,31.77,25.39,62.32,62,103.63,73,40.44,10.79,81.35-6.69,119.13-24.28s75.16-39,116.92-43.05c59.73-5.85,113.28,22.88,168.9,38.84,30.2,8.66,59,6.17,87.09-7.5,22.43-10.89,48-26.93,60.65-49.24V0Z" fill="%23ffffff" opacity=".5"/><path d="M0,0V5.63C149.93,59,314.09,71.32,475.83,42.57c43-7.64,84.23-20.12,127.61-26.46,59-8.63,112.48,12.24,165.56,35.4C827.93,77.22,886,95.24,951.2,90c86.53-7,172.46-45.71,248.8-84.81V0Z" fill="%23ffffff"/></svg>');
  background-size: cover;
  z-index: 4;
}

/* Animaciones */
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes pulse {
  from {
    transform: scale(1);
    text-shadow: 0 0 0 rgba(255, 215, 0, 0.7);
  }
  to {
    transform: scale(1.05);
    text-shadow: 0 0 15px rgba(255, 215, 0, 0.9);
  }
}

/* Responsive */
@media (max-width: 960px) {
  .hero-title {
    font-size: 3.5rem;

    .title-part {
      margin-right: 0.4rem;
    }
  }

  .hero-subtitle {
    font-size: 1.2rem;
  }
}

@media (max-width: 600px) {
  .hero-section {
    height: 500px;
  }

  .hero-title {
    font-size: 2.5rem;

    .title-part {
      margin-right: 0.3rem;
    }
  }

  .hero-subtitle {
    font-size: 1rem;
  }

  .cta-button {
    font-size: 0.9rem;
    padding: 12px 24px;
  }
}
</style>
