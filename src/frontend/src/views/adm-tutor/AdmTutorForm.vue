<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';

import type { PersonaSimpleDto, TutorDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import Swal from "sweetalert2";
import { ref, shallowRef } from 'vue';
import { FileAnalyticsIcon, PencilIcon } from 'vue-tabler-icons';

import {
    alertaCargando,
    alertaConfirmar,
    alertaEliminado,
    alertaErrorPersonalizado,
    alertaModificado,
    alertaRegistrado
} from '@/service/sweetAlertService';

const listaPersona = ref<PersonaSimpleDto[]>([]);

const listaTutor = ref<TutorDto[]>([]);
const tutor = ref<TutorDto>({} as TutorDto);

const busqueda = ref('');

const modalFormulario = ref(false);

const page = ref({ title: 'Administrar Tutor' });
const breadcrumbs = shallowRef([
  {
    title: `Administrar Tutor`,
    disabled: true
  }
]);

async function cargarLista() {
  try {
    const response = await axiosService.get<TutorDto[]>(`/api/tutor/listaTutores`);
    if (response.status !== 200) {
      return;
    }
    listaTutor.value = response.data.map((tutor) => {
      return {
        ...tutor,
        nombreCompleto: `${tutor.personaDto?.nombre} ${tutor.personaDto?.paterno} ${tutor.personaDto?.materno}`
      };
    });
    for (const persona of listaPersona.value) {
      console.log(persona);
    }
  } catch (error) { }
}

function abrirModalFormulario() {
  tutor.value = {} as TutorDto;
  modalFormulario.value = true;
}

async function enviarFormulario() {
  alertaCargando();

  const dto = Object.assign({}, tutor.value);

  if (tutor.value.idTutor == null) {
    const response = await axiosService.post(`/api/tutor/registrar`, dto);
    if (response.status !== 200) {
      return;
    }
    if (response.data == 'Ya existe un registro de Tutor con este nombre') {
      alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: response.data });
      return;
    }
    if (response.data == 'continua') {
      cargarLista();
      alertaRegistrado();
    }
  } else {
    const response = await axiosService.post(`/api/tutor/modificar`, dto);
    if (response.status !== 200) {
    }
    cargarLista();
    alertaModificado();
  }
  tutor.value = {} as TutorDto;
  modalFormulario.value = false;
}

async function deshabilitar(id?: number) {
  await alertaConfirmar({
    titulo: 'Eliminar Registro',
    mensaje: '¿Esta seguro de deshabilitar este registro?',
    botonConfirmarTexto: 'Si, Deshabilitar'
  });
  alertaCargando();
  const response = await axiosService.get('/api/tutor/eliminar/' + id);
  if (response.status !== 200) {
    console.log('ERRROR 200');
    return;
  }
  cargarLista();
  alertaEliminado();
}

async function abrirModalEditFormulario(id?: number) {
  tutor.value = {} as TutorDto;
  try {
    const response = await axiosService.get('/api/tutor/' + id);
    if (response.status !== 200) {
      return;
    }
    tutor.value = response.data;

    modalFormulario.value = true;
  } catch (e) { }
}
async function descargarMonografiaPDF(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get('/api/tutor/descargarCurriculumTutor/' + id, {
      responseType: 'blob'
    });

    const contentDisposition = response.headers['content-disposition'];
    let nombreArchivo = contentDisposition.split('filename=')[1];
    nombreArchivo = nombreArchivo.replace(/^"(.*)"$/, '$1');

    const blob = new Blob([response.data], { type: 'application/pdf' });

    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;

    link.setAttribute('download', nombreArchivo);

    link.style.display = 'none';
    document.body.appendChild(link);

    link.click();
    document.body.removeChild(link);

    window.URL.revokeObjectURL(url);
  } catch (error) {
    await alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: 'Error al descargar la monografía, vuelva a intentarlo' });
  }
  Swal.close();
}

