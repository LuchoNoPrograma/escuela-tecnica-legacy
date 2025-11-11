<script setup lang="ts">
//@ts-ignore
import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';
import '@jaxtheprime/vue3-dropzone/dist/style.css';

import type { CategoriaDto, CursoDto, TurnoDto, UnidadDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import { obtenerFormDataConArchivos } from '@/service/formService';
import { alertaCargando, alertaErrorConMensaje, alertaModificado, alertaRegistrado } from '@/service/sweetAlertService';
import type { EncabezadoTabType } from '@/types/VuetifyType';
import { isUndefined } from 'lodash';
import moment from 'moment/moment';
import { inject, onMounted, type Ref, ref, watch } from 'vue';
import { VDateInput } from 'vuetify/labs/VDateInput';

type DropzoneFile = { id: number; file: File };
type CursoDtoConImgYPdf = CursoDto & { aficheImg: DropzoneFile[]; afichePdf: DropzoneFile[] };

const formatoFecha = (fecha?: Date) => moment(fecha).format('DD/MM/YYYY');
//=========== INYECTAR VARIABLES ============
const modalFormulario = inject('modalFormulario') as Ref<boolean>;
const curso = inject('curso') as Ref<CursoDtoConImgYPdf>;

const emits = defineEmits(['formulario-enviado']);
//============ VARIABLES REACTIVAS ============
const listaUnidad = ref<UnidadDto[]>([]);
const listaCategoria = ref<CategoriaDto[]>([]);
const listaModalidad = ref<CategoriaDto[]>([]);
const listaTurno = ref<TurnoDto[]>([]);
const listaNivel = ref<CategoriaDto[]>([]);
const aficheActual = ref<any>();
const fichaTecActual = ref<any>();
const ventanaActual = ref<number>(1);
const btnSubmit = ref<boolean>();
btnSubmit.value = true;

function requiredRule(value?: any) {
  return !!value || 'Este campo es obligatorio.';
}

//============ METODOS ============
async function cargarListas() {
  const response = await axiosService.get('/api/unidad');
  if (response.status !== 200) {
    return;
  }
  listaUnidad.value = response.data;
  const response2 = await axiosService.get('/api/categoria');
  if (response2.status !== 200) {
    return;
  }
  listaCategoria.value = response2.data;
  const response3 = await axiosService.get('/api/modalidad');
  if (response3.status !== 200) {
    return;
  }
  listaModalidad.value = response3.data;
  const response4 = await axiosService.get('/api/nivel');
  if (response4.status !== 200) {
    return;
  }
  const response5 = await axiosService.get('/api/turno');
  if (response5.status !== 200) {
    return;
  }
  listaTurno.value = response5.data;

  listaNivel.value = response4.data;
}

async function enviarFormulario() {
  alertaCargando();
  const dto = Object.assign({}, curso.value);
  const archivos = [
    { requestPart: 'fileImg', file: curso.value.aficheImg[0].file },
    { requestPart: 'filePdf', file: curso.value.afichePdf[0].file }
  ];
  const formData = obtenerFormDataConArchivos<CursoDtoConImgYPdf>(archivos, dto);
  if (curso.value.idCurso == null) {
    /*await simularPeticion(2000);*/
    const response = await axiosService.post('/api/curso', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
    if (response.status !== 201) {
      alertaErrorConMensaje('Error al registrar el curso.');
      return;
    }
    cargarListas();
    emits('formulario-enviado');
    alertaRegistrado();
  } else {
    const response = await axiosService.post('/api/curso/modificar', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
    if (response.status !== 201) {
      alertaErrorConMensaje('Error al registrar el curso.');
      return;
    }
    cargarListas();
    emits('formulario-enviado');
    alertaModificado();
  }

  modalFormulario.value = false;
  //@ts-ignore
  curso.value = {};
}

async function cargarImagenAfiche() {
  try {
    const response = await axiosService.get(`/api/curso/imgAficheCurso/${curso.value.idCurso}`, {
      responseType: 'blob' // Esto indica a Axios que esperamos una respuesta de tipo blob (imagen)
    });
    const blob = new Blob([response.data], { type: 'image/jpeg' }); // Crea un Blob de la imagen
    const file = new File([blob], 'sin_archivo_cargado.sin'); // Convierte el Blob a un archivo File
    //const dropzoneFile = { id: 1, file };
    curso.value.aficheImg = [{ id: 0, file: file }]; // Asigna la imagen al modelo curso.aficheImg

    const response2 = await axiosService.get(`/api/curso/imgPlantillaCertificadoTutor/${curso.value.idCurso}`, {
      responseType: 'blob' // Esto indica a Axios que esperamos una respuesta de tipo blob (imagen)
    });
    const blob2 = new Blob([response2.data], { type: 'application/pdf' }); // Crea un Blob de la imagen
    const file2 = new File([blob2], 'sin_archivo_cargado.sin'); // Convierte el Blob a un archivo File
    curso.value.afichePdf = [{ id: 0, file: file2 }]; // Asigna la imagen al modelo curso.aficheImg
  } catch (error) {
    console.error('Error al cargar la imagen del afiche:', error);
  }
}

async function cargarImg() {
  const response = await axiosService.get('/api/curso/imgAficheCurso/' + curso?.value.idCurso, { responseType: 'blob' });
  aficheActual.value = URL.createObjectURL(response.data);
  const response2 = await axiosService.get('/api/curso/pdfFichaTecnica/' + curso?.value.idCurso, { responseType: 'blob' });
  fichaTecActual.value = URL.createObjectURL(response2.data);
}

const listaEncabezadoTab: EncabezadoTabType[] = [
  { titulo: 'Afiche Actual', mdiIcon: 'mdi-currency-usd', ventana: 1 },
  { titulo: 'Ficha Técnica Actual', mdiIcon: 'mdi-school', ventana: 2 }
];

cargarListas();

//============ COMPONENTE ANTES DE SER MONTADO AL DOM ============
onMounted(() => {});

watch(
  () => curso?.value.idCurso,
  (newValue, oldValue) => {
    if (newValue !== null) {
      cargarImagenAfiche();
      cargarImg();
      //formatoFecha(curso.fechaLimitePreinscripcion);
      //curso.value.fechaLimitePreinscripcion = formatoFecha(curso.fechaLimitePreinscripcion);
      btnSubmit.value = true;
    }
  }
);

watch(
  () =>
    curso?.value.nombreCurso != null &&
    curso?.value.categoria != null &&
    curso?.value.unidad != null &&
    curso?.value.modalidad != null &&
    curso?.value.nivel != null &&
    curso?.value.aficheImg != null &&
    curso?.value.afichePdf != null &&
    curso?.value.cargaHoraria != null &&
    curso?.value.fechaInicio != null &&
    curso?.value.fechaFin != null &&
    curso?.value.fechaLimitePreinscripcion != null,
  (newValue, oldValue) => {
    if (newValue !== null || newValue !== '' || newValue !== isUndefined) {
      btnSubmit.value = false;
    } else {
      btnSubmit.value = true;
    }
  }
);
</script>

<template>
  <v-dialog v-model="modalFormulario" :persistent="true" :scrollable="true" max-width="840" content-class="dialog-top">
    <v-card class="pb-6">
      <v-card-item class="bg-error pb-2">
        <div class="d-flex justify-space-between flex-nowrap align-center">
          <div class="flex-shrink-1">
            <v-card-title class="text-wrap text-h4"> Registrar curso </v-card-title>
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
        <v-row class="mt-2">
          <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
            <!-- <v-text-field v-model="curso.nombreCurso" counter maxlength="50" type="text"
                            label="Nombre del curso" persistent-counter placeholder="--ESCRIBA--"></v-text-field> -->
            <v-text-field
              v-model="curso.nombreCurso"
              :rules="[requiredRule(curso.nombreCurso)]"
              hide-details="auto"
              label="Nombre del curso"
              persistent-counter
              placeholder="--ESCRIBA--"
            ></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col class="pb-0" cols="12" lg="4" md="12" sm="12">
            <v-text-field
              v-model="curso.nroPragrama"
              :rules="[requiredRule(curso.nroPragrama)]"
              hide-details="auto"
              label="Nro Programa/Curso"
              persistent-counter
              placeholder="--ESCRIBA--"
            ></v-text-field>
          </v-col>
          <v-col class="pb-0" cols="12" lg="4" md="12" sm="12">
            <v-text-field
              v-model="curso.periodo"
              :rules="[requiredRule(curso.periodo)]"
              hide-details="auto"
              label="Periodo"
              persistent-counter
              placeholder="--ESCRIBA--"
            ></v-text-field>
          </v-col>
          <v-col class="pb-0" cols="12" lg="4" md="12" sm="12">
            <v-text-field
              v-model="curso.gestion"
              :rules="[requiredRule(curso.gestion)]"
              hide-details="auto"
              label="Gestión"
              persistent-counter
              placeholder="--ESCRIBA--"
            ></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" md="6" sm="6" xs="12">
            <!-- <v-date-picker v-model="curso.fechaLimitePreinscripcion"></v-date-picker> -->
            <v-text-field v-model="curso.fechaInicioText" label="Fecha de incio del curso" v-show="curso.idCurso != null"></v-text-field>
            <v-date-input
              v-model="curso.fechaInicio"
              label="Fecha de incio del curso"
              v-show="curso.idCurso == null"
              :rules="[requiredRule(curso.fechaInicio)]"
            ></v-date-input>
            <!-- <v-menu location="bottom" open-on-click>
              <template v-slot:activator="{ props }">
                <v-text-field
                  label="Selecciona una fecha"
                  v-model="curso.fechaInicioText"
                  v-value="formatoFecha(curso.fechaInicioText)"
                  v-bind="props"
                ></v-text-field>
              </template>
              <v-list>
                <v-list-item>
                  <div class="d-flex align-center ga-2">
                    <v-date-picker v-model="curso.fechaInicioText" show-adjacent-months></v-date-picker>
                  </div>
                </v-list-item>
              </v-list>
            </v-menu> -->
          </v-col>
          <v-col cols="12" md="6" sm="6" xs="12">
            <v-text-field v-model="curso.fechaFinText" label="Fecha de fin del curso" v-show="curso.idCurso != null"></v-text-field>
            <v-date-input
              v-model="curso.fechaFin"
              label="Fecha de fin del curso"
              v-show="curso.idCurso == null"
              :rules="[requiredRule(curso.fechaFin)]"
            ></v-date-input>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-text-field
              v-model="curso.cargaHoraria"
              counter
              maxlength="50"
              type="number"
              :rules="[requiredRule(curso.cargaHoraria)]"
              label="Carga horaria"
              persistent-counter
              placeholder="--ESCRIBA--"
            ></v-text-field>
          </v-col>
          <v-col cols="12" lg="6" md="6" sm="12" xs="12">
            <v-text-field
              v-model="curso.fechaLimitePreinscripcionText"
              label="Fecha limite de preinscripción"
              v-show="curso.idCurso != null"
            ></v-text-field>
            <v-date-input
              v-model="curso.fechaLimitePreinscripcion"
              v-show="curso.idCurso == null"
              :rules="[requiredRule(curso.fechaLimitePreinscripcion)]"
              label="Fecha limite de preinscripción"
            ></v-date-input>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-autocomplete
              v-model="curso.unidad"
              :items="listaUnidad"
              item-title="nombreUnidad"
              :rules="[requiredRule(curso.unidad)]"
              item-value="idUnidad"
              return-object
              label="Unidad"
            >
            </v-autocomplete>
          </v-col>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-autocomplete
              v-model="curso.categoria"
              :items="listaCategoria"
              item-title="nombre"
              :rules="[requiredRule(curso.categoria)]"
              item-value="idCategoria"
              return-object
              label="Categoria"
            >
            </v-autocomplete>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="12" md="12" sm="12" xs="12">
            <v-autocomplete
              v-model="curso.nivel"
              :items="listaNivel"
              item-title="nombre"
              :rules="[requiredRule(curso.nivel)]"
              item-value="idNivel"
              label="Nivel"
              return-object
            >
            </v-autocomplete>
          </v-col>
        </v-row>
        <v-row>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-autocomplete
              v-model="curso.modalidad"
              :items="listaModalidad"
              item-title="nombre"
              :rules="[requiredRule(curso.modalidad)]"
              item-value="idModalidad"
              return-object
              label="Modalidad"
            >
            </v-autocomplete>
          </v-col>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <v-select
              v-model="curso.listaTurnos"
              :items="listaTurno"
              label="Turnos"
              item-title="nombre"
              item-value="idTurno"
              chips
              :rules="[requiredRule(curso.listaTurnos)]"
              multiple
              return-object
            ></v-select>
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
            <vue3-dropzone
              v-model="curso.aficheImg"
              height="260px"
              v-ripple
              :show-select-button="false"
              :accept="['image/jpeg', 'image/png', 'image/gif', 'image/webp']"
              :rules="[requiredRule(curso.aficheImg)]"
            >
              <template v-slot:title>
                <div class="text-center mb-4">Arrastra y suelta la imagen el afiche del curso</div>
              </template>
              <template v-slot:description>
                <p class="mt-4 text-muted text-center fs-5">El archivo no debe superar los 2MB</p>
              </template>
            </vue3-dropzone>
          </v-col>
          <v-col cols="12" lg="6" md="6" sm="6" xs="12">
            <vue3-dropzone
              v-model="curso.afichePdf"
              height="260px"
              v-ripple
              :showSelectButton="false"
              :rules="[requiredRule(curso.afichePdf)]"
              :accept="['application/pdf']"
            >
              <template v-slot:placeholder-img>
                <v-icon icon="mdi-file-pdf-box" :size="60" color="muted"></v-icon>
              </template>
              <template v-slot:title>
                <div class="text-center mb-4">Arrastra y suelta la ficha tecnica del curso</div>
              </template>
              <template v-slot:description>
                <p class="mt-4 text-muted text-center fs-5">El archivo no debe superar los 10MB</p>
              </template>
            </vue3-dropzone>
          </v-col>
        </v-row>
      </v-card-item>
      <v-divider></v-divider>
      <v-card-item class="pb-2">
        <!-- {{ curso }} -->
        <div class="d-flex justify-end pb-2">
          <v-btn append-icon="mdi-send" color="primary" @click="enviarFormulario()" :disabled="btnSubmit"> Enviar </v-btn>
        </div>
      </v-card-item>
      <v-divider></v-divider>
      <v-card-item class="pb-2">
        <v-tabs v-model="ventanaActual" align-tabs="center" slider-color="primary" stacked>
          <v-tab :value="encabezadoTab.ventana" :key="index" v-for="(encabezadoTab, index) in listaEncabezadoTab" color="primary">
            <v-icon :icon="encabezadoTab.mdiIcon"></v-icon>{{ encabezadoTab.titulo }}
          </v-tab>
        </v-tabs>
        <v-tabs-window v-model="ventanaActual" class="pt-4">
          <v-tabs-window-item :value="1">
            <v-row>
              <v-col cols="12">
                <div class="text-h4 text-center">Afiche actual registrado</div>
              </v-col>
            </v-row>
            <v-row>
              <v-img class="mx-auto" height="300" max-width="500" :src="`${aficheActual}`">
                <template v-slot:error>
                  <v-img
                    class="mx-auto"
                    height="300"
                    max-width="500"
                    src="https://upload.wikimedia.org/wikipedia/commons/6/65/No-Image-Placeholder.svg"
                  ></v-img>
                </template>
              </v-img>
            </v-row>
          </v-tabs-window-item>
        </v-tabs-window>
        <v-tabs-window v-model="ventanaActual" class="pt-4">
          <v-tabs-window-item :value="2">
            <v-row>
              <v-col cols="12">
                <div class="text-h4 text-center">Ficha técnica actual registrado</div>
              </v-col>
            </v-row>
            <v-row>
              <embed :src="fichaTecActual" type="application/pdf" width="100%" height="500px" />
            </v-row>
          </v-tabs-window-item>
        </v-tabs-window>
      </v-card-item>
    </v-card>
  </v-dialog>
</template>

<style scoped lang="scss">
.dialog-top {
  align-self: flex-start !important;
}
</style>
