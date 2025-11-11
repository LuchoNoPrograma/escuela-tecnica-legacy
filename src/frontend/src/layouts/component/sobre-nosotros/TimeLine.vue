<template>
  <section class="py-12 bg-gray-50">
    <div class="max-w-4xl mx-auto">
      <h2 class="text-4xl font-bold text-center mb-12 text-gray-800">Nuestra Trayectoria</h2>

      <div class="relative pl-10">
        <div class="absolute left-4 top-0 w-1 bg-gradient-to-b from-red-400 to-red-300 h-full"></div>

        <div v-for="(item, index) in timelineData" :key="index" class="relative mb-12 flex items-start">
          <div
            v-motion
            :initial="{ opacity: 0, y: 50 }"
            :visible="{ opacity: 1, y: 0 }"
            :transition="{ duration: 0.6, delay: index * 0.2 }"
            class="flex items-center gap-4"
          >
            <div class="w-12 h-12 rounded-full bg-white shadow-lg flex items-center justify-center border-4 border-red-400">
              <component :is="item.icon" class="w-6 h-6 text-red-500" />
            </div>

            <div class="bg-white shadow-md rounded-lg p-6 flex-1">
              <span class="text-sm text-red-500 font-semibold">{{ item.year }}</span>
              <h3 class="text-xl font-bold text-gray-700 mb-2">{{ item.title }}</h3>
              <p class="text-gray-600">{{ item.desc }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup lang="ts">
import { Building, GraduationCap, Globe, Award, Monitor } from 'lucide-vue-next';

interface TimelineItem {
  year: string;
  title: string;
  desc: string;
  icon: any;
}

const timelineData: TimelineItem[] = [
  {
    year: '2015',
    title: 'Creación del CPEyFP',
    desc: 'La UAP funda el Centro de Proyectos Especiales y Formación Permanente.',
    icon: Building
  },
  {
    year: '2016',
    title: 'Primer Programa Certificado',
    desc: 'Se lanza el curso de Inglés Técnico con 60 participantes.',
    icon: GraduationCap
  },
  {
    year: '2018',
    title: 'Alianza Internacional',
    desc: 'Convenio con la Universidad de São Paulo para proyectos de investigación.',
    icon: Globe
  },
  {
    year: '2020',
    title: 'Graduación PET',
    desc: 'Más de 180 egresados finalizan la fase de titulación especial.',
    icon: Award
  },
  {
    year: '2024',
    title: 'Plataforma Virtual',
    desc: 'Campus online para llegar a toda la Amazonía.',
    icon: Monitor
  }
];
</script>

<style scoped>
@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(248, 113, 113, 0.5);
  }
  70% {
    box-shadow: 0 0 0 10px rgba(248, 113, 113, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(248, 113, 113, 0);
  }
}

.w-12.h-12.rounded-full {
  animation: pulse 2s infinite;
}
</style>
