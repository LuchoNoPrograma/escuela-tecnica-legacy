<template>
  <div class="aurora-wrapper" ref="timelineContainerRef">
    <div class="aurora-layer aurora-layer-1"></div>
    <div class="aurora-layer aurora-layer-2"></div>
    <div class="aurora-layer aurora-layer-3"></div>
    <div class="aurora-layer aurora-layer-4"></div>

    <div class="timeline-container-centered">
      <div class="timeline-header">
        <h1 class="title">Nuestra Trayectoria</h1>
        <p class="subtitle">Forjando el futuro, un hito a la vez</p>
      </div>

      <div class="timeline">
        <div class="timeline-line">
          <div class="timeline-line-progress" :style="{ height: scrollProgress + '%', background: lineProgressGradient }"></div>
        </div>

        <div
          v-for="(item, index) in timelineItems"
          :key="item.year"
          class="timeline-item"
          :class="{ 'is-visible': item.isVisible }"
          :ref="
            (el) => {
              if (el) itemRefs[index] = el as HTMLElement;
            }
          "
        >
          <div class="timeline-content-wrapper" :class="[index % 2 === 0 ? 'left' : 'right']">
            <div class="timeline-icon-container" :style="{ '--icon-glow-color': item.color }">
              <component :is="item.icon" class="timeline-icon" :style="{ color: item.color }" />
            </div>

            <div class="timeline-card" @mousemove="handleMouseMove" @mouseleave="handleMouseLeave">
              <div class="card-content">
                <span class="card-year" :style="{ color: item.color }">{{ item.year }}</span>
                <h3 class="card-title">{{ item.title }}</h3>
                <p class="card-description">{{ item.description }}</p>
              </div>
              <div class="card-shine"></div>
              <div class="card-glow" :style="{ '--glow-color': item.color }"></div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted, shallowRef, nextTick, computed } from 'vue';
import { Rocket, Milestone, Target, Trophy, Building2 } from 'lucide-vue-next';

interface TimelineItem {
  year: string;
  title: string;
  description: string;
  icon: any;
  color: string;
  isVisible: boolean;
}

// --- DATOS DE LA TIMELINE (Fácilmente personalizables) ---
const timelineItems = ref<TimelineItem[]>([
  {
    year: '2016',
    title: 'Génesis del Centro de Proyectos Especiales y Formación Permanente',
    description: 'Se planta la semilla de una idea revolucionaria, destinada a cambiar el paradigma digital.',
    icon: shallowRef(Rocket),
    color: '#3b82f6',
    isVisible: false
  }, // Azul
  {
    year: '2017',
    title: 'Conquista del Mercado',
    description: 'Lanzamiento exitoso del producto beta, capturando la atención de los primeros adoptantes.',
    icon: shallowRef(Milestone),
    color: '#10b981',
    isVisible: false
  }, // Verde
  {
    year: '2019',
    title: 'Expansión de Horizontes',
    description: 'Inauguramos nuestra sede europea, iniciando una nueva era de crecimiento internacional.',
    icon: shallowRef(Building2),
    color: '#8b5cf6',
    isVisible: false
  }, // Púrpura
  {
    year: '2022',
    title: 'Comunidad Millonaria',
    description: 'Celebramos el hito de un millón de usuarios activos, consolidando nuestra plataforma.',
    icon: shallowRef(Target),
    color: '#f97316',
    isVisible: false
  }, // Naranja
  {
    year: '2025',
    title: 'Galardón a la Excelencia',
    description: 'Recibimos el máximo reconocimiento de la industria por nuestra innovación y liderazgo.',
    icon: shallowRef(Trophy),
    color: '#ef4444',
    isVisible: false
  } // Rojo
]);

// --- LÓGICA DE ANIMACIÓN Y SCROLL ---
const timelineContainerRef = ref<HTMLElement | null>(null);
const itemRefs = ref<HTMLElement[]>([]);
let observer: IntersectionObserver;
const scrollProgress = ref(0);

