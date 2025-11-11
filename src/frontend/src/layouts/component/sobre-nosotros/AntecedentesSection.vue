<template>
  <section class="antecedentes-section">
    <div class="antecedentes-container">
      <div class="antecedentes-card" @mousemove="handleAntecedentesMouseMove" @mouseleave="handleAntecedentesMouseLeave">
        <div class="card-content">
          <h2 class="antecedentes-title">Nuestros Orígenes</h2>
          <p class="antecedentes-description">
            El Centro de Proyectos Especiales y Formación Permanente (CPEyFP), inicia sus actividades académicas en la gestión 2016, dando
            cumplimiento al modelo académico vigente de la Universidad Amazónica de Pando (UAP), además en reemplazo de la Unidad de
            Programas Especiales, con un principal objetivo de: Establecer cursos de formación técnica además de capacitación permanente
            dentro de la superior casa de estudios, dirigidos a la comunidad universitaria, así también, a la población en general, además
            de buscar convenios y alianzas estratégicas con instituciones públicas y privadas en cooperación específica al centro.
          </p>
          <p class="antecedentes-cta">Descubre nuestra trayectoria completa a continuación...</p>
        </div>
        <div class="card-shine"></div>
        <div class="card-glow" style="--glow-color: #f6d365"></div>
      </div>
    </div>
  </section>
</template>

<script setup lang="ts">
import { ref } from 'vue';

// --- MANEJADORES DE EVENTOS PARA LA TARJETA DE ANTECEDENTES ---
const handleAntecedentesMouseMove = (e: MouseEvent) => {
  const card = e.currentTarget as HTMLElement;
  const { width, height, left, top } = card.getBoundingClientRect();
  const x = e.clientX - left;
  const y = e.clientY - top;

  const rotateX = (y / height - 0.5) * -10;
  const rotateY = (x / width - 0.5) * 10;

  card.style.transform = `perspective(1000px) rotateX(${rotateX}deg) rotateY(${rotateY}deg) scale(1.02)`;

  const cardGlow = card.querySelector('.card-glow') as HTMLElement;
  const cardShine = card.querySelector('.card-shine') as HTMLElement;
  if (cardGlow) {
    cardGlow.style.setProperty('--mouse-x', `${x}px`);
    cardGlow.style.setProperty('--mouse-y', `${y}px`);
    cardGlow.style.opacity = '0.7';
  }
  if (cardShine) {
    cardShine.style.setProperty('--mouse-x', `${x}px`);
    cardShine.style.setProperty('--mouse-y', `${y}px`);
    cardShine.style.opacity = '1';
  }
};

const handleAntecedentesMouseLeave = (e: MouseEvent) => {
  const card = e.currentTarget as HTMLElement;
  card.style.transform = 'perspective(1000px) rotateX(0) rotateY(0) scale(1)';

  const cardGlow = card.querySelector('.card-glow') as HTMLElement;
  const cardShine = card.querySelector('.card-shine') as HTMLElement;
  if (cardGlow) {
    cardGlow.style.opacity = '0';
  }
  if (cardShine) {
    cardShine.style.opacity = '0';
  }
};
</script>

<style scoped>
/* --- ESTILOS DE LA SECCIÓN DE ANTECEDENTES --- */
.antecedentes-section {
  padding: 150px 20px;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 80vh;
  position: relative;
  z-index: 1; /* Asegura que esté por encima de las capas aurora */
}

.antecedentes-container {
  max-width: 900px;
  width: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: center;
}

.antecedentes-card {
  position: relative;
  width: 100%;
  background: rgba(184, 11, 11, 0.75);
  backdrop-filter: blur(15px);
  border: 1px solid rgba(255, 255, 255, 0.15);
  border-radius: 20px;
  padding: 3.5rem;
  transition:
    transform 0.3s ease-out,
    box-shadow 0.3s ease;
  transform-style: preserve-3d;
  box-shadow:
    0 15px 40px rgba(0, 0, 0, 0.4),
    0 0 0 0 transparent;
  overflow: hidden;
  text-align: center;
}

/* Reutilizamos los estilos de card-shine y card-glow, pero específicos para este componente */
.card-shine {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  border-radius: 16px; /* Asegura que coincida con el border-radius de la card */
  background: radial-gradient(circle at var(--mouse-x, 50%) var(--mouse-y, 50%), rgba(255, 255, 255, 0.2) 0%, rgba(255, 255, 255, 0) 70%);
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
  z-index: 1; /* Asegura que esté por encima del contenido y debajo del texto */
}
.antecedentes-card:hover .card-shine {
  opacity: 1;
}

.card-glow {
  position: absolute;
  inset: -2px;
  border-radius: 20px; /* Asegura que coincida con el border-radius de la card */
  background: radial-gradient(circle at var(--mouse-x, 50%) var(--mouse-y, 50%), var(--glow-color, #1308ad) 0%, transparent 40%);
  opacity: 0;
  transition: opacity 0.3s ease;
  z-index: -1; /* Va por debajo del contenido */
  filter: blur(20px);
  pointer-events: none;
}
.antecedentes-card:hover .card-glow {
  opacity: 0.8;
}

.card-content {
  position: relative; /* Asegura que el contenido esté por encima de los brillos */
  z-index: 2; /* Mayor z-index que card-shine */
}

.antecedentes-title {
  font-size: clamp(2rem, 4vw, 3.5rem);
  font-weight: 800;
  color: #f7f7f7;
  margin-bottom: 1.5rem;
  letter-spacing: -0.5px;
  text-shadow: 0 0 15px rgba(14, 12, 182, 0.938);
}

.antecedentes-description {
  font-size: clamp(1rem, 1.5vw, 1.15rem);
  color: #ffffff;
  line-height: 1.8;
  max-width: 700px;
  margin: 0 auto 2.5rem auto;
}

.antecedentes-cta {
  font-size: 1rem;
  font-weight: 600;
  color: #2115d4;
  margin-top: 2rem;
  opacity: 0.9;
  animation: pulse-text 2s infinite ease-in-out;
}

@keyframes pulse-text {
  0%,
  100% {
    opacity: 0.9;
  }
  50% {
    opacity: 0.6;
  }
}

/* Media Queries para responsividad */
@media (max-width: 768px) {
  .antecedentes-section {
    padding: 80px 15px;
    min-height: auto;
  }
  .antecedentes-card {
    padding: 2rem;
    border-radius: 15px;
  }
  .antecedentes-title {
    font-size: clamp(1.8rem, 5vw, 2.5rem);
  }
  .antecedentes-description {
    font-size: clamp(0.95rem, 2.5vw, 1.1rem);
    margin-bottom: 1.5rem;
  }
}
</style>
