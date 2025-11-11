<script setup lang="ts">
import type { ArancelDto, CursoDto, DescuentoDto, NivelAcademicoDto, PersonaSimpleDto, TutorDto } from "@/model/entity";
import axiosService from "@/service/axiosService";
import {
  alertaCargando,
  alertaConfirmar,
  alertaEliminado,
  alertaErrorPersonalizado,
  alertaModificado,
  alertaRegistrado
} from "@/service/sweetAlertService";
import type { DataTableEncabezadoType, EncabezadoTabType } from "@/types/VuetifyType";
import '@jaxtheprime/vue3-dropzone/dist/style.css';
import Swal from "sweetalert2";
import { inject, type Ref, ref, watch } from "vue";

import { obtenerFormDataConArchivos } from "@/service/formService";
//@ts-ignore
import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';

//========= AdmCursoLista =======
//inyectar variables
const ventanaActual = inject<Ref<number>>('ventanaActual');
const modalDetalles = inject<Ref<boolean>>('modalDetalles');
const curso = inject<Ref<CursoDto>>('curso');
type DropzoneFile = { id: number, file: File }
const emits = defineEmits(['formulario-enviado']);


// variables para Administrar Costos
const listaCosto = ref<ArancelDto[]>([]);
const listaDescuento = ref<DescuentoDto[]>([]);
const listaNivelAcademicoDto = ref<NivelAcademicoDto[]>([]);
const arancel = ref<ArancelDto>({} as ArancelDto);
const descuento = ref<DescuentoDto>({} as DescuentoDto);


// variables para Administrar Tutores
const listaTutor = ref<TutorDto[]>([]);
const listaPersonaDto = ref<PersonaSimpleDto[]>([]);
type TutorDtoCvPdf = TutorDto & { cvPdf: DropzoneFile[] };
type TutorDtoCvPdfNuevo = PersonaSimpleDto & { cvPdf: DropzoneFile[] };
const tutor = ref<TutorDtoCvPdf>({} as TutorDtoCvPdf);
const persona = ref<TutorDtoCvPdfNuevo>({
  cvPdf: []
} as TutorDtoCvPdfNuevo);

// variables para Administrar Plantilla para certificado
type cursoDtoPlantilla = CursoDto & { plantillaImg: DropzoneFile[] };
const cursoPlantilla = ref<cursoDtoPlantilla>({
  plantillaImg: []
} as cursoDtoPlantilla);
const cursoPlantillaTutor = ref<cursoDtoPlantilla>({} as cursoDtoPlantilla);

const imgCertificado = ref<any>();
const imgCertificadoTutor = ref<any>();





//================ Métodos del Costo dentro del Modal ================================
async function cargarListaNivelAcademico() { //estos es para listar en un select los grados académicos
  const response = await axiosService.get<NivelAcademicoDto[]>(`/api/nivel-academico`);
  if (response.status !== 200) {
    return;
  }
  console.log(response.data);
  listaNivelAcademicoDto.value = response.data;
}
async function cargarListaCosto() {
  const response = await axiosService.get<ArancelDto[]>(`/api/costo/costoCurso/${curso?.value.idCurso}`);
  console.log();
  if (response.status !== 200) {
    return;
  }
  listaCosto.value = response.data.map((costo) => {
    return {
      ...costo,
      nombreGrado: `${costo.nivelAcademicoDto?.nivel}`
    }
  });
}
async function enviarFormularioCosto() {
  alertaCargando();
  arancel.value.cursoDto = curso?.value;
  const dto = Object.assign({}, arancel.value);

  if (arancel.value.idArancel == null) {
    const response = await axiosService.post(`/api/costo/registrar`, dto);
    if (response.data === 'registrado') {
      cargarListaCosto();
      emits('formulario-enviado');
      alertaRegistrado();
    }
    if (response.status !== 200) {
      alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.statusText});
      return;
    }

  } else {
    const response = await axiosService.post(`/api/costo/modificar`, dto);
    if (response.status !== 200) {
    }
    cargarListaCosto();
    emits('formulario-enviado');
    alertaModificado();
  }
  arancel.value = {} as ArancelDto;
}