// Nuevo: Determina el color de la línea de progreso basado en el último item visible
const lineProgressGradient = computed(() => {
  const visibleItems = timelineItems.value.filter((item) => item.isVisible);

  if (visibleItems.length > 0) {
    const lastVisibleColor = visibleItems[visibleItems.length - 1].color;
    // Para un degradado más gradual, podríamos tomar el color del penúltimo ítem si existe
    const firstVisibleColor = visibleItems[0].color; // O un color intermedio

    // Si tenemos al menos 2 ítems visibles, creamos un degradado entre el primero y el último.
    // Si solo hay 1, usamos un degradado con el mismo color para que sea sólido.
    if (visibleItems.length > 1) {
      return `linear-gradient(to top, ${lastVisibleColor}, ${firstVisibleColor})`;
    }
    return `linear-gradient(to top, ${lastVisibleColor}, ${lastVisibleColor})`;
  }
  // Color inicial o por defecto antes de que cualquier item sea visible
  return 'linear-gradient(to top, #8b5cf6, #3b82f6)';
});

onMounted(() => {
  nextTick(() => {
    observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          const itemIndex = itemRefs.value.findIndex((ref) => ref === entry.target);
          if (itemIndex !== -1) {
            if (entry.isIntersecting) {
              setTimeout(() => {
                timelineItems.value[itemIndex].isVisible = true;
              }, itemIndex * 150);
            }
            // No necesitamos hacer invisible al salir de vista para el progreso de la línea
          }
        });
      },
      { threshold: 0.25 }
    ); // Mantener un threshold para activar la animación

    itemRefs.value.forEach((ref) => {
      if (ref) observer.observe(ref);
    });

    window.addEventListener('scroll', handleScroll);
    // Llama a handleScroll una vez al montar para inicializar el progreso
    handleScroll();
  });
});

onUnmounted(() => {
  if (observer) observer.disconnect();
  window.removeEventListener('scroll', handleScroll);
});

// --- MANEJADORES DE EVENTOS ---
const handleScroll = () => {
  const container = timelineContainerRef.value;
  if (!container) return;

  const viewportHeight = window.innerHeight;
  const scrollY = window.scrollY; // Posición actual del scroll

  const containerTop = container.offsetTop;
  const containerHeight = container.scrollHeight;

  // Inicio del scroll para el progreso: cuando el fondo de la ventana llega al top de la timeline
  const scrollStart = containerTop - viewportHeight;
  // Fin del scroll para el progreso: cuando la parte inferior del contenedor de la timeline
  // está a una pequeña distancia del top de la ventana (para que la línea se complete al final)
  const scrollEnd = containerTop + containerHeight - viewportHeight * 0.2; // Ajuste: 20% de la altura de la ventana.

  let progress = 0;
  if (scrollY > scrollStart) {
    progress = ((scrollY - scrollStart) / (scrollEnd - scrollStart)) * 100;
  }

  scrollProgress.value = Math.min(100, Math.max(0, progress));
};

const handleMouseMove = (e: MouseEvent) => {
  const card = e.currentTarget as HTMLElement;
  const { width, height, left, top } = card.getBoundingClientRect();
  const x = e.clientX - left;
  const y = e.clientY - top;

  const rotateX = (y / height - 0.5) * -15;
  const rotateY = (x / width - 0.5) * 15;

  card.style.transform = `perspective(1000px) rotateX(${rotateX}deg) rotateY(${rotateY}deg) scale(1.03)`;

  const cardGlow = card.querySelector('.card-glow') as HTMLElement;
  if (cardGlow) {
    cardGlow.style.setProperty('--mouse-x', `${x}px`);
    cardGlow.style.setProperty('--mouse-y', `${y}px`);
    cardGlow.style.opacity = '0.6';
  }
};

