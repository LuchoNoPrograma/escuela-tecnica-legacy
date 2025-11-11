<template>
  <div class="about-us-page">
    <!-- Otras secciones de "Sobre Nosotros" -->
    <section class="hero-section">
      <h1>Sobre Nosotros</h1>
      <p>Conoce nuestra historia...</p>
    </section>

    <!-- Componente de Historia Parallax -->
    <ParallaxHistory :custom-chapters="companyHistory" />

    <!-- Otras secciones como timeline, organigrama, misión/visión -->
    <section class="mission-vision">
      <!-- Tus cards de misión y visión existentes -->
    </section>

    <section class="team-org">
      <!-- Tu organigrama existente -->
    </section>
  </div>
</template>

<script>
import ParallaxHistory from '@/layouts/component/sobre-nosotros/ParallaxHistory.vue';
export default {
  name: 'AboutUs',
  components: {
    ParallaxHistory
  },
  data() {
    return {
      // Personaliza la historia de tu empresa
      companyHistory: [
        {
          id: 1,
          chapterLabel: 'Capítulo 01',
          title: 'Nuestros Inicios',
          description:
            'En 2019, con una visión clara y mucha pasión, decidimos crear algo diferente. Desde nuestro primer día, supimos que queríamos revolucionar la manera en que las empresas abordan la tecnología.',
          stats: [
            { number: '3', label: 'Co-fundadores' },
            { number: '1', label: 'Oficina Compartida' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p1' x='0' y='0' width='100' height='100' patternUnits='userSpaceOnUse'><circle cx='50' cy='50' r='2' fill='%23667eea' opacity='0.3'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p1)'/></svg>",
          floatingIcons: [
            { emoji: '💡', style: { top: '10%', left: '20%' } },
            { emoji: '🚀', style: { top: '60%', right: '25%' } },
            { emoji: '⭐', style: { bottom: '30%', left: '40%' } }
          ],
          floatingCards: [
            { title: 'La Idea', description: 'Tecnología que realmente importa' },
            { title: 'Primeros Pasos', description: 'De la idea a la realidad' }
          ]
        },
        {
          id: 2,
          chapterLabel: 'Capítulo 02',
          title: 'Primer Gran Proyecto',
          description:
            'Nuestro primer cliente nos dio la oportunidad de demostrar de qué estábamos hechos. Fue un desafío enorme, pero también la validación que necesitábamos para crecer.',
          stats: [
            { number: '8', label: 'Desarrolladores' },
            { number: '2', label: 'Clientes Clave' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p2' x='0' y='0' width='80' height='80' patternUnits='userSpaceOnUse'><polygon points='40,10 50,30 70,30 55,45 60,65 40,50 20,65 25,45 10,30 30,30' fill='%23764ba2' opacity='0.2'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p2)'/></svg>",
          floatingIcons: [
            { emoji: '🎯', style: { top: '15%', right: '20%' } },
            { emoji: '🏆', style: { top: '50%', left: '15%' } },
            { emoji: '💪', style: { bottom: '20%', right: '30%' } }
          ],
          floatingCards: [
            { title: 'Desafío Aceptado', description: 'Proyecto complejo, solución elegante' },
            { title: 'Cliente Satisfecho', description: 'Excedimos las expectativas' },
            { title: 'Equipo Fortalecido', description: 'Aprendimos y crecimos juntos' }
          ]
        },
        {
          id: 3,
          chapterLabel: 'Capítulo 03',
          title: 'Expansión y Reconocimiento',
          description:
            'Lo que comenzó como un pequeño equipo se convirtió en una empresa reconocida. Nuevos talentos, proyectos internacionales y premios que validan nuestro enfoque único.',
          stats: [
            { number: '25', label: 'Colaboradores' },
            { number: '5', label: 'Países' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><pattern id='p3' x='0' y='0' width='120' height='120' patternUnits='userSpaceOnUse'><rect x='20' y='20' width='80' height='80' fill='none' stroke='%23667eea' stroke-width='2' opacity='0.3'/><circle cx='60' cy='60' r='8' fill='%23764ba2' opacity='0.4'/></pattern></defs><rect width='1000' height='1000' fill='url(%23p3)'/></svg>",
          floatingIcons: [
            { emoji: '🌍', style: { top: '10%', left: '30%' } },
            { emoji: '🏅', style: { top: '40%', right: '20%' } },
            { emoji: '🚀', style: { bottom: '25%', left: '25%' } }
          ],
          floatingCards: [
            { title: 'Alcance Global', description: 'Proyectos en múltiples continentes' },
            { title: 'Reconocimientos', description: 'Premios de la industria' },
            { title: 'Cultura Única', description: 'Un lugar donde todos brillan' }
          ]
        },
        {
          id: 4,
          chapterLabel: 'Capítulo 04',
          title: 'El Futuro es Ahora',
          description:
            'Hoy somos referentes en innovación tecnológica, pero mantenemos el espíritu emprendedor del primer día. Cada proyecto es una oportunidad de superar límites y crear impacto real.',
          stats: [
            { number: '100+', label: 'Proyectos Exitosos' },
            { number: '∞', label: 'Ideas por Explorar' }
          ],
          backgroundPattern:
            "data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1000 1000'><defs><radialGradient id='rg1'><stop offset='0%' stop-color='%23667eea' stop-opacity='0.4'/><stop offset='100%' stop-color='%23764ba2' stop-opacity='0.1'/></radialGradient></defs><rect width='1000' height='1000' fill='url(%23rg1)'/></svg>",
          floatingIcons: [
            { emoji: '🔮', style: { top: '20%', right: '25%' } },
            { emoji: '⚡', style: { top: '55%', left: '20%' } },
            { emoji: '🌟', style: { bottom: '30%', right: '35%' } }
          ],
          floatingCards: [
            { title: 'Innovación Constante', description: 'Siempre un paso adelante' },
            { title: 'Impacto Real', description: 'Tecnología que transforma vidas' }
          ]
        }
      ]
    };
  }
};
</script>

<style scoped>
.about-us-page {
  min-height: 100vh;
}

.hero-section {
  padding: 4rem 2rem;
  text-align: center;
  background: linear-gradient(135deg, #200bc4 0%, #cb0b0b 100%);
  color: white;
}

.hero-section h1 {
  font-size: 3.5rem;
  font-weight: 700;
  margin-bottom: 1rem;
}

.hero-section p {
  font-size: 1.2rem;
  opacity: 0.9;
}

.mission-vision,
.team-org {
  padding: 4rem 2rem;
  max-width: 1200px;
  margin: 0 auto;
}

/* Responsive */
@media (max-width: 768px) {
  .hero-section h1 {
    font-size: 2.5rem;
  }

  .hero-section p {
    font-size: 1rem;
  }
}
</style>