async function eliminarCosto(id?: number) {
  await alertaConfirmar({
    titulo: "Eliminar Registro",
    mensaje: '¿Esta seguro de deshabilitar este costo?',
    botonConfirmarTexto: "Si, Eliminar"
  });
  alertaCargando();
  const response = await axiosService.get('/api/costo/eliminar/' + id);
  if (response.status !== 200) {
    console.log("ERRROR 200")
    return;
  }
  emits('formulario-enviado');
  cargarListaCosto();
  alertaEliminado();
}

async function cargarEditCosto(id?: number) {
  arancel.value = {} as ArancelDto;
  try {
    const response = await axiosService.get('/api/costo/' + id);
    if (response.status !== 200) {

      return;
    }
    arancel.value = response.data;
  } catch (e) {

  }
}
const encabezadoTablaCosto: DataTableEncabezadoType<ArancelDto>[] = [
  {title: 'Grado', key: 'nombreGrado', align: 'center'},
  {title: 'Costo de Curso', key: 'arancelCurso', align: 'center'},
  {title: 'Costo de Certificado', key: 'arancelCetificado', align: 'center'},
  {title: 'Operaciones', key: 'idArancel', align: 'center'}];
//================ Fin Métodos del Costo dentro del Modal ================================

//================ Métodos del Descuento dentro del Modal ================================
async function cargarListaDescuento() {
  const response = await axiosService.get<DescuentoDto[]>(`/api/descuento/descuentoCurso/${curso?.value.idCurso}`);
  console.log();
  if (response.status !== 200) {
    return;
  }
  listaDescuento.value = response.data.map((descuento) => {
    return {
      ...descuento
    }
  });
  console.log(descuento);
}
async function enviarFormularioDescuento() {
  alertaCargando();
  descuento.value.cursoDto = curso?.value;
  const dto = Object.assign({}, descuento.value);

  if (descuento.value.idDescuento == null) {
    const response = await axiosService.post(`/api/descuento/registrar`, dto);
    if (response.data === 'registrado') {
      cargarListaDescuento();
      emits('formulario-enviado');
      alertaRegistrado();
    }
    if (response.status !== 200) {
      alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.statusText});
      return;
    }

  } else {
    const response = await axiosService.post(`/api/costo/modificar`, dto);
    if (response.status !== 200) {
    }
    cargarListaDescuento();
    emits('formulario-enviado');
    alertaModificado();
  }
  descuento.value = {} as DescuentoDto;
}

const encabezadoTablaDescuento: DataTableEncabezadoType<DescuentoDto>[] = [
  {title: 'Monto del descuento', key: 'monto', align: 'center'},
  {title: 'Descripción del descuento', key: 'descripcion', align: 'center'},
  {title: 'Operaciones', key: 'idDescuento', align: 'center'}];

//================ Fin Método para Descuento ================================

const listaEncabezadoTab: EncabezadoTabType[] = [
  {titulo: 'Aranceles', mdiIcon: 'mdi-currency-usd', ventana: 1},
  {titulo: 'Descuento', mdiIcon: 'mdi-currency-usd', ventana: 2},
  {titulo: 'Tutores', mdiIcon: 'mdi-school', ventana: 3},
  {titulo: 'Plantilla de certificado de matriculas', mdiIcon: 'mdi-file-document', ventana: 4},
  {titulo: 'Plantilla de certificado de tutor', mdiIcon: 'mdi-file-document', ventana: 5}
]
//================ Metodos para Tutores ================================
async function enviarFormularioTutorNuevo() {
  alertaCargando();
  persona.value.cursoDto = curso?.value;

  const dto = Object.assign({}, persona.value);

  const archivos = [
    {requestPart: 'filePdf', file: persona.value.cvPdf[0].file}
  ];
  const formData = obtenerFormDataConArchivos<TutorDtoCvPdfNuevo>(archivos, dto);
  const response = await axiosService.post(`/api/tutor/registrarNuevoTutor`, formData, {headers: {'Content-Type': 'multipart/form-data'}});
  if (response.data === 'registrado') {
    cargarListaTutores();
    emits('formulario-enviado');
    alertaRegistrado();
  }
  if (response.data != 'registrado') {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.data});
    return;
  }
  if (response.status !== 201) {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: 'estatus es distinto a 201'});
    return;
  }

  persona.value = {} as TutorDtoCvPdfNuevo;
}

