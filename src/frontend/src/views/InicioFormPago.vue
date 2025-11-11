<script setup lang="ts">
import UsicCardBase from "@/components/shared/UsicCardBase.vue";
import BaseBreadcrumb from "@/components/shared/BaseBreadcrumb.vue";
import {provide, ref, type Ref} from "vue";


const verModalPago = ref<boolean>(false);
provide<Ref<boolean>>("verModalPreinscritos", verModalPago)

const abrirModalRealizarPago = async () => {
  verModalPago.value = true;
};

function cerrarModal() {
  verModalPago.value = false;

}
</script>

<template>
  <base-breadcrumb></base-breadcrumb>
  <v-row>
    <v-col cols="12" md="12">
      <usic-card-base title="Bienvenido....">
      </usic-card-base>
    </v-col>
  </v-row>

  <v-dialog v-model="verModalPago" :persistent="true" :scrollable="true" max-width="1020"
            content-class="dialog-top">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4">
              Realizar Pago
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
          <v-col class="pb-0" cols="12" lg="6" md="12" sm="12">
            <v-row class="mt-2">

              <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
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
              <v-col cols="12" class="bordered-list">
                <v-card-title class="headline">Detalles del Curso</v-card-title>
                <v-list-item>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-account</v-icon>
                    <span class="headline"> Tutor: </span>Lic. ELIZABETH DURI MONASTERIO
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-calendar</v-icon>
                    <span class="headline"> Fecha Inicio: </span>15 mayo 2024
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-calendar</v-icon>
                    <span class="headline"> Fecha Fin: </span>30 mayo 2024
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-school</v-icon>
                    <span class="headline"> Modalidad: </span>Presencial
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-chart-bar</v-icon>
                    <span class="headline"> Nivel: </span>Técnico Medio
                  </v-list-item-title>
                </v-list-item>

                <v-card-title class="headline">Precios:</v-card-title>
                <v-list-item>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-currency-usd</v-icon>
                    <span class="headline"> Licenciado: </span>100.0Bs.
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-currency-usd</v-icon>
                    <span class="headline"> Universitario: </span>50.0Bs.
                  </v-list-item-title>
                </v-list-item>
              </v-col>
            </v-row>
          </v-col>
          <v-col class="pb-0" cols="12" lg="6" md="12" sm="12">
            <v-row class="mt-2">
              <p>
                Por favor, adjunte el comprobante bancario del pago realizado. Si ya ha realizado este proceso
                anteriormente, su registro será actualizado con la nueva información.

                Este proceso se llevará a cabo únicamente si está matriculado en el curso. Si no está seguro de su
                matriculación, revise su correo de Gmail y verifique si ha recibido la notificación correspondiente.
              </p>
              <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                <v-text-field counter maxlength="50" type="text"
                              label="Nro de Cedeula de Identidad"
                              persistent-counter placeholder="ingrese su c.i."
                ></v-text-field>
              </v-col>
              <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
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
          </v-col>
        </v-row>
        <p></p>
        <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioCosto()" class="mr-2">
          Enviar
        </v-btn>

      </v-card-item>
      <!--Find de todo el contenido del modal -->
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss">
.headline {
  font-weight: bold;
}

.bordered-list .bordered-item {
  border-bottom: 1px solid #ccc;
  padding: 8px 0;
}
</style>