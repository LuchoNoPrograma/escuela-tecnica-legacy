<script setup lang="ts">
import UsicCardBase from "@/components/shared/UsicCardBase.vue";
import {onMounted, ref} from "vue";
import type {RolDto} from "@/model/entity";
import type {DataTableEncabezadoType} from "@/types/VuetifyType";
import axiosService from "@/service/axiosService";
import BaseBreadcrumb from "@/components/shared/BaseBreadcrumb.vue";
import {PencilIcon} from "vue-tabler-icons";
import {
  alertaCargando,
  alertaConfirmar,
  alertaEliminado,
  alertaModificado,
  alertaRegistrado
} from "@/service/sweetAlertService";
import Swal from "sweetalert2";

// es una variable reactiva
const listaRol = ref<RolDto[]>([])

const tablaEncabezado: DataTableEncabezadoType<RolDto>[] = [
  {title: 'Nombre Rol', key: 'nombre', align: 'center'},
  {title: 'Operación', key: 'idRol', align: 'center'}
]

const busqueda = ref<string>('');
const modalFormulario = ref(false);
const rol = ref<RolDto>({} as RolDto);

async function listarRegistros() {
  const response = await axiosService.get<RolDto[]>("api/rol")
  if (response.status !== 200) {
    alertaEliminado();
    return;
  }
  listaRol.value = await response.data;
}

async function deshabilitar(id?: number) {
  const confirmado = await alertaConfirmar({
    titulo: "Eliminar Registro",
    mensaje: '¿Esta seguro de deshabilitar este registro?',
    botonConfirmarTexto: "Si, Deshabilitar"
  });

  if(!confirmado) return;
  alertaCargando();
  const response = await axiosService.delete('/api/rol/' + id);
  if (response.status !== 200) {
    return;
  }
  Swal.close();
  listarRegistros();
  alertaEliminado();
}

function abrirModalFormulario() {
  rol.value = {} as RolDto
  modalFormulario.value = true;
}

async function enviarFormulario() {
  alertaCargando();

  const dto = Object.assign({}, rol.value);
  if (dto.idRol == null) {
    const response = await axiosService.post(`/api/rol`, dto);
    if (response.status !== 200) {
      return
    }
    listarRegistros();
    alertaRegistrado();
  } else {
    const response = await axiosService.put<RolDto>(`/api/rol/${dto.idRol}`, dto);
    if (response.status !== 200) {
      return
    }
    listarRegistros();
    alertaModificado();
  }
  rol.value = {} as RolDto;
  modalFormulario.value = false;
}


async function abrirModalEditFormulario(item: RolDto) {
  modalFormulario.value = true;
  rol.value = Object.assign({}, item);
}

listarRegistros();
</script>

<template>
  <base-breadcrumb></base-breadcrumb>
  <v-row>
    <v-col cols="12" md="12">
      <usic-card-base title="Lista de Roles">
        <template v-slot:default>
          <v-data-table :headers="tablaEncabezado"
                        :items="listaRol"
                        :search="busqueda"
                        class="bordered-table"
                        hover>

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


            <template v-slot:item.idRol="{ item }">
              <v-btn class="mr-2" color="primary" icon size="small"
                     @click="abrirModalEditFormulario(item)">
                <PencilIcon></PencilIcon>
                <v-tooltip activator="parent" location="top">
                  Editar Registro
                </v-tooltip>
              </v-btn>
              <v-btn class="mr-2" color="error" icon size="small" @click="deshabilitar(item.idRol)">
                <TrashIcon></TrashIcon>
                <v-tooltip activator="parent" location="top">
                  Deshabilitar Registro
                </v-tooltip>
              </v-btn>
            </template>
          </v-data-table>
        </template>
      </usic-card-base>

      <!-- MODAL FORMULARIO -->
      <v-dialog v-model="modalFormulario" :persistent="true" :scrollable="true" max-width="1200">
        <v-card class="pb-6">

          <v-card-item class="bg-error pb-2">
            <div class="d-flex justify-space-between flex-nowrap align-center">

              <div class="flex-shrink-1">
                <v-card-title class="text-wrap text-h4">
                  REGISTRAR ROL
                </v-card-title>
                <v-card-subtitle class="text-wrap">
                  Lea detenidamente las instrucciónes.
                </v-card-subtitle>
              </div>

              <div class="ml-auto flex-shrink-0">
                <v-btn icon variant="text" @click="modalFormulario = false">
                  <XIcon width="20"/>
                </v-btn>
              </div>
            </div>
          </v-card-item>

          <v-card-item>
            <v-row class="mt-2">
              <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
                <v-text-field v-model="rol.nombre" counter maxlength="50" type="text" label="Nombre Rol:"
                              persistent-counter></v-text-field>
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
    </v-col>
  </v-row>
</template>

<style scoped lang="scss">

</style>