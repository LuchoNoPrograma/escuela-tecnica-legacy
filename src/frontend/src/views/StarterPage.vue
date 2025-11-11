<script lang="ts" setup>
import {onMounted, ref} from 'vue';
import BaseBreadcrumb from '@/components/shared/BaseBreadcrumb.vue';
import axiosService from "@/service/axiosService";
import type {PersonaSimpleDto} from "@/model/entity";
import UsicCardBase from "@/components/shared/UsicCardBase.vue";
import type {DataTableEncabezadoType} from "@/types/VuetifyType";

//========== VARIABLES REACTIVAS DE VUE ============
//definimos la variable y su valor es un ref de tipo PersonaSimpleDto[]
//cualquier cambio que se haga en la variable, se actualiza automaticamente en la vista HTML
const listaPersona = ref<PersonaSimpleDto[] | readonly any[]>()

//========== VARIABLES ESTATICAS DE VUE ============
//definimos una variable y NO le damos de valor un ref
//cualquier cambio que se haga en la variable, NO se actualizara automaticamente en la vista HTML
const tablaEncabezado: DataTableEncabezadoType<PersonaSimpleDto>[] = [
  {title: 'Nombre completo', key: 'nombreCompleto', align: 'center'},
  {title: 'CI', key: 'ci', align: 'center'},
  {title: 'Correo', key: 'correo', align: 'center'},
  {title: 'Telefono', key: 'telefono', align: 'center'},
  {title: 'Direccion', key: 'direccion', align: 'center'},
  {title: 'Operaciones', key: 'idPersona', align: 'center'}
]
//title => lo que se mostrara en su encabezado
//key => el nombre del atributo del objeto para que se muestre en la fila
//align => la alineacion de la celda

//========== CICLO DE VIDA DEL COMPONENTE ============
//Se ejecutara la funcion onMounted cuando se cargue el componente HTML
onMounted(async () => {
  const response = await axiosService.get<PersonaSimpleDto[]>('/api/persona'); //<-- peticion AJAX a la API REST
  listaPersona.value = response.data.map(persona => {
    return {
      ...persona,
      nombreCompleto: `${persona?.nombre} ${persona?.paterno} ${persona?.materno}`
    }
  });
})

const atributo = ref<string>('');
</script>

<template>
  <base-breadcrumb></base-breadcrumb>
  <v-row>
    <v-col cols="12" md="12">
      <usic-card-base title="Lista de personas">


        <v-text-field v-model="atributo" label="Nombre"></v-text-field>
        <v-data-table :headers="tablaEncabezado"
                      :items="listaPersona"
                      class="bordered-table"
                      hover></v-data-table>
      </usic-card-base>

      <usic-card-base title="Formulario de persona">
        <v-row>
          <v-col></v-col>
        </v-row>
      </usic-card-base>
    </v-col>
  </v-row>
</template>

<style lang="scss">

</style>