async function enviarFormularioTutor() {
  alertaCargando();
  tutor.value.cursoDto = curso?.value;

  const dto = Object.assign({}, tutor.value);

  const archivos = [
    {requestPart: 'filePdf', file: tutor.value.cvPdf[0].file}
  ];
  const formData = obtenerFormDataConArchivos<TutorDtoCvPdf>(archivos, dto);
  const response = await axiosService.post(`/api/tutor`, formData, {headers: {'Content-Type': 'multipart/form-data'}});
  if (response.data === 'registrado') {
    cargarListaTutores();
    emits('formulario-enviado');
    alertaRegistrado();
  }
  if (response.data != 'registrado') {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.data});
    return;
  }
  if (response.status !== 200) {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: 'estatus es distinto a 200'});
    return;
  }

  persona.value = {} as TutorDtoCvPdfNuevo;
}

async function cargarListaTutores() {
  const response = await axiosService.get<TutorDto[]>(`/api/tutor/listaTutoresCurso/${curso?.value.idCurso}`);
  if (response.status !== 200) {
    return;
  }
  //listaTutor.value = response.data;
  listaTutor.value = response.data.map((tutor) => {
    return {
      ...tutor,
      nombreCompleto: `${tutor.personaDto?.nombre} ${tutor.personaDto?.paterno} ${tutor.personaDto?.materno}`,
      nivel: `${tutor.nivelAcademicoDto?.nivel}`
    }
  });
}

async function cargarListaPersonasTutores() {
  try {
    const response = await axiosService.get<PersonaSimpleDto[]>(`/api/tutor/listaPersonaTutores`);
    if (response.status !== 200) {
      return;
    }
    listaPersonaDto.value = response.data;
  } catch (error) {
  }
}

async function eliminarTutor(id?: number) {
  await alertaConfirmar({
    titulo: "Eliminar Registro",
    mensaje: '¿Esta seguro de eliminar este tutor del curso?',
    botonConfirmarTexto: "Si, Eliminar"
  });
  alertaCargando();
  const response = await axiosService.delete('/api/tutor/' + id);
  if (response.data === 'eliminado') {
    cargarListaTutores();
    emits('formulario-enviado');
    alertaEliminado();
  }
  if (response.status !== 200) {
    console.log("ERRROR 200")
    return;
  }
}

async function descargarMonografiaPDF(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get('/api/tutor/descargarCurriculumTutor/' + id, {
      responseType: 'blob',
    });

    const contentDisposition = response.headers['content-disposition'];
    let nombreArchivo = contentDisposition.split('filename=')[1];
    nombreArchivo = nombreArchivo.replace(/^"(.*)"$/, '$1')

    const blob = new Blob([response.data], {type: 'application/pdf'});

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
      mensaje: 'Error al descargar el curriculum, vuelva a intentarlo'
    });
  }
  Swal.close();
}


const encabezadoTablaTutor: DataTableEncabezadoType<TutorDto>[] = [
  {title: 'Nombre Completo', key: 'nombreCompleto', align: 'center'},
  {title: 'Nivel Académico', key: 'nivelAcademicoDto.nivel', align: 'center'},
  {title: 'Operaciones', key: 'idTutor', align: 'center'}];

//================ Metodos para Plantilla de Certificados ================================
async function enviarFormularioPlantilla() {
  alertaCargando();
  cursoPlantilla.value.idCurso = curso?.value.idCurso;
  const dto = Object.assign({}, cursoPlantilla.value);

  const archivos = [
    {requestPart: 'fileImg', file: cursoPlantilla.value.plantillaImg[0].file}
  ];
  const formData = obtenerFormDataConArchivos<cursoDtoPlantilla>(archivos, dto);
  const response = await axiosService.post(`/api/curso/registrarPlantilla`, formData, {headers: {'Content-Type': 'multipart/form-data'}});
  if (response.data === 'registrado') {
    cargarListaTutores();
    emits('formulario-enviado');
    alertaRegistrado();
  }
  if (response.data != 'registrado') {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.data});
    return;
  }
  if (response.status !== 200) {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: 'estatus es distinto a 200'});
    return;
  }

  cursoPlantilla.value = {} as cursoDtoPlantilla;
  cargarImg();
}

