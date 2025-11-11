<template>
  <div class="organigrama-container">
    <!-- Efectos de fondo animado -->
    <div class="background-effects">
      <div class="gradient-sphere sphere-1"></div>
      <div class="gradient-sphere sphere-2"></div>
      <div class="gradient-sphere sphere-3"></div>
    </div>

    <!-- Título principal -->
    <h1 class="main-title">
      <span class="title-text" data-text="Organigrama Institucional">Organigrama Institucional</span>
      <span class="title-text2">Centro de Proyectos Especiales y Formación Permanente</span>
    </h1>

    <!-- Contenedor del organigrama -->
    <div class="org-chart">
      <!-- Nivel 1: Vicerrector -->
      <div class="level level-1">
        <div class="node-wrapper">
          <div
            class="org-node executive-node"
            @mouseenter="hoveredNode = 'vicerrector'"
            @mouseleave="hoveredNode = null"
            :class="{ hovered: hoveredNode === 'vicerrector' }"
          >
            <div class="node-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M12 2L2 7V11C2 16.55 5.84 21.74 11 22.96C16.16 21.74 22 16.55 22 11V7L12 2Z"
                  stroke="currentColor"
                  stroke-width="2"
                />
                <path
                  d="M12 11C13.6569 11 15 9.65685 15 8C15 6.34315 13.6569 5 12 5C10.3431 5 9 6.34315 9 8C9 9.65685 10.3431 11 12 11Z"
                  fill="currentColor"
                />
                <path d="M12 12C9.33 12 4 13.34 4 16V18H20V16C20 13.34 14.67 12 12 12Z" fill="currentColor" />
              </svg>
            </div>
            <h3>VICERRECTOR - UAP</h3>
            <div class="node-glow"></div>
          </div>
        </div>
      </div>

      <!-- Nivel 2: Director Académico -->
      <div class="level level-2">
        <div class="node-wrapper">
          <div
            class="org-node director-node"
            @mouseenter="hoveredNode = 'director'"
            @mouseleave="hoveredNode = null"
            :class="{ hovered: hoveredNode === 'director' }"
          >
            <div class="node-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M12 2C6.48 2 2 6.48 2 12C2 17.52 6.48 22 12 22C17.52 22 22 17.52 22 12C22 6.48 17.52 2 12 2Z"
                  stroke="currentColor"
                  stroke-width="2"
                />
                <path
                  d="M12 6C13.66 6 15 7.34 15 9C15 10.66 13.66 12 12 12C10.34 12 9 10.66 9 9C9 7.34 10.34 6 12 6Z"
                  fill="currentColor"
                />
                <path d="M12 13C14.67 13 20 14.33 20 17V19H4V17C4 14.33 9.33 13 12 13Z" fill="currentColor" />
              </svg>
            </div>
            <h3>DIRECTOR ACADÉMICO</h3>
            <div class="node-glow"></div>
          </div>
        </div>
      </div>

      <!-- Nivel 3: Responsable del Centro -->
      <div class="level level-3">
        <div class="node-wrapper">
          <div
            class="org-node manager-node"
            @mouseenter="hoveredNode = 'responsable'"
            @mouseleave="hoveredNode = null"
            :class="{ hovered: hoveredNode === 'responsable' }"
          >
            <div class="node-icon">
              <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                <path
                  d="M12 2L3.5 7V11.5C3.5 16.75 6.84 21.73 12 23C17.16 21.73 20.5 16.75 20.5 11.5V7L12 2Z"
                  stroke="currentColor"
                  stroke-width="2"
                />
                <path
                  d="M12 11.5C13.38 11.5 14.5 10.38 14.5 9C14.5 7.62 13.38 6.5 12 6.5C10.62 6.5 9.5 7.62 9.5 9C9.5 10.38 10.62 11.5 12 11.5Z"
                  fill="currentColor"
                />
                <path d="M12 12.5C10.01 12.5 6 13.51 6 15.5V17H18V15.5C18 13.51 13.99 12.5 12 12.5Z" fill="currentColor" />
              </svg>
            </div>
            <h3>RESPONSABLE DEL CENTRO DE<br />PROYECTOS ESPECIALES Y FORMACIÓN<br />PERMANENTE</h3>
            <div class="node-glow"></div>
          </div>
        </div>
      </div>

      <!-- Nivel 4: Auxiliares -->
      <div class="level level-4">
        <div class="auxiliary-level-wrapper">
          <div class="split-container">
            <div class="node-wrapper">
              <div
                class="org-node auxiliary-node"
                @mouseenter="hoveredNode = 'aux-procesos'"
                @mouseleave="hoveredNode = null"
                :class="{ hovered: hoveredNode === 'aux-procesos' }"
              >
                <div class="node-icon">
                  <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <circle cx="12" cy="8" r="3" fill="currentColor" />
                    <path d="M16 14H8C8 16.21 9.79 18 12 18C14.21 18 16 16.21 16 14Z" fill="currentColor" />
                    <rect x="4" y="4" width="16" height="16" rx="2" stroke="currentColor" stroke-width="2" fill="none" />
                  </svg>
                </div>
                <h3>AUXILIAR DE PROCESOS<br />ACADÉMICOS ADMINISTRATIVOS</h3>
                <div class="node-glow"></div>
              </div>
            </div>

            <div class="node-wrapper">
              <div
                class="org-node auxiliary-node"
                @mouseenter="hoveredNode = 'aux-admin'"
                @mouseleave="hoveredNode = null"
                :class="{ hovered: hoveredNode === 'aux-admin' }"
              >
                <div class="node-icon">
                  <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <circle cx="12" cy="8" r="3" fill="currentColor" />
                    <path d="M16 14H8C8 16.21 9.79 18 12 18C14.21 18 16 16.21 16 14Z" fill="currentColor" />
                    <path d="M3 5H21V19H3V5Z" stroke="currentColor" stroke-width="2" fill="none" />
                    <path d="M8 10H16M8 14H16" stroke="currentColor" stroke-width="1.5" />
                  </svg>
                </div>
                <h3>AUXILIAR ADMINISTRATIVO</h3>
                <div class="node-glow"></div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Nivel 5: Responsables finales -->
      <div class="level level-5">
        <div class="triple-container">
          <div class="node-wrapper">
            <div
              class="org-node final-node"
              @mouseenter="hoveredNode = 'escuela'"
              @mouseleave="hoveredNode = null"
              :class="{ hovered: hoveredNode === 'escuela' }"
            >
              <div class="node-icon">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path d="M12 3L1 9L12 15L21 10.09V17H23V9L12 3Z" stroke="currentColor" stroke-width="2" />
                  <path d="M5 13.18V17L12 21L19 17V13.18L12 17L5 13.18Z" fill="currentColor" />
                </svg>
              </div>
              <h3>RESPONSABLE DE LA ESCUELA<br />TÉCNICA</h3>
              <div class="node-glow"></div>
            </div>
          </div>

          <div class="node-wrapper">
            <div
              class="org-node final-node"
              @mouseenter="hoveredNode = 'pet'"
              @mouseleave="hoveredNode = null"
              :class="{ hovered: hoveredNode === 'pet' }"
            >
              <div class="node-icon">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path
                    d="M19 3H5C3.89 3 3 3.89 3 5V19C3 20.11 3.89 21 5 21H19C20.11 21 21 20.11 21 19V5C21 3.89 20.11 3 19 3Z"
                    stroke="currentColor"
                    stroke-width="2"
                  />
                  <path d="M12 7V12L14.5 13.5" stroke="currentColor" stroke-width="2" />
                  <circle cx="12" cy="12" r="5" stroke="currentColor" stroke-width="2" fill="none" />
                </svg>
              </div>
              <h3>RESPONSABLE DEL PET Y EL<br />PROGRAMA DE SECRETARIADO</h3>
              <div class="node-glow"></div>
            </div>
          </div>

          <div class="node-wrapper">
            <div
              class="org-node final-node"
              @mouseenter="hoveredNode = 'gabinete'"
              @mouseleave="hoveredNode = null"
              :class="{ hovered: hoveredNode === 'gabinete' }"
            >
              <div class="node-icon">
                <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                  <path
                    d="M12 2L2 7V10C2 15.05 5.84 19.74 11 20.96L12 21L13 20.96C18.16 19.74 22 15.05 22 10V7L12 2Z"
                    stroke="currentColor"
                    stroke-width="2"
                  />
                  <path d="M12 6L8 10L12 14L16 10L12 6Z" fill="currentColor" />
                  <path d="M9 11V16H15V11" stroke="currentColor" stroke-width="1.5" />
                </svg>
              </div>
              <h3>RESPONSABLE DEL GABINETE<br />PSICOPEDAGÓGICO</h3>
              <div class="node-glow"></div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue';