const encabezadoCeldaTabla: DataTableEncabezadoType<TutorDto>[] = [
  {
    title: 'Nombre Completo',
    key: 'nombreCompleto',
    align: 'center'
  },
  {
    title: 'CI',
    key: 'personaDto.ci',
    align: 'center'
  },
  {
    title: 'Correo',
    key: 'personaDto.correo',
    align: 'center'
  },
  {
    title: 'Telefono',
    key: 'personaDto.telefono',
    align: 'center'
  },
  {
    title: 'Direccion',
    key: 'personaDto.direccion',
    align: 'center'
  },
  {
    title: 'Grado Académico',
    key: 'nivelAcademicoDto.nivel',
    align: 'center'
  }
  // {
  //   title: 'Curriculum Vitae',
  //   key: 'idTutor',
  //   align: 'center'
  // },
  // {
  //   title: 'Operaciones',
  //   key: 'personaDto.idPersona',
  //   align: 'center'
  // }
];
function iniciar() {
  cargarLista();
}
iniciar();
</script>

<template>
  <BaseBreadcrumb :title="page.title" :breadcrumbs="breadcrumbs"></BaseBreadcrumb>
  <usic-card-base :card-actions="true" :card-title="true" title="Lista de Tutores Registrados">
    <template v-slot:title> Lista de Tutores Registrados </template>

    <v-data-table :headers="encabezadoCeldaTabla" :items="listaTutor" :items-per-page="50" :search="busqueda"
      class="border rounded-md">
      <template v-slot:top>
        <v-row class="mx-4 mt-4">
          <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify"
            label="Buscar por palabra clave">
          </v-text-field>
        </v-row>
      </template>
      <!-- <template v-slot:item.idTutor="{ item }">
        <v-btn class="mr-2" color="primary" icon size="small" @click="abrirModalEditFormulario(item.idTutor)">
          <FileAnalyticsIcon></FileAnalyticsIcon>
          <v-tooltip activator="parent" location="top"> Descargar Curriculo </v-tooltip>
        </v-btn>
      </template>
      <template v-slot:item.personaDto.idPersona="{ item }">
        <v-btn class="mr-2" color="primary" icon size="small" @click="abrirModalEditFormulario(item.idTutor)">
          <PencilIcon></PencilIcon>
          <v-tooltip activator="parent" location="top"> Editar Registro </v-tooltip>
        </v-btn>
      </template> -->
    </v-data-table>
  </usic-card-base>

  <!-- MODAL FORMULARIO -->
  <v-dialog v-model="modalFormulario" :persistent="true" :scrollable="true" max-width="1200">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4"> REGISTRAR TUTORES </v-card-title>
            <v-card-subtitle class="text-wrap"> Lea detenidamente las instrucciónes. </v-card-subtitle>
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
            <v-label-required>CV: </v-label-required>
            <v-text-field v-model="tutor.cv" v-uppercase counter maxlength="50" type="text" persistent-counter
              placeholder="--ESCRIBA--"></v-text-field>
          </v-col>
          <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
            <v-label-required>Certificado: </v-label-required>
            <v-text-field v-model="tutor.certificado" v-uppercase counter maxlength="150" persistent-counter
              placeholder="--ESCRIBA--"></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
            <v-label-required>Digital: </v-label-required>
            <v-text-field v-model="tutor.digital" v-uppercase counter maxlength="150" persistent-counter
              placeholder="--ESCRIBA--"></v-text-field>
          </v-col>
          <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
            <v-label-required>Plantilla: </v-label-required>
            <v-text-field v-model="tutor.plantilla" v-uppercase counter maxlength="150" persistent-counter
              placeholder="--ESCRIBA--"></v-text-field>
          </v-col>
        </v-row>
      </v-card-item>
      <v-divider></v-divider>
      <v-card-item class="pb-2">
        <div class="d-flex justify-end pb-2">
          <v-btn append-icon="mdi-send" color="primary" @click="enviarFormulario()"> Enviar </v-btn>
        </div>
      </v-card-item>
    </v-card>
  </v-dialog>
</template>
