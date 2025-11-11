<template>
  <div class="cards-container">
    <!-- Card de Misión -->
    <div class="card-3d mission-card">
      <div class="card-bg"></div>
      <div class="card-wrap">
        <div class="card-outline"></div>
        <div class="card-content">
          <div class="card-icon">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M12 2L2 7L12 12L22 7L12 2Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round" />
              <path d="M2 17L12 22L22 17" stroke="currentColor" stroke-width="2" stroke-linejoin="round" />
              <path d="M2 12L12 17L22 12" stroke="currentColor" stroke-width="2" stroke-linejoin="round" />
            </svg>
          </div>
          <h3 class="card-title">
            <span class="char" v-for="(char, index) in 'Nuestra Misión'.split('')" :key="index" :style="{ '--i': index + 1 }">
              {{ char === ' ' ? '\u00A0' : char }}
            </span>
          </h3>
          <p class="card-description">
            Revolucionar la industria tecnológica mediante soluciones innovadoras que generen impacto real en la vida de las personas y las
            empresas.
          </p>
          <div class="card-features">
            <div class="feature-item">
              <span class="feature-icon">🚀</span>
              <span>Innovación</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">💡</span>
              <span>Creatividad</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">🎯</span>
              <span>Impacto</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Card de Visión -->
    <div class="card-3d vision-card">
      <div class="card-bg"></div>
      <div class="card-wrap">
        <div class="card-outline"></div>
        <div class="card-content">
          <div class="card-icon">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M1 12S5 4 12 4S23 12 23 12S19 20 12 20S1 12 1 12Z" stroke="currentColor" stroke-width="2" />
              <circle cx="12" cy="12" r="3" stroke="currentColor" stroke-width="2" />
            </svg>
          </div>
          <h3 class="card-title">
            <span class="char" v-for="(char, index) in 'Nuestra Visión'.split('')" :key="index" :style="{ '--i': index + 1 }">
              {{ char === ' ' ? '\u00A0' : char }}
            </span>
          </h3>
          <p class="card-description">
            Ser la empresa líder reconocida globalmente por transformar ideas audaces en realidades tecnológicas que mejoren el mundo.
          </p>
          <div class="card-features">
            <div class="feature-item">
              <span class="feature-icon">🌍</span>
              <span>Global</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">⭐</span>
              <span>Liderazgo</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">🔮</span>
              <span>Futuro</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Card de Valores -->
    <div class="card-3d values-card">
      <div class="card-bg"></div>
      <div class="card-wrap">
        <div class="card-outline"></div>
        <div class="card-content">
          <div class="card-icon">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M20 6L9 17L4 12" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" />
            </svg>
          </div>
          <h3 class="card-title">
            <span class="char" v-for="(char, index) in 'Nuestros Valores'.split('')" :key="index" :style="{ '--i': index + 1 }">
              {{ char === ' ' ? '\u00A0' : char }}
            </span>
          </h3>
          <p class="card-description">
            Integridad, excelencia, colaboración e innovación son los pilares que guían cada decisión y proyecto que emprendemos.
          </p>
          <div class="card-features">
            <div class="feature-item">
              <span class="feature-icon">🤝</span>
              <span>Integridad</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">👥</span>
              <span>Colaboración</span>
            </div>
            <div class="feature-item">
              <span class="feature-icon">💎</span>
              <span>Excelencia</span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Card Personalizable -->
    <div class="card-3d custom-card">
      <div class="card-bg"></div>
      <div class="card-wrap">
        <div class="card-outline"></div>
        <div class="card-content">
          <div class="card-icon">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <polygon points="12,2 22,8.5 22,15.5 12,22 2,15.5 2,8.5" stroke="currentColor" stroke-width="2" fill="none" />
              <line x1="12" y1="22" x2="12" y2="15.5" stroke="currentColor" stroke-width="2" />
              <polyline points="2,8.5 12,15.5 22,8.5" stroke="currentColor" stroke-width="2" fill="none" />
            </svg>
          </div>
          <h3 class="card-title">
            <span class="char" v-for="(char, index) in customTitle.split('')" :key="index" :style="{ '--i': index + 1 }">
              {{ char === ' ' ? '\u00A0' : char }}
            </span>
          </h3>
          <p class="card-description">{{ customDescription }}</p>
          <div class="card-features">
            <div class="feature-item" v-for="feature in customFeatures" :key="feature.icon">
              <span class="feature-icon">{{ feature.icon }}</span>
              <span>{{ feature.text }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Cards3D',
  props: {
    customTitle: {
      type: String,
      default: 'Tu Contenido'
    },
    customDescription: {
      type: String,
      default:
        'Personaliza este card con tu propio contenido. Puedes cambiar el título, descripción y características según tus necesidades.'
    },
    customFeatures: {
      type: Array,
      default: () => [
        { icon: '⚡', text: 'Rápido' },
        { icon: '🔒', text: 'Seguro' },
        { icon: '📱', text: 'Responsive' }
      ]
    }
  }
};
</script>