export default {
  name: 'OrganigramaInteractivo',
  setup() {
    const hoveredNode = ref(null);

    // Animación de partículas de fondo
    const animateBackground = () => {
      const spheres = document.querySelectorAll('.gradient-sphere');
      spheres.forEach((sphere, index) => {
        const duration = 15 + index * 5;
        sphere.style.animation = `float ${duration}s ease-in-out infinite`;
      });
    };

    onMounted(() => {
      animateBackground();

      // Animación de entrada para los nodos
      const nodes = document.querySelectorAll('.org-node');
      nodes.forEach((node, index) => {
        node.style.opacity = '0';
        node.style.transform = 'translateY(20px)';
        setTimeout(() => {
          node.style.transition = 'all 0.6s cubic-bezier(0.34, 1.56, 0.64, 1)';
          node.style.opacity = '1';
          node.style.transform = 'translateY(0)';
        }, index * 100);
      });
    });

    return {
      hoveredNode
    };
  }
};
</script>

<style scoped>
/* Variables CSS para colores consistentes */
:root {
  --color-executive: #6366f1;
  --color-director: #8b5cf6;
  --color-manager: #ec4899;
  --color-auxiliary: #f59e0b;
  --color-final: #10b981;
  --bg-dark: #0f172a;
  --bg-card: rgba(30, 41, 59, 0.8);
  --text-primary: #f1f5f9;
  --text-secondary: #cbd5e1;
}

