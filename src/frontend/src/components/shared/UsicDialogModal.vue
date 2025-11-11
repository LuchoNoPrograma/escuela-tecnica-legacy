<script lang="ts" setup>
import {watchEffect} from 'vue';

/*
* se llama modelValue para que se active el modal reactivo con v-model
* Esto se hace en conjunto con el emit 'update:modelValue'
* */
const props = defineProps({
  modelValue: {
    type: Boolean,
    default: false
  },
  titulo: {
    type: String,
    required: true
  },
  tituloIconMdi: {
    type: String,
    required: true
  }
});

const emits = defineEmits({
  'update:modelValue': (modelValue: boolean) => true
});

//Click en el boton de cerrar y el valor es false de modal
const cerrarModal = () => {
  emits('update:modelValue', false);
};

//Cualquier cambio en props.modelValue (esto viene del padre mediante v-model), se emite
watchEffect(() => {
  emits('update:modelValue', props.modelValue);
})
</script>

<template>
  <v-dialog :model-value="modelValue" @update:model-value="modelValue = $event" scrollable width="720">
    <v-avatar class="card-avatar bg-grisClaro" size="60" variant="tonal">
      <v-icon color="darkText" :icon="tituloIconMdi" size="40"></v-icon>
    </v-avatar>
    <v-card class="text-left card-with-avatar" data-aos="fade-up" data-aos-duration="800"
            elevation="8" rounded="xl" variant="elevated">
      <v-card-title class="bg-primary inicio-info__card-title">
        <v-btn class="position-absolute right-0" icon variant="text" @click="cerrarModal">
          <x-icon></x-icon>
        </v-btn>
        <h3 class="text-h2 text-center mt-10 mb-4">{{ titulo }}</h3>
      </v-card-title>
      <v-card-text class="mt-2 mx-3">
        <slot></slot>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<style lang="scss" scoped>
</style>