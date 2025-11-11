<script setup lang="ts">
import type { InstitucionDto, NivelAcademicoDto } from "@/model/entity";
import axiosService from "@/service/axiosService";
import { inject, ref, type Ref } from "vue";

const verModalFormPreinscripcion = inject("verModalFormPreinscripcion") as Ref<boolean>;
const listaUniversidad = ref<InstitucionDto[]>([]);
const listaNivelAcademico = ref<NivelAcademicoDto[]>([]);

function cerrarModal() {
  verModalFormPreinscripcion.value = false;

}

async function cargarListas() {
  const response = await axiosService.get('/api/institucion');
  if (response.status !== 200) {
    return;
  }
  listaUniversidad.value = response.data;

  const response2 = await axiosService.get('/api/grado-academico');
  if (response2.status !== 200) {
    return;
  }
  listaNivelAcademico.value = response2.data;
}

cargarListas();
</script>

<template>
  <v-dialog v-model="verModalFormPreinscripcion" :persistent="true" :scrollable="true" max-width="1020"
            content-class="dialog-top">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4">
              Registrar Preinscripción
            </v-card-title>
          </div>
          <div class="ml-auto flex-shrink-0">
            <v-btn icon variant="text" @click="cerrarModal();">
              <x-icon width="20"></x-icon>
            </v-btn>
          </div>
        </div>
      </v-card-item>
      <!--Aqui todo el contenido del modal -->
      <v-card-item>
        <v-row class="mt-2">
          <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
            <v-text-field counter maxlength="50" type="text"
                          label="Nro de Cedeula de Identidad"
                          persistent-counter placeholder="ingrese su c.i."></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="3" md="4" sm="3" xs="3">
            <v-text-field label="Nombre:"></v-text-field>
          </v-col>
          <v-col cols="3" md="4" sm="3" xs="12">
            <v-text-field label="Apellido Paterno:"></v-text-field>
          </v-col>
          <v-col cols="3" md="4" sm="3" xs="12">
            <v-text-field label="Apellido Materno:"></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="3" md="4" sm="3" xs="3">
            <v-text-field label="Dirección:"></v-text-field>
          </v-col>
          <v-col cols="3" md="4" sm="3" xs="12">
            <v-text-field label="Email:" type="email"></v-text-field>
          </v-col>
          <v-col cols="3" md="4" sm="3" xs="12">
            <v-text-field label="Nro. Celular:"></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-autocomplete :items="listaUniversidad" item-title="nombre"
                            item-value="idInstitucion" return-object label="Universidad">
            </v-autocomplete>
          </v-col>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-autocomplete :items="listaNivelAcademico"
                            item-title="grado"
                            item-value="idCategoria" return-object label="Grado Academico">
            </v-autocomplete>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <!--
            La documentacion no es tan clara, pero dejo referencias
            repositorio github: https://github.com/JaxThePrime/vue3-dropzone
            archivo componente: https://github.com/JaxThePrime/vue3-dropzone/blob/master/src/components/Vue3Dropzone.vue
            demo: https://vue-dropzone-preview.vercel.app/
            -->
            <vue3-dropzone height="260px" v-ripple :show-select-button="false"
                           :accept="['png', 'jpg', 'jpeg', 'webp']">
              <template v-slot:title>
                <div class="text-center mb-4">
                  Arrastra y suelta la imagen el afiche del curso
                </div>
              </template>
              <template v-slot:description>
                <p class="mt-4 text-muted text-center fs-5">
                  El archivo no debe superar los 2MB
                </p>
              </template>
            </vue3-dropzone>
          </v-col>
        </v-row>
      </v-card-item>
      <!--Find de todo el contenido del modal -->
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss">

</style>