<style scoped>
.cards-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 3rem;
  padding: 2rem;
  max-width: 1400px;
  margin: 0 auto;
}

.card-3d {
  --white: #ffe7ff;
  --purple-100: #f4b1fd;
  --purple-200: #d190ff;
  --purple-300: #c389f2;
  --purple-400: #8e26e2;
  --purple-500: #5e2b83;
  --radius: 24px;

  position: relative;
  width: 100%;
  min-height: 420px;
  transform: rotate(-1deg) skewX(1deg);
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
  cursor: pointer;
}

.mission-card {
  --primary: var(--purple-400);
  --secondary: var(--purple-300);
}

.vision-card {
  --primary: #2563eb;
  --secondary: #60a5fa;
  transform: rotate(1deg) skewX(-1deg);
}

.values-card {
  --primary: #059669;
  --secondary: #34d399;
  transform: rotate(-0.5deg) skewX(0.5deg);
}

.custom-card {
  --primary: #dc2626;
  --secondary: #f87171;
  transform: rotate(0.8deg) skewX(-0.8deg);
}

.card-bg {
  position: absolute;
  inset: 0;
  border-radius: var(--radius);
  filter: blur(1px);
}

.card-bg::before,
.card-bg::after {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: calc(var(--radius) * 1.1);
  background: var(--primary, var(--purple-500));
}

.card-bg::before {
  filter: blur(8px);
  transition: all 0.4s ease;
  box-shadow:
    -8px 8px 0 0 rgba(94, 43, 131, 0.4),
    -16px 16px 0 0 rgba(94, 43, 131, 0.3),
    -24px 24px 8px 0 rgba(94, 43, 131, 0.25),
    -32px 32px 12px 0 rgba(94, 43, 131, 0.15),
    -40px 40px 16px 0 rgba(94, 43, 131, 0.12),
    -48px 48px 20px 0 rgba(94, 43, 131, 0.8);
}

.card-wrap {
  border-radius: inherit;
  overflow: hidden;
  height: 100%;
  transform: translate(8px, -8px);
  padding: 4px;
  background: linear-gradient(135deg, var(--purple-100) 0%, var(--secondary, var(--purple-400)) 100%);
  position: relative;
  transition: all 0.4s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

.card-outline {
  position: absolute;
  overflow: hidden;
  inset: 0;
  opacity: 0;
  border-radius: inherit;
  transition: all 0.6s ease;
}

.card-outline::before {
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

.card-content {
  height: 100%;
  border-radius: calc(var(--radius) * 0.85);
  padding: 2.5rem;
  background: linear-gradient(135deg, var(--secondary, var(--purple-300)) 0%, var(--primary, var(--purple-400)) 100%);
  box-shadow:
    inset -3px 15px 15px -8px var(--purple-200),
    inset 2px -4px 15px 0px rgba(0, 0, 0, 0.35);
  position: relative;
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  transition: all 0.4s ease;
}

.card-content::before {
  content: '';
  position: absolute;
  inset: 0;
  border-radius: inherit;
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.1) 0%, transparent 50%, rgba(0, 0, 0, 0.1) 100%);
  pointer-events: none;
}

.card-icon {
  width: 60px;
  height: 60px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--white);
  backdrop-filter: blur(10px);
  border: 2px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
  transition: all 0.4s ease;
}

.card-icon svg {
  width: 32px;
  height: 32px;
  stroke-width: 2.5;
}

.card-title {
  font-size: 1.8rem;
  font-weight: 700;
  color: var(--white);
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.3);
  margin: 0;
  line-height: 1.2;
}

.char {
  display: inline-block;
  opacity: 0;
  transform: translateY(20px);
  animation: charSlideIn 0.8s ease forwards;
  animation-delay: calc(var(--i) * 0.05s);
}

