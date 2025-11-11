<script lang="ts" setup>
import { ref, type UnwrapRef } from 'vue';
import organigrama from '@/assets/images/cpeyfp_organigrama.png';
import UsicDialogModal from "@/components/shared/UsicDialogModal.vue";

const modalesInicio = ref({
  antecedentes: false,
  funcionalidad: false,
  finalidad: false,
  organigrama: false
});

const abrirModalInicio = (modal: keyof UnwrapRef<typeof modalesInicio>) => {
  modalesInicio.value[modal] = true;
};
</script>

<template>
  <div class="spacer pb-0">
    <div id="sobre-nosotros"></div>
    <div class="d-flex ga-2 justify-center flex-wrap">
      <v-btn class="font-weight-bold" color="primary" size="large" @click="abrirModalInicio('antecedentes')"> Antecedentes </v-btn>
      <v-btn class="font-weight-bold" color="primary" size="large" @click="abrirModalInicio('funcionalidad')"> Funcionalidad </v-btn>
      <v-btn class="font-weight-bold" color="primary" size="large" @click="abrirModalInicio('finalidad')"> Finalidad </v-btn>
      <v-btn class="font-weight-bold" color="primary" size="large" @click="abrirModalInicio('organigrama')"> Organigrama </v-btn>
    </div>
  </div>
  <usic-dialog-modal v-model="modalesInicio.antecedentes" titulo-icon-mdi="mdi-book-open-variant" icon-mdi="" titulo="Antecedentes">
    <p class="text-body-3">
      El <span class="font-weight-bold">Centro de Proyectos Especiales y Formación Permanente (CPEyFP)</span>, inicia sus actividades
      académicas en la gestión 2016, dando cumplimiento al modelo académico vigente de la
      <span class="font-weight-bold">Universidad Amazónica de Pando (UAP)</span>, además en reemplazo de la Unidad de Programas Especiales,
      con un principal objetivo de:
    </p>
    <p class="text-body-3">
      Establecer cursos de formación técnica además de capacitación permanente dentro de la superior casa de estudios, dirigidos a la
      comunidad universitaria, así también, a la población en general, además de buscar convenios y alianzas estratégicas con instituciones
      públicas y privadas en cooperación específica al centro.
    </p>
  </usic-dialog-modal>
  <usic-dialog-modal v-model="modalesInicio.funcionalidad" titulo-icon-mdi="mdi-school" titulo="Funcionalidad">
    <p class="text-body-3">
      El <span class="font-weight-bold">Centro de Proyectos Especiales y Formación Permanente (CPEyFP)</span>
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
  </usic-dialog-modal>
  <usic-dialog-modal v-model="modalesInicio.finalidad" titulo-icon-mdi="mdi-account-hard-hat" titulo="Finalidad">
    <p>La finalidad de <span class="font-weight-bold">Centro de Proyectos Especiales y Formación Permanente (CPEyFP) </span>es:</p>

    <p>
      Brindar servicios a partir de proyectos de formación permanente y técnica respondiendo a las necesidades locales, además de favorecer
      el mejoramiento académico, para la mejora de la calidad de vida de la comunidad universitaria y población en general.
    </p>
  </usic-dialog-modal>
  <usic-dialog-modal v-model="modalesInicio.organigrama" titulo-icon-mdi="mdi-sitemap" titulo="Organigrama">
    <v-img :src="organigrama"></v-img>
  </usic-dialog-modal>
</template>
<style lang="scss">
@import '@/assets/scss/variables';
/*
.inicio-info__card-description{
  line-height: 1.75 !important;
}
*/
.inicio-info__card-title {
  border-radius: 1.25em 1.25em 0 0 !important;
  padding: 0 !important;
  border-top: 2px solid rgba(white, 0.5) !important;
  border-left: 2px solid rgba(white, 0.5) !important;
  border-right: 2px solid rgba(white, 0.5) !important;
}

.card-with-avatar {
  position: relative;
}

.card-avatar {
  z-index: 1000 !important;
  overflow: visible;
  position: absolute;
  top: -30px; /* Ajusta según sea necesario */
  left: 50%;
  transform: translateX(-50%);
  border: 2px solid white; /* Ajusta el borde según sea necesario */
}

/*.withbg {
  background: url('path/to/your/background-image.jpg') no-repeat center center;
  background-size: cover;
}*/

.text-lightText {
  color: #999; /* Ajusta el color según sea necesario */
}
</style>