/* Contenedor principal */
.organigrama-container {
  min-height: 100vh;
  background: var(--bg-dark);
  padding: 2rem;
  position: relative;
  overflow: hidden;
  font-family:
    'Inter',
    -apple-system,
    BlinkMacSystemFont,
    sans-serif;
}

/* Efectos de fondo animado */
.background-effects {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
}

.gradient-sphere {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  opacity: 0.3;
}

.sphere-1 {
  width: 600px;
  height: 600px;
  background: radial-gradient(circle, var(--color-executive) 0%, transparent 70%);
  top: -200px;
  left: -200px;
}

.sphere-2 {
  width: 400px;
  height: 400px;
  background: radial-gradient(circle, var(--color-manager) 0%, transparent 70%);
  bottom: -100px;
  right: -100px;
}

.sphere-3 {
  width: 500px;
  height: 500px;
  background: radial-gradient(circle, var(--color-final) 0%, transparent 70%);
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

@keyframes float {
  0%,
  100% {
    transform: translate(0, 0) scale(1);
  }
  25% {
    transform: translate(50px, -30px) scale(1.1);
  }
  50% {
    transform: translate(-30px, 50px) scale(0.9);
  }
  75% {
    transform: translate(30px, 30px) scale(1.05);
  }
}

/* Título principal */
.main-title {
  text-align: center;
  margin-bottom: 4rem;
  position: relative;
  z-index: 1;
}

.title-text {
  font-size: 3.5rem;
  font-weight: 900;
  background: linear-gradient(45deg, #0ea5e9, #3b82f6, #6366f1, #0ea5e9);
  background-size: 100% 100%;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  text-transform: uppercase;
  letter-spacing: -0.02em;
  display: block;
  margin-bottom: 0.5rem;
  position: relative;
}

.title-text2 {
  font-size: 3.5rem;
  font-weight: 400;
  background: linear-gradient(45deg, #3a0ee9, #3b82f6, #ef0909, #e90e0e);
  background-size: 100% 100%;
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  text-transform: uppercase;
  letter-spacing: -0.02em;
  display: block;
  margin-bottom: 0.5rem;
  position: relative;
}
@keyframes gradientShift {
  0% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
  100% {
    background-position: 0% 50%;
  }
}

@keyframes glow {
  from {
    filter: drop-shadow(0 0 20px rgba(59, 130, 246, 0.5)) drop-shadow(0 0 40px rgba(59, 130, 246, 0.3));
  }
  to {
    filter: drop-shadow(0 0 30px rgba(59, 130, 246, 0.8)) drop-shadow(0 0 60px rgba(59, 130, 246, 0.5));
  }
}

@keyframes pulse {
  0%,
  100% {
    transform: scale(1);
    opacity: 0.5;
  }
  50% {
    transform: scale(1.05);
    opacity: 0.8;
  }
}

@keyframes sparkle {
  0%,
  100% {
    opacity: 0;
    transform: scale(0.8);
  }
  50% {
    opacity: 1;
    transform: scale(1);
  }
}

.main-title::before {
  left: -100%;
}

.main-title::after {
  right: -100%;
  animation-delay: 1.5s;
}

@keyframes energyLine {
  0% {
    transform: translateY(-50%) translateX(0);
    opacity: 0;
  }
  50% {
    opacity: 1;
  }
  100% {
    transform: translateY(-50%) translateX(200%);
    opacity: 0;
  }
}

.subtitle {
  font-size: 1.25rem;
  color: var(--text-secondary);
  font-weight: 400;
  display: block;
}

/* Organigrama */
.org-chart {
  max-width: 1400px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
}

.level {
  display: flex;
  justify-content: center;
  margin-bottom: 2rem;
  position: relative;
}

.node-wrapper {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
}

/* Nodos del organigrama */
.org-node {
  backdrop-filter: blur(10px);
  border: 2px solid transparent;
  border-radius: 20px;
  padding: 1.5rem 2rem;
  position: relative;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  min-width: 280px;
  max-width: 350px;
  text-align: center;
  overflow: hidden;
}

/* Colores específicos por nivel jerárquico */
.executive-node {
  background: linear-gradient(135deg, rgba(99, 102, 241, 0.2), rgba(79, 70, 229, 0.15));
  border-color: rgba(99, 102, 241, 0.5);
  box-shadow:
    0 10px 30px rgba(99, 102, 241, 0.2),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

.director-node {
  background: linear-gradient(135deg, rgba(139, 92, 246, 0.2), rgba(124, 58, 237, 0.15));
  border-color: rgba(139, 92, 246, 0.5);
  box-shadow:
    0 10px 30px rgba(139, 92, 246, 0.2),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

.manager-node {
  background: linear-gradient(135deg, rgba(236, 72, 153, 0.2), rgba(219, 39, 119, 0.15));
  border-color: rgba(236, 72, 153, 0.5);
  box-shadow:
    0 10px 30px rgba(236, 72, 153, 0.2),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

.auxiliary-node {
  background: linear-gradient(135deg, rgba(245, 158, 11, 0.2), rgba(217, 119, 6, 0.15));
  border-color: rgba(245, 158, 11, 0.5);
  box-shadow:
    0 10px 30px rgba(245, 158, 11, 0.2),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

.final-node {
  background: linear-gradient(135deg, rgba(16, 185, 129, 0.2), rgba(5, 150, 105, 0.15));
  border-color: rgba(16, 185, 129, 0.5);
  box-shadow:
    0 10px 30px rgba(16, 185, 129, 0.2),
    inset 0 1px 0 rgba(255, 255, 255, 0.1);
}

.org-node::before {
  content: '';
  position: absolute;
  inset: -2px;
  border-radius: 20px;
  padding: 2px;
  -webkit-mask:
    linear-gradient(#fff 0 0) content-box,
    linear-gradient(#fff 0 0);
  -webkit-mask-composite: xor;
  mask-composite: exclude;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.executive-node::before {
  background: linear-gradient(135deg, var(--color-executive), #4c1d95);
}

.director-node::before {
  background: linear-gradient(135deg, var(--color-director), #6d28d9);
}

.manager-node::before {
  background: linear-gradient(135deg, var(--color-manager), #be185d);
}

.auxiliary-node::before {
  background: linear-gradient(135deg, var(--color-auxiliary), #d97706);
}

.final-node::before {
  background: linear-gradient(135deg, var(--color-final), #059669);
}

.org-node:hover::before,
.org-node.hovered::before {
  opacity: 1;
}

.org-node:hover,
.org-node.hovered {
  transform: translateY(-5px) scale(1.02);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.4);
  border-color: transparent;
}

/* Iconos en los nodos */
.node-icon {
  width: 50px;
  height: 50px;
  margin: 0 auto 1rem;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
  color: var(--text-primary);
}

.node-icon svg {
  width: 30px;
  height: 30px;
}

/* Colores específicos por nivel */
.executive-node .node-icon {
  background: linear-gradient(135deg, var(--color-executive), #4c1d95);
  box-shadow: 0 0 20px rgba(99, 102, 241, 0.5);
}

.director-node .node-icon {
  background: linear-gradient(135deg, var(--color-director), #6d28d9);
  box-shadow: 0 0 20px rgba(139, 92, 246, 0.5);
}

.manager-node .node-icon {
  background: linear-gradient(135deg, var(--color-manager), #be185d);
  box-shadow: 0 0 20px rgba(236, 72, 153, 0.5);
}

.auxiliary-node .node-icon {
  background: linear-gradient(135deg, var(--color-auxiliary), #d97706);
  box-shadow: 0 0 20px rgba(245, 158, 11, 0.5);
}

.final-node .node-icon {
  background: linear-gradient(135deg, var(--color-final), #059669);
  box-shadow: 0 0 20px rgba(16, 185, 129, 0.5);
}

/* Texto de los nodos */
.org-node h3 {
  color: var(--text-primary);
  font-size: 0.9rem;
  font-weight: 600;
  line-height: 1.4;
  margin: 0;
  letter-spacing: 0.01em;
}

/* Efecto glow */
.node-glow {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 100px;
  height: 100px;
  transform: translate(-50%, -50%);
  background: radial-gradient(circle, currentColor, transparent);
  opacity: 0;
  filter: blur(40px);
  transition: opacity 0.3s ease;
  pointer-events: none;
}

.executive-node .node-glow {
  color: var(--color-executive);
}
.director-node .node-glow {
  color: var(--color-director);
}
.manager-node .node-glow {
  color: var(--color-manager);
}
.auxiliary-node .node-glow {
  color: var(--color-auxiliary);
}
.final-node .node-glow {
  color: var(--color-final);
}

.org-node:hover .node-glow,
.org-node.hovered .node-glow {
  opacity: 0.3;
}

/* Contenedores de múltiples nodos */
.split-container,
.triple-container {
  display: flex;
  gap: 4rem;
  justify-content: center;
  align-items: flex-start;
}

/* Wrapper específico para el nivel de auxiliares */
.auxiliary-level-wrapper {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.auxiliary-level-wrapper .split-container {
  gap: 3rem;
}

/* Leyenda */
.legend {
  margin-top: 4rem;
  padding: 2rem;
  background: var(--bg-card);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  max-width: 800px;
  margin-left: auto;
  margin-right: auto;
  position: relative;
  z-index: 1;
}

.legend h4 {
  color: var(--text-primary);
  font-size: 1.25rem;
  margin-bottom: 1.5rem;
  text-align: center;
  font-weight: 600;
}

.legend-items {
  display: flex;
  justify-content: space-around;
  flex-wrap: wrap;
  gap: 1.5rem;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 0.75rem;
}

.legend-color {
  width: 30px;
  height: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
}

.legend-color.executive {
  background: linear-gradient(135deg, var(--color-executive), #4c1d95);
}

.legend-color.director {
  background: linear-gradient(135deg, var(--color-director), #6d28d9);
}

.legend-color.manager {
  background: linear-gradient(135deg, var(--color-manager), #be185d);
}

.legend-color.auxiliary {
  background: linear-gradient(135deg, var(--color-auxiliary), #d97706);
}

.legend-color.final {
  background: linear-gradient(135deg, var(--color-final), #059669);
}

.legend-item span {
  color: var(--text-secondary);
  font-size: 0.875rem;
}

/* Responsive design */
@media (max-width: 1200px) {
  .title-text {
    font-size: 2.5rem;
  }

  .split-container,
  .triple-container {
    gap: 2rem;
  }
}

@media (max-width: 768px) {
  .title-text {
    font-size: 2rem;
  }

  .subtitle {
    font-size: 1rem;
  }

  .org-node {
    min-width: 240px;
    padding: 1.25rem 1.5rem;
  }

  .org-node h3 {
    font-size: 0.8rem;
  }

  .split-container,
  .triple-container {
    flex-direction: column;
    align-items: center;
  }

  .legend-items {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>