.card-description {
  font-size: 1rem;
  line-height: 1.7;
  color: rgba(255, 255, 255, 0.95);
  text-shadow: 0 1px 3px rgba(0, 0, 0, 0.2);
  margin: 0;
  flex-grow: 1;
}

.card-features {
  display: flex;
  gap: 1rem;
  flex-wrap: wrap;
  margin-top: auto;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  background: rgba(255, 255, 255, 0.15);
  padding: 0.5rem 1rem;
  border-radius: 12px;
  font-size: 0.9rem;
  font-weight: 600;
  color: var(--white);
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  transition: all 0.3s ease;
}

.feature-icon {
  font-size: 1.1rem;
}

/* Estados de hover */
.card-3d:hover {
  transform: rotate(0deg) skewX(0deg) scale(1.02);
}

.card-3d:hover .card-wrap {
  transform: translate(12px, -12px);
}

.card-3d:hover .card-outline {
  opacity: 1;
}

.card-3d:hover .card-outline::before {
  animation-play-state: running;
}

.card-3d:hover .card-icon {
  transform: scale(1.1) rotate(5deg);
  box-shadow: 0 12px 30px rgba(0, 0, 0, 0.3);
}

.card-3d:hover .feature-item {
  background: rgba(255, 255, 255, 0.25);
  transform: translateY(-2px);
}

.card-3d:hover .char {
  animation: charBounce 0.6s ease;
  animation-delay: calc(var(--i) * 0.03s);
}

/* Estado activo */
.card-3d:active {
  transform: rotate(0deg) skewX(0deg) scale(0.98);
}

.card-3d:active .card-wrap {
  transform: translate(4px, -4px);
}

.card-3d:active .card-content {
  box-shadow:
    inset -2px 12px 12px -6px rgba(71, 0, 137, 0.6),
    inset 1px -3px 12px 0px var(--purple-200);
}

/* Animaciones */
@keyframes spin {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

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

@keyframes charBounce {
  0%,
  100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-5px);
  }
}

/* Responsive */
@media (max-width: 768px) {
  .cards-container {
    grid-template-columns: 1fr;
    gap: 2rem;
    padding: 1rem;
  }

  .card-3d {
    min-height: 380px;
    transform: rotate(0deg) skewX(0deg);
  }

  .card-content {
    padding: 2rem;
  }

  .card-title {
    font-size: 1.5rem;
  }

  .card-description {
    font-size: 0.95rem;
  }

  .feature-item {
    font-size: 0.85rem;
    padding: 0.4rem 0.8rem;
  }
}

/* Soporte para prefers-reduced-motion */
@media (prefers-reduced-motion: reduce) {
  .card-3d,
  .card-wrap,
  .card-outline,
  .card-icon,
  .feature-item {
    transition: none;
  }

  .char {
    animation: none;
    opacity: 1;
    transform: none;
  }

  .card-outline::before {
    animation: none;
  }
}

/* Variaciones de color para diferentes cards */
.vision-card .card-bg::before {
  box-shadow:
    -8px 8px 0 0 rgba(37, 99, 235, 0.4),
    -16px 16px 0 0 rgba(37, 99, 235, 0.3),
    -24px 24px 8px 0 rgba(37, 99, 235, 0.25),
    -32px 32px 12px 0 rgba(37, 99, 235, 0.15),
    -40px 40px 16px 0 rgba(37, 99, 235, 0.12),
    -48px 48px 20px 0 rgba(37, 99, 235, 0.8);
}

.values-card .card-bg::before {
  box-shadow:
    -8px 8px 0 0 rgba(5, 150, 105, 0.4),
    -16px 16px 0 0 rgba(5, 150, 105, 0.3),
    -24px 24px 8px 0 rgba(5, 150, 105, 0.25),
    -32px 32px 12px 0 rgba(5, 150, 105, 0.15),
    -40px 40px 16px 0 rgba(5, 150, 105, 0.12),
    -48px 48px 20px 0 rgba(5, 150, 105, 0.8);
}

.custom-card .card-bg::before {
  box-shadow:
    -8px 8px 0 0 rgba(220, 38, 38, 0.4),
    -16px 16px 0 0 rgba(220, 38, 38, 0.3),
    -24px 24px 8px 0 rgba(220, 38, 38, 0.25),
    -32px 32px 12px 0 rgba(220, 38, 38, 0.15),
    -40px 40px 16px 0 rgba(220, 38, 38, 0.12),
    -48px 48px 20px 0 rgba(220, 38, 38, 0.8);
}
</style>