const handleMouseLeave = (e: MouseEvent) => {
  const card = e.currentTarget as HTMLElement;
  card.style.transform = 'perspective(1000px) rotateX(0) rotateY(0) scale(1)';

  const cardGlow = card.querySelector('.card-glow') as HTMLElement;
  if (cardGlow) {
    cardGlow.style.opacity = '0';
  }
};
</script>

<style scoped>
/* --- ESTILOS DE FONDO Y CONTENEDOR --- */
.aurora-wrapper {
  background-color: #02040a;
  padding: 100px 20px;
  overflow: hidden;
  position: relative;
  font-family: 'Inter', sans-serif;
  min-height: 150vh; /* Ajusta según la altura de tu timeline */
}

@keyframes animate-aurora {
  from {
    transform: translateY(0%);
  }
  to {
    transform: translateY(-50%);
  }
}

.aurora-layer {
  position: absolute;
  left: 0;
  top: 0;
  width: 100%;
  height: 200%;
  opacity: 0.3;
  animation: animate-aurora 40s linear infinite;
  pointer-events: none; /* Asegura que no interfiera con interacciones */
}

.aurora-layer-1 {
  background-image: url('https://www.transparenttextures.com/patterns/stardust.png');
  opacity: 0.1;
  height: 100%;
  animation: none;
}
.aurora-layer-2 {
  background: radial-gradient(circle at 20% 30%, #3b82f6 0%, transparent 40%);
  animation-duration: 25s;
}
.aurora-layer-3 {
  background: radial-gradient(circle at 80% 70%, #8b5cf6 0%, transparent 40%);
  animation-duration: 30s;
}
.aurora-layer-4 {
  background: radial-gradient(circle at 50% 90%, #10b981 0%, transparent 40%);
  animation-duration: 35s;
}

/* --- CENTRADO DE LA TIMELINE --- */
.timeline-container-centered {
  max-width: 1100px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
}

.timeline-header {
  text-align: center;
  margin-bottom: 100px;
}
.title {
  font-size: clamp(2.5rem, 5vw, 4rem);
  font-weight: 800;
  color: #ffffff;
  margin-bottom: 1rem;
  letter-spacing: -1px;
  text-shadow: 0 0 10px rgba(255, 255, 255, 0.3);
}
.subtitle {
  font-size: clamp(1rem, 2vw, 1.25rem);
  color: #a3b3c6;
  max-width: 600px;
  margin: 0 auto;
}

/* --- ESTRUCTURA DE LA TIMELINE --- */
.timeline {
  position: relative;
  padding-bottom: 100px;
}
.timeline-line {
  position: absolute;
  left: 50%;
  top: 0;
  bottom: 0;
  width: 3px;
  background: linear-gradient(to top, rgba(139, 92, 246, 0.05), rgba(59, 130, 246, 0.1));
  transform: translateX(-50%);
  border-radius: 3px;
  box-shadow:
    0 0 5px rgba(255, 255, 255, 0.1),
    0 0 15px rgba(255, 255, 255, 0.05);
}
.timeline-line-progress {
  width: 100%;
  box-shadow:
    0 0 15px rgba(59, 130, 246, 0.7),
    0 0 30px rgba(139, 92, 246, 0.5);
  transition:
    height 0.3s ease-out,
    background 0.5s ease-out;
}

.timeline-item {
  display: flex;
  justify-content: center; /* Centra el contenido del item, incluyendo el icono */
  align-items: center; /* Alinea verticalmente los elementos dentro del item */
  margin-bottom: 100px;
  opacity: 0;
  transform: translateY(100px);
  transition:
    opacity 0.8s cubic-bezier(0.25, 0.8, 0.25, 1),
    transform 0.8s cubic-bezier(0.25, 0.8, 0.25, 1);
  position: relative;
}
.timeline-item.is-visible {
  opacity: 1;
  transform: translateY(0);
}

/* Pseudo-elemento para el "destello" al aparecer el item */
.timeline-item.is-visible::before {
  content: '';
  position: absolute;
  top: 50%;
  left: 50%;
  width: 0;
  height: 0;
  border-radius: 50%;
  background: radial-gradient(circle, rgba(255, 255, 255, 0.3) 0%, transparent 70%);
  animation: item-reveal-flash 0.8s ease-out forwards;
  opacity: 0;
  z-index: 5;
  transform: translate(-50%, -50%);
}
@keyframes item-reveal-flash {
  0% {
    width: 0;
    height: 0;
    opacity: 0.5;
  }
  50% {
    width: 100px;
    height: 100px;
    opacity: 0;
  }
  100% {
    width: 0;
    height: 0;
    opacity: 0;
  }
}

.timeline-content-wrapper {
  position: relative;
  width: 100%; /* El wrapper ahora ocupa todo el ancho del item */
  display: flex;
  align-items: center;
  justify-content: center; /* Centra los elementos horizontalmente */
  padding: 0; /* Quitamos el padding del wrapper */
}

/* Posicionamiento específico de las cards */
.timeline-content-wrapper.left .timeline-card {
  margin-right: calc(50% + 30px); /* 50% para empujar a la izquierda + la mitad del icono */
  /* Ajuste para que la card no se superponga al icono o la línea */
  transform: translateX(-50%); /* Empuja la card hacia la izquierda */
  text-align: right; /* Alinea el texto a la derecha dentro de la card */
}

.timeline-content-wrapper.right .timeline-card {
  margin-left: calc(50% + 30px); /* 50% para empujar a la derecha + la mitad del icono */
  /* Ajuste para que la card no se superponga al icono o la línea */
  transform: translateX(50%); /* Empuja la card hacia la derecha */
  text-align: left; /* Alinea el texto a la izquierda dentro de la card */
}

/* El icono siempre estará en el centro del timeline-item, sobre la línea */
.timeline-icon-container {
  position: absolute;
  left: 50%; /* Posiciona el centro del icono en el centro de la línea */
  transform: translateX(-50%) translateY(-50%); /* Ajusta para centrarlo perfectamente */
  top: 50%;
  z-index: 10;
  width: 60px;
  height: 60px;
  background: #0d1117;
  border-radius: 50%;
  display: grid;
  place-items: center;
  border: 3px solid #161b22;
  box-shadow:
    0 0 20px 5px var(--icon-glow-color),
    0 0 40px 10px rgba(var(--icon-glow-color-rgb, 255, 255, 255), 0.3);
  transition:
    box-shadow 0.3s ease,
    transform 0.2s ease-out;
}

/* Eliminamos estas reglas que ya no son necesarias por el nuevo posicionamiento */
.timeline-content-wrapper.left .timeline-icon-container {
  /* No hace nada */
}
.timeline-content-wrapper.right .timeline-icon-container {
  /* No hace nada */
}

.timeline-icon {
  width: 28px;
  height: 28px;
}

/* Efecto de hover en el ícono */
.timeline-icon-container:hover {
  transform: translateX(-50%) translateY(-50%) scale(1.1); /* Ligeramente más grande */
  box-shadow:
    0 0 30px 8px var(--icon-glow-color),
    0 0 60px 15px rgba(var(--icon-glow-color-rgb, 255, 255, 255), 0.5);
}

/* --- TARJETA --- */
.timeline-card {
  position: relative; /* Permite que la card se mueva con transform */
  width: 100%;
  max-width: 400px;
  background: rgba(13, 17, 23, 0.7);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 16px;
  padding: 2rem;
  transition:
    transform 0.2s ease-out,
    box-shadow 0.3s ease;
  transform-style: preserve-3d;
  box-shadow:
    0 10px 30px rgba(0, 0, 0, 0.2),
    0 0 0 0 transparent;
  overflow: hidden;
}

/* Brillo al pasar el mouse por encima de la tarjeta */
.card-shine {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  border-radius: 16px;
  background: radial-gradient(circle at var(--mouse-x, 50%) var(--mouse-y, 50%), rgba(255, 255, 255, 0.15) 0%, rgba(255, 255, 255, 0) 70%);
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
}
.timeline-card:hover .card-shine {
  opacity: 1;
}

.card-glow {
  position: absolute;
  inset: -2px;
  border-radius: 16px;
  background: radial-gradient(circle at var(--mouse-x, 50%) var(--mouse-y, 50%), var(--glow-color) 0%, transparent 40%);
  opacity: 0;
  transition: opacity 0.3s ease;
  z-index: -1;
  filter: blur(15px);
  pointer-events: none;
}
.timeline-card:hover .card-glow {
  opacity: 0.6;
}

.card-content {
  position: relative;
  z-index: 1;
}

.card-year {
  font-weight: 600;
  font-size: 0.9rem;
  margin-bottom: 0.5rem;
  opacity: 0.8;
  letter-spacing: 0.5px;
}
.card-title {
  font-size: 1.5rem;
  font-weight: 700;
  color: #ffffff;
  margin: 0 0 0.75rem 0;
  text-shadow: 0 0 5px rgba(255, 255, 255, 0.1);
}
.card-description {
  font-size: 1rem;
  color: #a3b3c6;
  line-height: 1.6;
}

/* --- ANIMACIONES DE ENTRADA COREOGRAFIADAS --- */
.timeline-item.is-visible .timeline-icon-container {
  animation: pop-in 0.7s 0.2s cubic-bezier(0.175, 0.885, 0.32, 1.275) both;
}
.timeline-item.is-visible .timeline-card {
  animation: fade-in-up 0.9s 0.4s both;
}
@keyframes pop-in {
  0% {
    transform: translateX(-50%) translateY(-50%) scale(0);
    opacity: 0;
  }
  80% {
    opacity: 1;
  }
  100% {
    transform: translateX(-50%) translateY(-50%) scale(1);
    opacity: 1;
  }
}
@keyframes fade-in-up {
  0% {
    opacity: 0;
    transform: translateY(60px) scale(0.9);
  }
  100% {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

/* Animación de los "aurora layers" para que sean un poco más dinámicos */
@keyframes animate-aurora {
  0% {
    transform: translate(0, 0);
  }
  50% {
    transform: translate(-5%, -10%);
  }
  100% {
    transform: translate(0, 0);
  }
}
.aurora-layer-2 {
  animation-duration: 35s;
  animation-timing-function: ease-in-out;
  animation-iteration-count: infinite;
}
.aurora-layer-3 {
  animation-duration: 40s;
  animation-timing-function: ease-in-out;
  animation-iteration-count: infinite;
  animation-delay: 2s;
}
.aurora-layer-4 {
  animation-duration: 45s;
  animation-timing-function: ease-in-out;
  animation-iteration-count: infinite;
  animation-delay: 1s;
}

/* --- RESPONSIVE --- */
@media (max-width: 900px) {
  .timeline-line {
    left: 30px;
  } /* Mantiene la línea a la izquierda */

  .timeline-item {
    justify-content: flex-start; /* Alinea los ítems a la izquierda para móvil */
  }

  .timeline-content-wrapper {
    width: 100%;
    justify-content: flex-start; /* Alinea los elementos del wrapper a la izquierda */
  }

  .timeline-icon-container {
    left: 30px; /* Posiciona el icono sobre la línea móvil */
    transform: translateX(-50%) translateY(-50%); /* Ajusta el centrado horizontal */
  }

  .timeline-content-wrapper.left .timeline-card,
  .timeline-content-wrapper.right .timeline-card {
    margin-left: 80px; /* Espacio fijo para la card a la derecha del icono */
    margin-right: 0;
    transform: translateX(0); /* Resetea la transformación para móvil */
    text-align: left; /* Alinea el texto a la izquierda en móvil */
  }
}

/* Asegura que el scroll se active en el body/html para que la línea de progreso funcione */
body,
html {
  height: 100%;
  margin: 0;
  padding: 0;
  scroll-behavior: smooth;
}
</style>
