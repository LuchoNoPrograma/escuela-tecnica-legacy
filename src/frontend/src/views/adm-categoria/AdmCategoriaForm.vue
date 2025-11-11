<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import type { CategoriaDto } from '@/model/entity';
import axiosService from "@/service/axiosService";
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import { ref } from 'vue';
import { PencilIcon } from "vue-tabler-icons";
import {
  alertaCargando,
  alertaConfirmar,
  alertaEliminado,
  alertaModificado,
  alertaRegistrado
} from "@/service/sweetAlertService";


const listaCategoria = ref<CategoriaDto[]>([]);
const categoria = ref<CategoriaDto>({} as CategoriaDto);

const busqueda = ref('');

const modalFormulario = ref(false);

const enlaces = [
  {
    title: `Administrar Persona`,
    disabled: true,
  }
]

async function cargarLista() {

  try {
    const response = await axiosService.get<CategoriaDto[]>(`/api/categoria`);
    if (response.status !== 200) {

      return;
    }
    listaCategoria.value = response.data.map((categoria) => {
      return {
        ...categoria,
        nombreCategoria: `${categoria.nombre}`
      }
    });
  } catch (error) {

  }

}

function abrirModalFormulario() {
  categoria.value = {} as CategoriaDto;
  modalFormulario.value = true;
}

async function enviarFormulario() {
  alertaCargando();

  const dto = Object.assign({}, categoria.value);

  if (categoria.value.idCategoria == null) {
    const response = await axiosService.post(`/api/categoria/registrar`, dto);
    if (response.status !== 200) {
    }
    cargarLista();
    alertaRegistrado();
  } else {
    const response = await axiosService.post(`/api/categoria/modificar`, dto);
    if (response.status !== 200) {
    }
    cargarLista();
    alertaModificado();
  }
  categoria.value = {} as CategoriaDto;
  modalFormulario.value = false;
  cargarLista();
}

async function deshabilitar(id?: number) {
  await alertaConfirmar({ titulo: "Eliminar Registro", mensaje: '¿Esta seguro de deshabilitar este registro?', botonConfirmarTexto: "Si, Deshabilitar" });
  alertaCargando();
  const response = await axiosService.get('/api/categoria/eliminar/' + id);
  if (response.status !== 200) {
    console.log("ERRROR 200")
    return;
  }
  cargarLista();
  alertaEliminado();
}

async function abrirModalEditFormulario(id?: number) {
  categoria.value = {} as CategoriaDto;
  try {
    const response = await axiosService.get('/api/categoria/' + id);
    if (response.status !== 200) {

      return;
    }
    categoria.value = response.data;

    modalFormulario.value = true;
  } catch (e) {

  }
}

const encabezadoCeldaTabla: DataTableEncabezadoType<CategoriaDto>[] = [{
  title: 'Nombre Categoria',
  key: 'nombre',
  align: 'center'
},
{
  title: 'Operaciones',
  key: 'idCategoria',
  align: 'center'
}];
function iniciar() {

  cargarLista();
}
iniciar();

</script>
<template>
  <div>
    <BaseBreadcrumb :breadcrumbs="enlaces"></BaseBreadcrumb>
    <usic-card-base :card-actions="true" :card-title="true" title="Lista de categorias">
      <template v-slot:title>
        Lista de Categorias Registradas
      </template>
      <v-data-table :headers="encabezadoCeldaTabla" :items="listaCategoria" :items-per-page="50" :search="busqueda"
        class="border rounded-md">
        <template v-slot:top>
          <v-row class="mx-4 mt-4">
            <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify"
              label="Buscar por palabra clave">
              <template v-slot:append>
                <v-btn class="ml-6" color="success" @click="abrirModalFormulario();">
                  Registrar
                  <pencil-plus-icon stroke-width="1.5"></pencil-plus-icon>
                </v-btn>
              </template>
            </v-text-field>
          </v-row>
        </template>
        <template v-slot:item.idCategoria="{ item }">
          <v-btn class="mr-2" color="primary" icon size="small" @click="abrirModalEditFormulario(item.idCategoria)">
            <PencilIcon></PencilIcon>
            <v-tooltip activator="parent" location="top">
              Editar Registro
            </v-tooltip>
          </v-btn>
          <v-btn class="mr-2" color="error" icon size="small" @click="deshabilitar(item.idCategoria)">
            <TrashIcon></TrashIcon>
            <v-tooltip activator="parent" location="top">
              Deshabilitar Registro
            </v-tooltip>
          </v-btn>
        </template>
      </v-data-table>
    </usic-card-base>


    <!-- MODAL FORMULARIO -->
    <v-dialog v-model="modalFormulario" :persistent="true" :scrollable="true" max-width="1200">
      <v-card class="pb-6">
        <v-card-item class="bg-error pb-2">
          <div class="d-flex justify-space-between flex-nowrap align-center">
            <div class="flex-shrink-1">
              <v-card-title class="text-wrap text-h4">
                REGISTRAR CATEGORIA
              </v-card-title>
              <v-card-subtitle class="text-wrap">
                Lea detenidamente las instrucciónes.
              </v-card-subtitle>
            </div>
            <div class="ml-auto flex-shrink-0">
              <v-btn icon variant="text" @click="modalFormulario = false">
                <XIcon width="20" />
              </v-btn>
            </div>
          </div>
        </v-card-item>
        <v-card-item>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
              <v-label-required>Nombre Categoria:</v-label-required>
              <v-text-field v-model="categoria.nombre" v-uppercase counter maxlength="50" type="text" persistent-counter
                placeholder="--ESCRIBA--"></v-text-field>
            </v-col>
          </v-row>
        </v-card-item>
        <v-divider></v-divider>
        <v-card-item class="pb-2">
          <div class="d-flex justify-end pb-2">
            <v-btn append-icon="mdi-send" color="primary" @click="enviarFormulario()">
              Enviar
            </v-btn>
          </div>
        </v-card-item>
      </v-card>
    </v-dialog>

  </div>

</template>
