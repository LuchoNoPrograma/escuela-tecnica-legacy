<script setup lang="ts">
import type { CursoDto, PreinscripcionDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
//import {alertaCargando, alertaConfirmar, alertaMatriculado, alertaRechazado} from "@/service/sweetAlertService";
import {
  alertaCargando,
  alertaConfirmar,
  alertaErrorPersonalizado,
  alertaMatriculado,
  alertaRechazado
} from '@/service/sweetAlertService';
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import { useDescargarArchivo } from '@/utils/useDescargarArchivo';
import moment from "moment/moment";
import Swal from 'sweetalert2';
import { inject, ref, type Ref, watch } from 'vue';

const verModalPreinscritos = inject('verModalPreinscritos') as Ref<boolean>;
const cursoPreinscritosSeleccionado = inject('cursoPreinscritos') as Ref<CursoDto>;
const listaPreinscritos = ref<PreinscripcionDto[]>([]);
const preinscripcion = ref<PreinscripcionDto>({} as PreinscripcionDto);

const modalFormulario2 = ref(false);
function formulario2(preinscrito: PreinscripcionDto) {
  preinscripcion.value = preinscrito;
  modalFormulario2.value = true;
}

// es una variable reactiva
const emits = defineEmits(['formulario-enviado']);
const tablaEncabezado: DataTableEncabezadoType<PreinscripcionDto & { nro: number }>[] = [
  { title: '#', key: 'nro', align: 'center' },
  { title: 'Nombre Persona', key: 'persona', align: 'center' },
  { title: 'C.I.', key: 'persona.ci', align: 'center' },
  { title: 'Email', key: 'persona.correo', align: 'center' },
  { title: 'Celular', key: 'persona.telefono', align: 'center' },
  { title: 'Turno', key: 'turno.nombre', align: 'center' },
  { title: 'Nro Comprobante', key: 'nroComprobante', align: 'center' },
  { title: 'Fecha Deposito', key: 'fechaDeposito', align: 'center' },
  { title: 'Operación', key: 'idPreinscripcion', align: 'center' }

];
const formatoFecha = (fecha?: Date) => moment(fecha).format('DD/MM/YYYY');

async function listarRegistros() {
  const response = await axiosService.get<PreinscripcionDto[]>('/api/preinscripcion/' + cursoPreinscritosSeleccionado.value.idCurso);
  if (response.status !== 200) {
    return;
  }
  listaPreinscritos.value = response.data.map((preinscripcion, index) => {
    return {
      ...preinscripcion,
      nro: index + 1
    };
  });
}

// async function matricularPreinscripcion(id?: number) {
//   const confirmado = await alertaConfirmar({
//     titulo: 'Matricular Preinscripción',
//     mensaje: '¿Esta seguro de matricular esta preinscripción?',
//     botonConfirmarTexto: 'Si, Matricular'
//   });
//   if (!confirmado) return;
//   alertaCargando();
//   const response = await axiosService.post('/api/preinscripcion/' + id + '/aprobar');
//   if (response.status !== 200) {
//     console.log('ERRROR 200');
//     return;
//   }
//   emits('formulario-enviado');
//   alertaMatriculado({ titulo: '¡Matriculación Exitosa!', mensaje: 'La matriculación se ha realizado con éxito.' });
//   await listarRegistros();
// }

async function matricularPreinscripcion() {
  alertaCargando();

  const dto = Object.assign({}, preinscripcion.value);
  const response = await axiosService.post(`/api/preinscripcion/aprobar`, dto);
  if (response.status !== 200) {
    return;
  }
  if (response.data == 'continua') {
    listarRegistros();
    alertaMatriculado({ titulo: '¡Matriculación Exitosa!', mensaje: 'La matriculación se realizó con éxito.' });
  }
  preinscripcion.value = {} as PreinscripcionDto;
  modalFormulario2.value = false;
}

async function rechazarPreinscripcion(id?: number) {
  const rechazado = await alertaConfirmar({
    titulo: 'Rechazar Preinscripción',
    mensaje: '¿Esta seguro de rechazar esta preinscripción?',
    botonConfirmarTexto: 'Si, Rechazar'
  });
  if (!rechazado) return;
  alertaCargando();
  const response = await axiosService.post('/api/preinscripcion/' + id + '/rechazar');
  if (response.status !== 200) {
    console.log('ERRROR 200');
    return;
  }
  alertaRechazado({ titulo: '¡Rechazo de matriculación Exitosa!', mensaje: 'La matriculación se rechazo con éxito.' });
  listarRegistros();
}

function cerrarModal() {
  verModalPreinscritos.value = false;
  listarRegistros();
}

watch(
  () => cursoPreinscritosSeleccionado?.value.idCurso,
  (newValue, oldValue) => {
    if (newValue !== null) {
      listarRegistros();
    }
  }
);

const descargarPdf = async () => {
  await useDescargarArchivo({
    url: '/api/preinscripcion/reporte/preinscripciones-por-curso/' + cursoPreinscritosSeleccionado.value.idCurso,
    formato: '.pdf'
  });
};

async function descargarFotoComprobantePago(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/imgComprobantePago/` + id, {
      responseType: 'blob'
    });

    const contentDisposition = response.headers['content-disposition'];
    let nombreArchivo = contentDisposition ? contentDisposition.split('filename=')[1] : 'fotoComprobantePago.jpeg';
    nombreArchivo = nombreArchivo.replace(/^"(.*)"$/, '$1');

    // Cambiar el tipo MIME a 'image/jpeg'
    const blob = new Blob([response.data], { type: 'image/jpeg' });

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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar la imagen, vuelva a intentarlo'
    });
  }
  Swal.close();
}
</script>

<template>
  <v-dialog v-model="verModalPreinscritos" :persistent="true" :scrollable="true" max-width="1220"
    content-class="dialog-top">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4"> Administrar Preinscritos </v-card-title>
          </div>
          <div class="ml-auto flex-shrink-0">
            <v-btn icon variant="text" @click="cerrarModal()">
              <x-icon width="20"></x-icon>
            </v-btn>
          </div>
        </div>
      </v-card-item>
      <v-card-text>
        <v-data-table class="mt-4" :headers="tablaEncabezado" :items="listaPreinscritos">
          <template v-slot:top>
            <div class="d-flex justify-end mb-3">
              <v-btn color="error" variant="tonal" prepend-icon="mdi-download" @click="descargarPdf">Descargar
                PDF</v-btn>
            </div>
          </template>
          <template v-slot:item.persona="{ item }">
            {{ item.persona?.nombre + ' ' + item.persona?.paterno + ' ' + item.persona?.materno }}
          </template>
          <template v-slot:item.fechaDeposito="{ item }">
            {{ formatoFecha(item.fechaDeposito) }}
          </template>
          <template v-slot:item.idPreinscripcion="{ item }">
            <!-- <v-btn elevated color="success" icon size="small" class="mr-2"
                   @click="matricularPreinscripcion(item.idPreinscripcion)">
              <checklist-icon></checklist-icon>
              <v-tooltip activator="parent" location="top">
                Aceptar Preinscripción
              </v-tooltip>
            </v-btn> -->
            <v-btn elevated color="success" icon size="small" class="mr-2" @click="formulario2(item)">
              <checklist-icon></checklist-icon>
              <v-tooltip activator="parent" location="top"> Aceptar Preinscripción </v-tooltip>
            </v-btn>
            <v-btn elevated color="error" icon size="small" class="mr-2"
              @click="rechazarPreinscripcion(item.idPreinscripcion)">
              <x-icon></x-icon>
              <v-tooltip activator="parent" location="top"> Rechazar Preinscripción </v-tooltip>
            </v-btn>
            <v-btn elevated color="primary" icon size="small"
              @click="descargarFotoComprobantePago(item.idPreinscripcion)">
              <v-icon>mdi-image</v-icon>
              <v-tooltip activator="parent" location="top"> Descargar Foto de Comprobante de Pago </v-tooltip>
            </v-btn>
            <v-btn elevated color="primary" icon size="small">
              <folder-icon></folder-icon>
              <v-tooltip activator="parent" location="top"> Ver Documentos </v-tooltip>
            </v-btn>
          </template>
        </v-data-table>
      </v-card-text>
    </v-card>
  </v-dialog>

  <!-- MODAL FORMULARIO -->
  <v-dialog v-model="modalFormulario2" :persistent="true" :scrollable="true" max-width="600">
    <v-card class="pb-6">
      <v-card-item class="bg-success">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4"><v-icon>mdi-checkbox-marked-outline</v-icon> Matricular
              Preinscripción
            </v-card-title>
            <v-card-subtitle class="text-wrap">
              Esta seguro que desea matricula esta preinscripción?
            </v-card-subtitle>
          </div>
          <div class="ml-auto flex-shrink-0">
            <v-btn icon variant="text" @click="modalFormulario2 = false">
              <XIcon width="20" />
            </v-btn>
          </div>
        </div>
      </v-card-item>
      <v-card-item>
        <v-row>
          <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
            <v-label-required>Observaciones: </v-label-required>
            <v-textarea v-uppercase v-model="preinscripcion.observacion" counter type="text" persistent-counter
              placeholder="--ESCRIBA--"></v-textarea>
          </v-col>
        </v-row>
      </v-card-item>
      <v-card-item class="pb-1">
        <div class="d-flex justify-space-between pb-0">
          <v-btn append-icon="mdi-checkbox-marked-circle-outline" color="success" @click="matricularPreinscripcion()">
            Matricular </v-btn>
          <v-btn color="secondary" @click="modalFormulario2 = false"> Cancelar </v-btn>
        </div>
      </v-card-item>
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss"></style>