async function enviarFormularioPlantillaTutor() {
  alertaCargando();
  cursoPlantillaTutor.value.idCurso = curso?.value.idCurso;
  const dto = Object.assign({}, cursoPlantillaTutor.value);

  const archivos = [
    {requestPart: 'fileImg', file: cursoPlantillaTutor.value.plantillaImg[0].file}
  ];
  const formData = obtenerFormDataConArchivos<cursoDtoPlantilla>(archivos, dto);
  const response = await axiosService.post(`/api/curso/registrarPlantillaTutor`, formData, {headers: {'Content-Type': 'multipart/form-data'}});
  if (response.data === 'registrado') {
    cargarListaTutores();
    emits('formulario-enviado');
    alertaRegistrado();
  }
  if (response.data != 'registrado') {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: response.data});
    return;
  }
  if (response.status !== 200) {
    alertaErrorPersonalizado({titulo: 'Imposible Continuar', mensaje: 'estatus es distinto a 200'});
    return;
  }

  cursoPlantillaTutor.value = {} as cursoDtoPlantilla;
  cargarImg();
}

async function cargarImg() {
  const response = await axiosService.get('/api/curso/imgPlantillaCertificado/' + curso?.value.idCurso, {responseType: 'blob'});
  imgCertificado.value = URL.createObjectURL(response.data);
  const response2 = await axiosService.get('/api/curso/imgPlantillaCertificadoTutor/' + curso?.value.idCurso, {responseType: 'blob'});
  imgCertificadoTutor.value = URL.createObjectURL(response2.data);
}

// =========== Validaciones ==============
function validacionTexto(texto: string) {
  if (texto == '') return true

  return 'Tiene que insertar un texto.'
}


function cargarComponentes() {
  cargarListaCosto();
  cargarListaNivelAcademico();
  cargarListaTutores();
  cargarListaPersonasTutores();
  cargarImg();
  cargarListaDescuento();
}

watch(() => curso?.value.idCurso, (newValue, oldValue) => {
  if (newValue !== null) {
    cargarComponentes();
  }
});
</script>

