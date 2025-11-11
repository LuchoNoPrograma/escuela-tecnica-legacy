<template>
  <div class="parallax-wrapper">
    <!-- Barra de progreso -->
    <div class="progress-bar" :style="{ width: scrollProgress + '%' }"></div>

    <!-- Container principal -->
    <div class="parallax-container" ref="container" @scroll="handleScroll">
      <!-- Sección por cada capítulo -->
      <section v-for="(chapter, index) in chapters" :key="chapter.id" class="parallax-section" :data-chapter="chapter.id" ref="sections">
        <!-- Background layer -->
        <div
          class="bg-layer"
          :style="{
            backgroundImage: `url('${chapter.backgroundPattern}')`,
            opacity: visibleSections.includes(chapter.id) ? 0.2 : 0.1
          }"
        ></div>

        <!-- Content wrapper -->
        <div class="content-wrapper" :class="{ visible: visibleSections.includes(chapter.id) }">
          <!-- Contenido de texto (izquierda en capítulos impares, derecha en pares) -->
          <div class="text-content" :class="{ 'order-2': index % 2 === 1 }">
            <div class="timeline-dot"></div>
            <div class="chapter-number">{{ chapter.chapterLabel }}</div>
            <h2 class="chapter-title">{{ chapter.title }}</h2>
            <p class="chapter-description">{{ chapter.description }}</p>

            <!-- Grid de estadísticas -->
            <div class="stats-grid" v-if="chapter.stats">
              <div v-for="stat in chapter.stats" :key="stat.label" class="stat-item">
                <span class="stat-number">{{ stat.number }}</span>
                <span class="stat-label">{{ stat.label }}</span>
              </div>
            </div>
          </div>

          <!-- Contenido visual -->
          <div class="visual-content" :class="{ 'order-1': index % 2 === 1 }">
            <!-- Elementos flotantes de fondo -->
            <div class="floating-elements">
              <div
                v-for="(icon, iconIndex) in chapter.floatingIcons"
                :key="iconIndex"
                class="floating-icon"
                :style="icon.style"
                :ref="`floatingIcon-${chapter.id}-${iconIndex}`"
              >
                {{ icon.emoji }}
              </div>
            </div>

            <!-- Cards flotantes -->
            <div
              v-for="(card, cardIndex) in chapter.floatingCards"
              :key="cardIndex"
              class="floating-card"
              :class="`card-${cardIndex + 1}`"
              :style="{
                opacity: visibleSections.includes(chapter.id) ? 1 : 0,
                transitionDelay: `${cardIndex * 200}ms`
              }"
            >
              <h4>{{ card.title }}</h4>
              <p>{{ card.description }}</p>
            </div>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ParallaxHistory',
  props: {
    // Permite personalizar los capítulos desde el componente padre
    customChapters: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      scrollProgress: 0,
      visibleSections: [],
      observer: null,
      // Datos por defecto de los capítulos
      defaultChapters: [
        {
          id: 1,
          chapterLabel: 'Capítulo 01',
          title: 'Los Inicios',
          description:
            'Todo comenzó en 2020 con una idea revolucionaria y dos emprendedores visionarios. Desde un pequeño garaje, nació la chispa que cambiaría la industria para siempre.',
          stats: [
            { number: '2', label: 'Fundadores' },
            { number: '1', label: 'Oficina Garaje' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p1' x='0' y='0' width='100' height='100' patternUnits='userSpaceOnUse'><circle cx='50' cy='50' r='2' fill='%23667eea' opacity='0.3'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p1)'/></svg>",
          floatingIcons: [
            { emoji: '💡', style: { top: '10%', left: '20%' } },
            { emoji: '🚀', style: { top: '60%', right: '25%' } },
            { emoji: '⭐', style: { bottom: '30%', left: '40%' } }
          ],
          floatingCards: [
            { title: 'Primera Idea', description: 'La chispa inicial que lo cambió todo' },
            { title: 'Equipo Inicial', description: 'Dos mentes brillantes, un sueño' }
          ]
        },
        {
          id: 2,
          chapterLabel: 'Capítulo 02',
          title: 'El Crecimiento',
          description:
            'En 2021 dimos el gran salto. Nuestra primera oficina real, nuestro primer cliente importante y un equipo que comenzaba a crecer con mentes brillantes.',
          stats: [
            { number: '12', label: 'Empleados' },
            { number: '5', label: 'Clientes' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p2' x='0' y='0' width='80' height='80' patternUnits='userSpaceOnUse'><polygon points='40,10 50,30 70,30 55,45 60,65 40,50 20,65 25,45 10,30 30,30' fill='%23764ba2' opacity='0.2'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p2)'/></svg>",
          floatingIcons: [
            { emoji: '📈', style: { top: '15%', right: '20%' } },
            { emoji: '🏢', style: { top: '50%', left: '15%' } },
            { emoji: '👥', style: { bottom: '20%', right: '30%' } }
          ],
          floatingCards: [
            { title: 'Primera Oficina', description: 'Del garaje al mundo profesional' },
            { title: 'Primer Cliente', description: 'La validación que necesitábamos' },
            { title: 'Equipo Crece', description: 'Nuevos talentos se unen' }
          ]
        },
        {
          id: 3,
          chapterLabel: 'Capítulo 03',
          title: 'La Expansión',
          description:
            '2022-2023 marcaron nuestra expansión internacional. Nuevas oficinas, proyectos globales y reconocimientos que validaron nuestro enfoque innovador.',
          stats: [
            { number: '50+', label: 'Empleados' },
            { number: '3', label: 'Países' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p3' x='0' y='0' width='120' height='120' patternUnits='userSpaceOnUse'><rect x='20' y='20' width='80' height='80' fill='none' stroke='%23667eea' stroke-width='2' opacity='0.3'/><circle cx='60' cy='60' r='8' fill='%23764ba2' opacity='0.4'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p3)'/></svg>",
          floatingIcons: [
            { emoji: '🌍', style: { top: '10%', left: '30%' } },
            { emoji: '🏆', style: { top: '40%', right: '20%' } },
            { emoji: '🎯', style: { bottom: '25%', left: '25%' } }
          ],
          floatingCards: [
            { title: 'Expansión Global', description: 'Presencia en 3 continentes' },
            { title: 'Premios', description: 'Reconocimiento internacional' },
            { title: 'Innovación', description: 'Liderando el cambio' }
          ]
        },
        {
          id: 4,
          chapterLabel: 'Capítulo 04',
          title: 'El Presente',
          description:
            'Hoy somos líderes en nuestra industria, pero seguimos siendo esa startup innovadora del garaje. Nuestro futuro es brillante y apenas estamos comenzando.',
          stats: [
            { number: '200+', label: 'Proyectos' },
            { number: '∞', label: 'Posibilidades' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><radialGradient id='rg1'><stop offset='0%' stop-color='%23667eea' stop-opacity='0.4'/><stop offset='100%' stop-color='%23764ba2' stop-opacity='0.1'/></radialGradient></defs><rect width='1000' height='1000' fill='url(%23rg1)'/></svg>",
          floatingIcons: [
            { emoji: '🔮', style: { top: '20%', right: '25%' } },
            { emoji: '⚡', style: { top: '55%', left: '20%' } },
            { emoji: '🌟', style: { bottom: '30%', right: '35%' } }
          ],
          floatingCards: [
            { title: 'Hoy', description: 'Líderes en innovación' },
            { title: 'Futuro', description: 'Construyendo el mañana' }
          ]
        }
      ]
    };
  },
  computed: {
    chapters() {
      // Usa capítulos personalizados si se proporcionan, sino los por defecto
      return this.customChapters.length > 0 ? this.customChapters : this.defaultChapters;
    }
  },
  mounted() {
    this.setupIntersectionObserver();
    this.handleScroll();
  },
  beforeUnmount() {
    if (this.observer) {
      this.observer.disconnect();
    }
  },
  methods: {
    handleScroll() {
      const container = this.$refs.container;
      if (!container) return;

      const scrollTop = container.scrollTop;
      const scrollHeight = container.scrollHeight - container.clientHeight;
      this.scrollProgress = scrollHeight > 0 ? (scrollTop / scrollHeight) * 100 : 0;

      // Efecto parallax para iconos flotantes
      this.applyParallaxEffect(scrollTop);
    },

    applyParallaxEffect(scrollTop) {
      this.chapters.forEach((chapter) => {
        chapter.floatingIcons.forEach((icon, index) => {
          const iconRefs = this.$refs[`floatingIcon-${chapter.id}-${index}`];
          if (iconRefs && iconRefs.length > 0) {
            const speed = 0.3 + index * 0.1;
            const yPos = scrollTop * speed * 0.5;
            iconRefs[0].style.transform = `translateY(${yPos}px)`;
          }
        });
      });
    },

    setupIntersectionObserver() {
      const options = {
        root: this.$refs.container,
        rootMargin: '-20% 0px -20% 0px',
        threshold: 0.3
      };

      this.observer = new IntersectionObserver((entries) => {
        entries.forEach((entry) => {
          const chapterId = parseInt(entry.target.dataset.chapter);

          if (entry.isIntersecting) {
            if (!this.visibleSections.includes(chapterId)) {
              this.visibleSections.push(chapterId);
            }
          } else {
            const index = this.visibleSections.indexOf(chapterId);
            if (index > -1) {
              this.visibleSections.splice(index, 1);
            }
          }
        });
      }, options);

      // Observar todas las secciones
      this.$nextTick(() => {
        const sections = this.$refs.sections;
        if (sections) {
          sections.forEach((section) => {
            if (section) {
              this.observer.observe(section);
            }
          });
        }
      });
    }
  }
};
</script>

<style scoped>
.parallax-wrapper {
  position: relative;
  width: 100%;
}

.parallax-container {
  height: 100vh;
  overflow-y: auto;
  perspective: 1px;
}

.progress-bar {
  position: fixed;
  top: 0;
  left: 0;
  height: 4px;
  background: linear-gradient(90deg, #003366, #cc0000);
  z-index: 1000;
  transition: width 0.3s ease;
}

.parallax-section {
  position: relative;
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 2rem;
}

.bg-layer {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-size: cover;
  background-position: center;
  background-attachment: fixed;
  transition: opacity 0.6s ease;
}

.content-wrapper {
  position: relative;
  z-index: 10;
  max-width: 1200px;
  width: 100%;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 4rem;
  align-items: center;
  opacity: 0;
  transform: translateY(50px);
  transition: all 0.8s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

.content-wrapper.visible {
  opacity: 1;
  transform: translateY(0);
}

.text-content {
  position: relative;
  padding: 2rem;
}

.timeline-dot {
  position: absolute;
  width: 20px;
  height: 20px;
  background: linear-gradient(135deg, #003366, #cc0000);
  border-radius: 50%;
  top: 50%;
  left: -10px;
  animation: pulse 2s infinite;
}

.chapter-number {
  font-size: 1rem;
  font-weight: 600;
  color: #cc0000;
  text-transform: uppercase;
  letter-spacing: 2px;
  margin-bottom: 1rem;
  opacity: 0;
  animation: slideInLeft 0.8s ease forwards 0.3s;
}

.chapter-title {
  font-size: 3rem;
  font-weight: 700;
  color: #1f2937;
  margin-bottom: 1.5rem;
  line-height: 1.2;
  opacity: 0;
  animation: slideInLeft 0.8s ease forwards 0.5s;
  background: linear-gradient(135deg, #003366, #cc0000);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.chapter-description {
  font-size: 1.1rem;
  line-height: 1.8;
  color: #374151;
  margin-bottom: 2rem;
  opacity: 0;
  animation: slideInLeft 0.8s ease forwards 0.7s;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 1rem;
  opacity: 0;
  animation: slideInUp 0.8s ease forwards 0.9s;
}

.stat-item {
  background: rgba(255, 255, 255, 0.9);
  padding: 1rem;
  border-radius: 12px;
  text-align: center;
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.stat-number {
  font-size: 2rem;
  font-weight: 700;
  color: #cc0000;
  display: block;
}

.stat-label {
  font-size: 0.9rem;
  color: #003366;
  margin-top: 0.25rem;
}

.visual-content {
  position: relative;
  height: 500px;
  opacity: 0;
  transform: scale(0.8) rotateY(15deg);
  animation: slideInRight 1s ease forwards 0.4s;
}

.floating-elements {
  position: absolute;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

.floating-icon {
  position: absolute;
  font-size: 2rem;
  opacity: 0.1;
  animation: floatRandom 8s ease-in-out infinite;
}

.floating-card {
  position: absolute;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 20px;
  padding: 2rem;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  backdrop-filter: blur(20px);
  border: 1px solid rgba(204, 0, 0, 0.3);
  animation: float 6s ease-in-out infinite;
  opacity: 0;
  transform: translateY(20px);
  transition: all 0.8s ease;
}

.floating-card h4 {
  color: #cc0000;
  margin-bottom: 0.5rem;
  font-size: 1rem;
  font-weight: 600;
}

.floating-card p {
  font-size: 0.9rem;
  color: #003366;
  margin: 0;
}

.card-1 {
  top: 10%;
  left: 10%;
  width: 200px;
  animation-delay: 0s;
}

.card-2 {
  top: 40%;
  right: 15%;
  width: 180px;
  animation-delay: 2s;
}

.card-3 {
  bottom: 20%;
  left: 20%;
  width: 160px;
  animation-delay: 4s;
}

/* Ordenamiento alternado para layouts zigzag */
.order-1 {
  order: 1;
}

.order-2 {
  order: 2;
}

/* Animaciones */
@keyframes slideInLeft {
  from {
    opacity: 0;
    transform: translateX(-30px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

@keyframes slideInRight {
  from {
    opacity: 0;
    transform: translateX(30px) scale(0.8) rotateY(15deg);
  }
  to {
    opacity: 1;
    transform: translateX(0) scale(1) rotateY(0deg);
  }
}

@keyframes slideInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes float {
  0%,
  100% {
    transform: translateY(0px) rotate(0deg);
  }
  50% {
    transform: translateY(-20px) rotate(2deg);
  }
}

@keyframes floatRandom {
  0%,
  100% {
    transform: translateY(0px) translateX(0px) rotate(0deg);
  }
  25% {
    transform: translateY(-15px) translateX(10px) rotate(5deg);
  }
  50% {
    transform: translateY(-25px) translateX(-5px) rotate(-3deg);
  }
  75% {
    transform: translateY(-10px) translateX(15px) rotate(2deg);
  }
}

@keyframes pulse {
  0%,
  100% {
    opacity: 1;
    transform: scale(1);
  }
  50% {
    opacity: 0.7;
    transform: scale(1.2);
  }
}

/* Responsive */
@media (max-width: 768px) {
  .content-wrapper {
    grid-template-columns: 1fr;
    gap: 2rem;
  }

  .chapter-title {
    font-size: 2rem;
  }

  .visual-content {
    height: 300px;
  }

  .floating-card {
    width: 150px !important;
    padding: 1rem;
  }

  .order-1,
  .order-2 {
    order: unset;
  }
}

/* Soporte para prefers-reduced-motion */
@media (prefers-reduced-motion: reduce) {
  .floating-card,
  .floating-icon,
  .timeline-dot {
    animation: none;
  }

  .content-wrapper {
    transition: opacity 0.3s ease;
  }
}
</style>
