<script setup lang="ts">
import { inject } from 'vue';

const props = defineProps({
  modelValue: {
    type: String,
    required: true
  },
  titulo: {
    type: String,
    required: true
  },
  mdiIcon: {
    type: String,
    required: true
  }
});

const modalesInicio = inject<any>('modalesInicio');
</script>

<template>
  <v-dialog v-model="props.modelValue" scrollable width="720">
    <v-card
      class="text-left card-with-avatar overflow-visible"
      data-aos="fade-up"
      data-aos-duration="800"
      elevation="8"
      rounded="xl"
      variant="elevated"
    >
      <v-card-title class="bg-primary inicio-info__card-title">
        <v-btn class="position-absolute right-0" icon variant="text" @click="modalesInicio[props.titulo].ref = false">
          <x-icon></x-icon>
        </v-btn>
        <v-avatar class="card-avatar bg-grisClaro" size="60" variant="tonal">
          <v-icon color="darkText" icon="mdi-school" size="40"></v-icon>
        </v-avatar>
        <h3 class="text-h2 text-center mt-10 mb-4">Funcionalidad</h3>
      </v-card-title>
      <v-card-text class="mt-2 mx-3">
        <p class="text-body-3">
          El <span class="font-weight-bold">Centro de Proyectos Especiales y Formación Permanente(CPEyFP)</span>
          funciona como una unidad de la Dirección Académica bajo la dependencia del Vicerrectorado
        </p>
        <div class="text-body-3">
          <p class="mb-0">El <span class="font-weight-bold">CPEyFP</span> desarrolla y ejecuta tres proyectos principales:</p>
          <ul class="mx-4">
            <li>Subunidad de Admisión y Permanencia Estudiantil (Gabinete Psicopedagógico)</li>
            <li>Subunidad de la Escuela Técnica</li>
            <li>Subunidad Programa Especial de Titulación (PET).</li>
          </ul>
        </div>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss"></style>