<template>
  <v-dialog v-model="modalDetalles" :persistent="true" :scrollable="true" max-width="1020" content-class="dialog-top">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2 mb-4">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4">
              {{ curso?.nombreCurso }}
            </v-card-title>
          </div>
          <div class="ml-auto flex-shrink-0">
            <v-btn icon variant="text" @click="modalDetalles = false">
              <x-icon width="20"></x-icon>
            </v-btn>
          </div>
        </div>
      </v-card-item>
      <v-card-text>
        <v-tabs v-model="ventanaActual" align-tabs="center" slider-color="primary" stacked>
          <v-tab :value="encabezadoTab.ventana" :key="index"
                 v-for="(encabezadoTab, index) in listaEncabezadoTab" color="primary">
            <v-icon :icon="encabezadoTab.mdiIcon"></v-icon>
            {{ encabezadoTab.titulo }}
          </v-tab>
        </v-tabs>

        <v-tabs-window v-model="ventanaActual" class="pt-4">
          <v-tabs-window-item :value="1">
            <v-row>
              <v-col cols="12">
                <div class="text-h3">
                  Registrar arancel del curso
                </div>
                <hr>
              </v-col>
            </v-row>
            <v-row>
              <v-col cols="6">
                <v-text-field v-model="arancel.arancelCurso"
                              label="Monto del arancel "></v-text-field>
              </v-col>
              <v-col cols="6">
                <v-text-field v-model="arancel.arancelCetificado"
                              label="Monto del arancel del certificado"></v-text-field>
              </v-col>
              <v-col cols="12">
                <v-autocomplete v-model="arancel.nivelAcademicoDto" :items="listaNivelAcademicoDto"
                                :item-title="(item: NivelAcademicoDto) => `${item.nivel}`"
                                placeholder="Seleccione el grado académico al que se le aplicara el arancel" label="Nivel académicos"
                                return-object>
                </v-autocomplete>
              </v-col>
              <v-col cols="12">
                <div class="d-flex justify-end pb-2">
                  <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioCosto()">
                    Enviar
                  </v-btn>
                </div>
              </v-col>
            </v-row>
            <v-row>
              <v-col cols="12">
                <div class="text-h3">
                  Aranceles del curso
                </div>
              </v-col>
              <v-data-table :headers="encabezadoTablaCosto" :items="listaCosto" :items-per-page="50"
                            class="border rounded-md" color="primary" density="compact" hover>
                <template v-slot:item.idArancel="{ item }">
                  <v-btn class="mr-2" color="primary" icon size="small"
                         @click="cargarEditCosto(item.idArancel)">
                    <PencilIcon></PencilIcon>
                    <v-tooltip activator="parent" location="top">
                      Editar Costo
                    </v-tooltip>
                  </v-btn>
                  <v-btn class="mr-2" color="error" icon size="small"
                         @click="eliminarCosto(item.idArancel)">
                    <TrashIcon></TrashIcon>
                    <v-tooltip activator="parent" location="top">
                      ELiminar Costo
                    </v-tooltip>
                  </v-btn>
                </template>
              </v-data-table>
            </v-row>
          </v-tabs-window-item>
          <v-tabs-window-item :value="2">
            <v-row>
              <v-col cols="12">
                <div class="text-h3">
                  Registrar descuento del curso
                </div>
                <hr>
              </v-col>
            </v-row>
            <v-row>
              <v-col cols="6">
                <v-text-field v-model="descuento.monto"
                              label="Valor del descuento"></v-text-field>
              </v-col>
              <v-col cols="6">
                <v-text-field v-model="descuento.descripcion"
                              label="Descripción del descuento"></v-text-field>
              </v-col>
              <v-col cols="12">
                <div class="d-flex justify-end pb-2">
                  <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioDescuento">
                    Enviar
                  </v-btn>
                </div>
              </v-col>
            </v-row>
            <v-row>
              <v-col cols="12">
                <div class="text-h3">
                  Descuentos del curso
                </div>
              </v-col>
              <v-data-table :headers="encabezadoTablaDescuento" :items="listaDescuento" :items-per-page="50"
                            class="border rounded-md" color="primary" density="compact" hover>
                <template v-slot:item.idDescuento="{ item }">
                  <v-btn class="mr-2" color="primary" icon size="small"
                         @click="cargarEditCosto(item.idDescuento)">
                    <PencilIcon></PencilIcon>
                    <v-tooltip activator="parent" location="top">
                      Editar Costo
                    </v-tooltip>
                  </v-btn>
                  <v-btn class="mr-2" color="error" icon size="small"
                         @click="eliminarCosto(item.idDescuento)">
                    <TrashIcon></TrashIcon>
                    <v-tooltip activator="parent" location="top">
                      ELiminar Costo
                    </v-tooltip>
                  </v-btn>
                </template>
              </v-data-table>
            </v-row>
          </v-tabs-window-item>
          <v-tabs-window-item :value="3">
            <v-row>
              <v-col cols="12">
                <div class="text-h4">
                  Seleccione un Tutor para el curso
                </div>
                <hr>
              </v-col>
            </v-row>
            <v-row>
              <v-col cols="6">
                <v-autocomplete v-model="tutor.nivelAcademicoDto" :items="listaNivelAcademicoDto"
                                :item-title="(item: NivelAcademicoDto) => `${item.nivel}`"
                                placeholder="Debe seleccionar un grado académico" label="Grado académico"
                                return-object>
                </v-autocomplete>
              </v-col>
              <v-col cols="6">
                <v-autocomplete v-model="tutor.personaDto" :items="listaPersonaDto"
                                :item-title="(item: PersonaSimpleDto) => `${item.nombre} ${item.paterno} ${item.materno} - ${item.ci}`"
                                placeholder="Debe seleccionar un Tutor Registrado" label="Tutores Registrados"
                                return-object>
                </v-autocomplete>
              </v-col>
              <v-row>
                <v-col cols="12" lg="12" md="6" sm="6" xs="12">
                  <vue3-dropzone v-model="tutor.cvPdf" height="200px" v-ripple
                                 :showSelectButton="false" :accept="['application/pdf']" class="hoverDrop">
                    <template v-slot:placeholder-img>
                      <v-icon icon="mdi-file-pdf-box" :size="60" color="muted"></v-icon>
                    </template>
                    <template v-slot:title>
                      <div class="text-center mb-4">
                        Has clic aquí o arrastra y suelta el Curriculum Vitae del tutor en PDF
                      </div>
                    </template>
                    <template v-slot:description>
                      <p class="mt-4 text-muted text-center fs-5">
                        El archivo no debe superar los 10MB
                      </p>
                    </template>
                  </vue3-dropzone>
                </v-col>
              </v-row>
              <v-col cols="12">
                <div class="d-flex justify-end pb-2">
                  <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioTutor()">
                    Enviar
                  </v-btn>
                </div>
              </v-col>
            </v-row>
            <v-row>
              <v-divider></v-divider>
              <v-expansion-panels>
                <v-expansion-panel>
                  <v-expansion-panel-title>
                    <template v-slot:default="{ expanded }">
                      <v-row no-gutters class="d-flex align-content-lg-space-between">
                        <v-col cols="12" class="d-flex align-center">
                          <UsersPlusIcon class="mr-2"></UsersPlusIcon>
                          <span class="text-h4">Registrar un nuevo Tutor</span>
                        </v-col>
                        <span>Haga clic Aquí</span>
                      </v-row>
                    </template>
                  </v-expansion-panel-title>
                  <v-expansion-panel-text>
                    <v-row>
                      <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
                        <v-text-field label="Cedula de Identidad" v-model="persona.ci"
                                      v-uppercase counter maxlength="50" type="number" persistent-counter
                                      placeholder="--Introduzca el carnet de identidad--"></v-text-field>
                      </v-col>
                      <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
                        <v-text-field label="Nombres:" v-model="persona.nombre" v-uppercase
                                      counter maxlength="150" persistent-counter
                                      placeholder="--Introduzca nombre--"></v-text-field>
                      </v-col>
                    </v-row>
                    <v-row>
                      <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-text-field label="Apellido Paterno:" v-model="persona.paterno"
                                      v-uppercase counter maxlength="150" persistent-counter
                                      placeholder="--Introduzca el apellido paterno--"></v-text-field>
                      </v-col>
                      <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-text-field label="Apellido Materno:" v-model="persona.materno"
                                      v-uppercase counter maxlength="150" persistent-counter
                                      placeholder="--Introduzca el apellido materno--"></v-text-field>
                      </v-col>
                    </v-row>
                    <v-row>
                      <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-text-field label="Teléfono:" v-model="persona.telefono" v-uppercase
                                      counter maxlength="50" type="number" persistent-counter
                                      placeholder="--Introduzca el numero de contacto--"></v-text-field>
                      </v-col>
                      <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-text-field label="Correo:" v-model="persona.correo"
                                      counter maxlength="150" type="email" persistent-counter
                                      placeholder="--Introduzca el correo email vigente--"></v-text-field>
                      </v-col>
                    </v-row>
                    <v-row>
                      <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-textarea label="Dirección:" v-model="persona.direccion"
                                    counter maxlength="250" persistent-counter
                                    placeholder="--Introduzca la dirección de domicilio--"></v-textarea>
                      </v-col>
                      <v-col cols="6">
                        <v-autocomplete v-model="persona.nivelAcademicoDto"
                                        :items="listaNivelAcademicoDto"
                                        :item-title="(item: NivelAcademicoDto) => `${item.nivel}`"
                                        placeholder="Debe seleccionar un grado académico"
                                        label="Grados académicos" return-object>
                        </v-autocomplete>
                      </v-col>
                    </v-row>
                    <v-row>
                      <v-col cols="12" lg="12" md="6" sm="6" xs="12">
                        <vue3-dropzone v-model="persona.cvPdf" height="200px" v-ripple
                                       :showSelectButton="false" :accept="['application/pdf']"
                                       class="hoverDrop">
                          <template v-slot:placeholder-img>
                            <v-icon icon="mdi-file-pdf-box" :size="60"
                                    color="muted"></v-icon>
                          </template>
                          <template v-slot:title>
                            <div class="text-center mb-4">
                              Has clic aquí o arrastra y suelta el Curriculum Vitae del
                              tutor en PDF
                            </div>
                          </template>
                          <template v-slot:description>
                            <p class="mt-4 text-muted text-center fs-5">
                              El archivo no debe superar los 10MB
                            </p>
                          </template>
                        </vue3-dropzone>
                      </v-col>
                    </v-row>
                    <v-col cols="12">
                      <div class="d-flex justify-end pb-2">
                        <v-btn append-icon="mdi-send" color="primary"
                               @click="enviarFormularioTutorNuevo()">
                          Enviar
                        </v-btn>
                      </div>
                    </v-col>
                  </v-expansion-panel-text>
                </v-expansion-panel>
              </v-expansion-panels>
            </v-row>
            <v-row>
              <v-col cols="12">
                <div class="text-h3">
                  Tutores
                </div>
              </v-col>
              <v-data-table :headers="encabezadoTablaTutor" :items="listaTutor" :items-per-page="50"
                            class="border rounded-md" color="primary" density="compact" hover>
                <template v-slot:item.idTutor="{ item }">
                  <v-btn class="mr-2" color="primary" icon size="small"
                         @click="descargarMonografiaPDF(item.idTutor)">
                    <FileIcon></FileIcon>
                    <v-tooltip activator="parent" location="top">
                      Curriculum Vitae
                    </v-tooltip>
                  </v-btn>
                  <v-btn class="mr-2" color="error" icon size="small"
                         @click="eliminarTutor(item.idTutor)">
                    <TrashIcon></TrashIcon>
                    <v-tooltip activator="parent" location="top">
                      Eliminar Tutor
                    </v-tooltip>
                  </v-btn>
                </template>
              </v-data-table>
            </v-row>
          </v-tabs-window-item>
          <v-tabs-window-item :value="4">
            <v-row>
              <v-col cols="12">
                <div class="text-h4">
                  Subir plantilla para certificado de matricula
                </div>
                <hr>
              </v-col>
            </v-row>
            <label for="">La plantilla tiene que ser en formato de imagen¡</label>
            <v-row>
              <v-col cols="12" lg="12" md="6" sm="6" xs="12">
                <vue3-dropzone v-model="cursoPlantilla.plantillaImg" height="200px" v-ripple
                               :showSelectButton="false"
                               :accept="['image/jpeg', 'image/png', 'image/gif', 'image/webp']" class="hoverDrop">
                  <template v-slot:title>
                    <div class="text-center mb-4">
                      Has clic aquí o arrastra y suelta la plantilla para el certificado en IMG
                    </div>
                  </template>
                  <template v-slot:description>
                    <p class="mt-4 text-muted text-center fs-5">
                      El archivo no debe superar los 10MB
                    </p>
                  </template>
                </vue3-dropzone>
              </v-col>
            </v-row>
            <v-col cols="12">
              <div class="d-flex justify-end pb-2">
                <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioPlantilla()">
                  Enviar
                </v-btn>
              </div>
            </v-col>
            <v-row>
              <v-col cols="12">
                <div class="text-h4 text-center">
                  Plantilla para certificado de aurso actual
                </div>
              </v-col>
            </v-row>
            <v-row>
              <v-img class="mx-auto" height="300" max-width="500" :src="`${imgCertificado}`">
                <template v-slot:error>
                  <v-img class="mx-auto" height="300" max-width="500"
                         src="../../assets/images/No-Image-Placeholder.svg"></v-img>
                </template>
              </v-img>
            </v-row>
          </v-tabs-window-item>
          <v-tabs-window-item :value="5">
            <v-row>
              <v-col cols="12">
                <div class="text-h4">
                  Subir plantilla para certificado de tutor
                </div>
                <hr>
              </v-col>
            </v-row>
            <label for="">!La plantilla tiene que ser en formato de imagen¡</label>
            <v-row>
              <v-col cols="12" lg="12" md="6" sm="6" xs="12">
                <vue3-dropzone v-model="cursoPlantillaTutor.plantillaImg" height="200px" v-ripple
                               :showSelectButton="false"
                               :accept="['image/jpeg', 'image/png', 'image/gif', 'image/webp']" class="hoverDrop">
                  <template v-slot:title>
                    <div class="text-center mb-4">
                      Has clic aquí o arrastra y suelta la plantilla para el certificado en IMG
                    </div>
                  </template>
                  <template v-slot:description>
                    <p class="mt-4 text-muted text-center fs-5">
                      El archivo no debe superar los 10MB
                    </p>
                  </template>
                </vue3-dropzone>
              </v-col>
            </v-row>
            <v-col cols="12">
              <div class="d-flex justify-end pb-2">
                <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioPlantillaTutor()">
                  Enviar
                </v-btn>
              </div>
            </v-col>
            <v-row>
              <v-col cols="12">
                <div class="text-h4 text-center">
                  Plantilla para certificado de aurso actual
                </div>
              </v-col>
            </v-row>
            <v-row>
              <v-img class="mx-auto" height="300" max-width="500" :src="`${imgCertificadoTutor}`">
                <template v-slot:error>
                  <v-img class="mx-auto" height="300" max-width="500"
                         src="https://upload.wikimedia.org/wikipedia/commons/6/65/No-Image-Placeholder.svg"></v-img>
                </template>
              </v-img>
            </v-row>
          </v-tabs-window-item>
        </v-tabs-window>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss">
.hoverDrop:hover {
  cursor: pointer;
  background-color: rgb(226, 226, 226);
}
</style>