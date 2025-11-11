<script lang="ts" setup>
import imgDefault from '@/assets/images/img_default.png';
import type { CursoDto, CursoPublicoDto, InstitucionDto, NivelAcademicoDto, PersonaSimpleDto, PreinscripcionDto, TurnoDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import { obtenerFormDataConArchivos } from '@/service/formService';
import { alertaCargando, alertaConfirmacionPerzonalizado, alertaErrorPersonalizado } from '@/service/sweetAlertService';
import type { EncabezadoTabType } from '@/types/VuetifyType';
import { formatoFechaMesLiteral } from '@/utils/formatos';
import { esCi, esCorreo, esRequerido, esTelefono } from '@/utils/validaciones';
import InicioCursoCard from '@/views/inicio/InicioCursoCard.vue';
import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';
import useVuelidate from '@vuelidate/core';
import Swal from 'sweetalert2';
import { computed, onMounted, ref } from 'vue';
import moment from 'moment/moment';

const hoy = new Date(); // Obtener la fecha actual
hoy.setDate(hoy.getDate() + 1); // Sumar un día a la fecha actual

const curso = ref({
  fechaLimitePreinscripcion: hoy.toISOString() // Asignar la fecha modificada al inicializar
  // Otros datos del curso...
});

const formatoFecha = (fecha?: Date) => moment(fecha).format('DD/MM/YYYY');
const listaCurso = ref<CursoPublicoDto[]>([]);

type DropzoneFile = { id: number; file: File };

const imgPrevisualizacion = ref();
const imgPrevisualizacionTieneCursoImagen = ref(false);
const cursoSeleccionadoModal = ref<CursoPublicoDto>({});
//const cursoSeleccionadoModal = ref<CursoDtoConImg>({});

//============== LOGICA MODAL DE INFORMACION =================
const modalPrevisualizacion = ref(false);
const abrirModalPrevisualizacion = (retornadoPorHijo: { imgUrl: string; curso: CursoPublicoDto; cursoTieneImg: boolean }) => {
  imgPrevisualizacionTieneCursoImagen.value = retornadoPorHijo.cursoTieneImg;
  //Si el curso tiene imagen, la imagen de previsualizacion es la imagen del curso, si no tiene, entonces la imagen por defecto
  imgPrevisualizacion.value = retornadoPorHijo.cursoTieneImg ? retornadoPorHijo.imgUrl : imgDefault;
  cursoSeleccionadoModal.value = retornadoPorHijo.curso;
  modalPrevisualizacion.value = true;
};

onMounted(async () => {
  const response = await axiosService.get<CursoPublicoDto[]>('/listarCursosConPreincripcionVigente');
  if (response.status != 200) {
    return;
  }
  listaCurso.value = response.data;
});

//============== LOGICA MODAL DE INSCRIPCION =================
const listaEncabezadoTab: EncabezadoTabType[] = [
  { titulo: 'Introducción', mdiIcon: 'mdi-account-cog-outline', ventana: 1 },
  { titulo: 'Datos personales', mdiIcon: 'mdi-card-account-details', ventana: 2 },
  { titulo: 'Finalizar Inscripción', mdiIcon: 'mdi-clipboard-text', ventana: 3 }
];

const ventanaActual = ref(1);
const ciBusqueda = ref<string>();

type PreinscripcionImgDto = PreinscripcionDto & { fotoPagoImg: DropzoneFile[] };
const preinscripcion = ref<PreinscripcionImgDto>({
  persona: {
    institucionDto: {}
  },
  curso: {}
});

const verModalInscripcion = ref<boolean>(false);
const abrirModalInscripcion = (retornadoPorHijo: { imgUrl: string; curso: CursoPublicoDto; cursoTieneImg: boolean }) => {
  imgPrevisualizacionTieneCursoImagen.value = retornadoPorHijo.cursoTieneImg;
  //Si el curso tiene imagen, la imagen de previsualizacion es la imagen del curso, si no tiene, entonces la imagen por defecto
  imgPrevisualizacion.value = retornadoPorHijo.cursoTieneImg ? retornadoPorHijo.imgUrl : imgDefault;
  cursoSeleccionadoModal.value = retornadoPorHijo.curso;

  preinscripcion.value.curso = retornadoPorHijo.curso;
  verModalInscripcion.value = true;
  cargarListasCursoSeleccionado(retornadoPorHijo.curso.idCurso);
  
};

const abrirModalInscripcionDesdeModalInformacion = () => {
  modalPrevisualizacion.value = false;
  abrirModalInscripcion({
    imgUrl: imgPrevisualizacion.value,
    curso: cursoSeleccionadoModal.value,
    cursoTieneImg: imgPrevisualizacionTieneCursoImagen.value
  });
};

const listaInstitucion = ref<InstitucionDto[]>([]);
const listaNivelAcademico = ref<NivelAcademicoDto[]>([]);
const listaTurnosCurso = ref<TurnoDto[]>([]);

async function cargarListas() {
  const response = await axiosService.get('/institucion');
  if (response.status !== 200) {
    return;
  }
  listaInstitucion.value = response.data;

  // const response2 = await axiosService.get('/nivel-academico');
  // if (response2.status !== 200) {
  //   return;
  // }
  // listaNivelAcademico.value = response2.data;
}
async function cargarListasCursoSeleccionado(id: number) {
  const response1 = await axiosService.get('/listarNivelesArancelCurso/' + id);
  if (response1.status !== 200) {
    return;
  }
  listaNivelAcademico.value = response1.data;

  const response2 = await axiosService.get('/listarTurnosCurso/' + id);
  if (response2.status !== 200) {
    return;
  }
  listaTurnosCurso.value = response2.data;
  //console.log("Turnos Disponibles "+listaTurnosCurso.value);
}
//=========== REGLAS DE FORMULARIO DE INSCRIPCION ===============
const esquemaReglas1 = computed(() => ({
  ci: { esCi, esRequerido }
}));
const esquemaReglas2 = computed(() => ({
  persona: {
    nombre: { esRequerido },
    correo: { esRequerido, esCorreo },
    telefono: { esRequerido, esTelefono },
    fechaNacimiento: { esRequerido },
    sexo: { esRequerido }
  },
  nivelAcademico: { esRequerido },
  institucionDto: { esRequerido },
  turno: { esRequerido }
}));

const reglas1 = useVuelidate(esquemaReglas1, { ci: ciBusqueda });
const reglas2 = useVuelidate(esquemaReglas2, preinscripcion);

const moverAVentana1 = async () => {
  preinscripcion.value.persona = {};
  ventanaActual.value = 1;
};

// const moverAVentana2 = async () => {
//   const valido = await reglas1.value.$validate()
//   if (!valido) return;

//   const response = await axiosService.get<PersonaSimpleDto>("/persona/ci/" + ciBusqueda.value);
//   //Si no existe
//   if (response.status !== 200) {
//     ventanaActual.value = 2;
//     return
//   }

//   preinscripcion.value.persona = response.data;
//   preinscripcion.value.persona.fechaNacimiento = new Date(response.data.fechaNacimiento);
//   console.log(preinscripcion.value.persona)
//   ventanaActual.value = 2;
// }
async function moverAVentana2() {
  const valido = await reglas1.value.$validate();
  if (!valido) return;

  const responseValidar = await axiosService.get('/validarPreinscripcion/' + ciBusqueda.value + '/' + preinscripcion.value.curso.idCurso);
  console.log('busca: ' + '/validarPreinscripcion/' + ciBusqueda.value + '/' + preinscripcion.value.curso.idCurso);

  // Accede al mensaje desde responseValidar.data
  const mensaje = responseValidar.data;
  if (mensaje !== 'continua') {
    console.log('MENSAJE: ' + mensaje);
    alertaErrorPersonalizado({
      titulo: '¡Imposible continuar!',
      mensaje: mensaje
    });
    return;
  }

  const response = await axiosService.get<PersonaSimpleDto>('/persona/ci/' + ciBusqueda.value);
  //Si no existe
  if (response.status !== 200) {
    ventanaActual.value = 2;
    return;
  }

  preinscripcion.value.persona = response.data;
  preinscripcion.value.persona.fechaNacimiento = new Date(response.data.fechaNacimiento);
  console.log(preinscripcion.value.persona);
  ventanaActual.value = 2;
}

const volverVentana2 = async () => {
  ventanaActual.value = 2;
};

const moverAVentana3 = async () => {
  ventanaActual.value = 3;
};

async function enviarFormularioPreinscripcion() {
  const reglas1EsValido = await reglas1.value.$validate();
  const reglas2EsValido = await reglas2.value.$validate();
  if (!reglas1EsValido || !reglas2EsValido) {
    console.log(reglas1.value);
    console.log(reglas2.value);
    return;
  }

  alertaCargando();
  //preinscripcion.curso.value = cursoSeleccionadoModal.value;
  const dto = Object.assign({}, preinscripcion.value);
  dto.persona.ci = ciBusqueda.value;
  console.log(dto);

  const archivos = [{ requestPart: 'fileImg', file: preinscripcion.value.fotoPagoImg[0].file }];
  const formData = obtenerFormDataConArchivos<PreinscripcionImgDto>(archivos, dto);
  //const data = Object.assign({}, preinscripcion.value);
  //const response = await axiosService.post("/preinscripcion", data);
  const response = await axiosService.post('/preinscripcion', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
  // if (response.data != 'registrado') {
  //   console.log("Error en la peticion: "+response.data)
  //   return response.data;
  // }
  if (response.status !== 200) {
    console.log('Error en la peticion');
  }
  Swal.close();
  alertaConfirmacionPerzonalizado({
    titulo: 'Preinscripción exitosa',
    mensaje: 'Su preinscripción se ha registrado con éxito!'
  });
  verModalInscripcion.value = false;
  ventanaActual.value = 1;
  reglas1.value.$reset();
  reglas2.value.$reset();
}

function formatearFecha(fecha: Date) {
  return moment(fecha).format('DD/MM/YYYY');
}

//============== LOGICA MODAL DE PAGO CERTIFICADO =================
const verModalPagoCertificado = ref<boolean>(false);
const abrirModalPagoCertificado = (retornadoPorHijo: { imgUrl: string; curso: CursoDto; cursoTieneImg: boolean }) => {
  verModalPagoCertificado.value = true;
  cursoSeleccionadoModal.value = retornadoPorHijo.curso;
};

cargarListas();
</script>

<template>
  <div class="mt-6 mb-12 mx-xl-16 mx-lg-10 mx-md-8">
    <v-row>
      <template v-for="(curso, index) in listaCurso" :key="index">
        <v-col class="px-lg-4 px-md-4 px-sm-8 px-xs-12 px-6" cols="12" xl="3" lg="3" md="4" sm="6" xs="12">
          <inicio-curso-card
            :curso="curso"
            @click:img="abrirModalPrevisualizacion"
            @click:inscribirme="abrirModalInscripcion"
            @click:pagar-certificado="abrirModalPagoCertificado"
          ></inicio-curso-card>
        </v-col>
      </template>
    </v-row>
  </div>

  <v-dialog v-model="modalPrevisualizacion" :scrollable="true" max-width="900" opacity="0.8">
    <v-avatar class="card-avatar bg-grisClaro" size="60" style="overflow: visible !important; z-index: 10000 !important" variant="tonal">
      <v-icon color="darkText" icon="mdi-image-area" size="40"></v-icon>
    </v-avatar>
    <v-card elevation="8" rounded="xl" variant="elevated">
      <v-card-title class="bg-primary inicio-cursos__card-title">
        <h3 class="text-h4 text-center mt-9 mb-3">Información del curso</h3>
        <v-btn
          class="position-absolute right-0 top-0 bottom-0"
          icon
          size="small"
          style="transform: translate(-25%, 50%) !important"
          variant="tonal"
          @click="modalPrevisualizacion = false"
        >
          <x-icon></x-icon>
        </v-btn>
      </v-card-title>
      <v-card-text class="inicio-cursos__card-text">
        <div>
          <v-row class="p-0 m-0">
            <v-col class="p-0 m-0 border-vertical border-3" cols="12" lg="6" md="6" sm="6" xs="12">
              <div>
                <v-img :src="imgPrevisualizacion" contain>
                  <div v-if="!imgPrevisualizacionTieneCursoImagen" class="inicio-cursos__card-text-img-overlay">
                    <span class="inicio-cursos__card-text-img-error"> La imagen no se encuentra disponible. </span>
                  </div>
                </v-img>
                <h4 class="text-h4 mt-2">{{ cursoSeleccionadoModal.nombreCurso }}</h4>
              </div>
            </v-col>

            <v-col class="p-0 m-0" cols="12" lg="6" md="6" sm="6" xs="12">
              <div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3">
                  <h4 class="text-h5">
                    <v-icon icon="mdi-human-male-board"></v-icon>
                    Docentes:
                  </h4>
                  <ul class="ms-10">
                    <li
                      v-for="(tutors, index) in cursoSeleccionadoModal.tutors"
                      v-if="cursoSeleccionadoModal.tutors.length > 0 && cursoSeleccionadoModal.tutors.estado == 'ACTIVO'"
                      :key="index"
                    >
                      <span class="text-capitalize">
                        {{ tutors.personaNombre + ' ' + tutors.personaPaterno + ' ' + tutors.personaMaterno }}
                      </span>
                    </li>
                    <li v-else>Sin definir</li>
                  </ul>
                </div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3">
                  <h4 class="text-h5 d-inline mr-2">
                    <v-icon icon="mdi-human-male-board"></v-icon>
                    Modalidad:
                  </h4>
                  <span class="text-capitalize">{{ cursoSeleccionadoModal.modalidadNombre }}</span>
                </div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3 mt-2">
                  <h4 class="text-h5">
                    <v-icon icon="mdi-currency-usd"></v-icon>
                    Precios:
                  </h4>
                  <ul class="ms-10">
                    <li
                      v-for="(arancel, index) in cursoSeleccionadoModal.aranceles"
                      v-if="cursoSeleccionadoModal.aranceles.length > 0"
                      :key="index"
                    >
                      {{ arancel.nivelAcademicoNivel }}: {{ arancel.arancelCurso }} Bs.
                    </li>
                    <li v-else>Sin definir</li>
                  </ul>
                </div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3 mt-2">
                  <h4 class="text-h5">
                    <v-icon icon="mdi-clock"></v-icon>
                    Turnos:
                  </h4>
                  <ul class="ms-10">
                    <li
                      v-for="(turno, index) in cursoSeleccionadoModal.listaTurnos"
                      v-if="cursoSeleccionadoModal.listaTurnos.length > 0"
                      :key="index"
                    >
                      {{ turno.nombre }}
                    </li>
                    <li v-else>Sin definir</li>
                  </ul>
                </div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3 mt-2">
                  <ul style="list-style: none">
                    <li>
                      <h4 class="text-h5 d-inline mr-2">
                        <v-icon icon="mdi-calendar"></v-icon>
                        Fecha de inicio:
                      </h4>
                      <span>{{ formatoFechaMesLiteral(cursoSeleccionadoModal.fechaInicio) }}</span>
                    </li>
                    <li>
                      <h4 class="text-h5 d-inline mr-2">
                        <v-icon icon="mdi-calendar"></v-icon>
                        Fecha de finalización:
                      </h4>
                      <span>{{ formatoFechaMesLiteral(cursoSeleccionadoModal.fechaFin) }}</span>
                    </li>
                  </ul>
                </div>
                <v-divider class="my-2" color="grisOscuro" thickness="2"></v-divider>
                <div class="text-body-3 mt-2">
                  <h4 class="text-h5 d-inline mr-2">Inscripciones abiertas hasta:</h4>
                  <span>{{ formatoFechaMesLiteral(cursoSeleccionadoModal.fechaLimitePreinscripcion) }}</span>
                </div>
                <div class="mt-3">
                  <v-btn
                    v-if="new Date() < new Date(curso.fechaLimitePreinscripcion)"
                    block
                    color="primary"
                    variant="elevated"
                    @click="abrirModalInscripcionDesdeModalInformacion"
                    prepend-icon="mdi-pen-plus"
                  >
                    Inscribirme
                  </v-btn>
                  <v-chip v-else color="error" size="default">
                    <v-icon icon="mdi-cancel"></v-icon>
                    <span class="ml-2">Preinscripciones cerradas</span>
                  </v-chip>
                </div>
              </div>
            </v-col>
          </v-row>
        </div>
      </v-card-text>
    </v-card>
  </v-dialog>

  <v-dialog v-model="verModalInscripcion" max-width="85%" opacity="0.8" scrollable>
    <v-avatar class="card-avatar bg-grisClaro" size="60" variant="tonal">
      <v-icon color="darkText" icon="mdi-image-area" size="40"></v-icon>
    </v-avatar>
    <v-card elevation="8" rounded="xl" variant="elevated">
      <v-card-title class="bg-primary inicio-cursos__card-title">
        <h3 class="text-h3 text-center mt-10 mb-4">Realizar Inscripción</h3>
        <v-btn
          class="position-absolute right-0 top-0 bottom-0"
          icon
          style="transform: translate(-25%, 50%) !important"
          variant="text"
          @click="verModalInscripcion = false"
        >
          <x-icon></x-icon>
        </v-btn>
      </v-card-title>
      <v-card-text class="inicio-cursos__card-text">
        <v-row class="px-0 m-0">
          <v-col class="px-0 m-0 border-vertical border-3" cols="12" lg="5" md="5" sm="5" xs="12">
            <div>
              <div>
                <v-img :src="imgPrevisualizacion" contain max-height="420px">
                  <div v-if="!imgPrevisualizacionTieneCursoImagen" class="inicio-cursos__card-text-img-overlay">
                    <span class="inicio-cursos__card-text-img-error"> La imagen no se encuentra disponible. </span>
                  </div>
                </v-img>
              </div>
              <v-col class="bordered-list" cols="12">
                <v-card-title class="headline">{{ cursoSeleccionadoModal.nombreCurso }}</v-card-title>
                <v-list-item>
                  <v-list-item-title class="bordered-item">
                    <div class="d-flex">
                      <v-icon>mdi-account</v-icon>
                      <span class="headline mr-2">Tutor:</span>
                      <div>
                        <div v-for="(tutor, index) in cursoSeleccionadoModal.tutors" :key="index">
                          {{ tutor.personaNombre }} {{ tutor.personaPaterno }} {{ tutor.personaMaterno }}
                        </div>
                      </div>
                    </div>
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-calendar</v-icon>
                    <span class="headline"> Fecha Inicio: </span>{{ formatoFechaMesLiteral(cursoSeleccionadoModal.fechaInicio) }}
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-calendar</v-icon>
                    <span class="headline"> Fecha Fin: </span>{{ formatoFechaMesLiteral(cursoSeleccionadoModal.fechaFin) }}
                  </v-list-item-title>
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-school</v-icon>
                    <span class="headline"> Modalidad: </span>{{ cursoSeleccionadoModal.modalidadNombre }}
                  </v-list-item-title>
                </v-list-item>

                <v-card-title class="headline">Precios:</v-card-title>
                <v-list-item
                  v-for="(arancel, index) in cursoSeleccionadoModal.aranceles"
                  v-if="cursoSeleccionadoModal.aranceles.length > 0"
                  :key="index"
                >
                  <v-list-item-title class="bordered-item">
                    <v-icon>mdi-currency-usd</v-icon>
                    <span class="headline"> {{ arancel.nivelAcademicoNivel }}: </span> {{ arancel.arancelCurso }} Bs.
                  </v-list-item-title>
                </v-list-item>
                <v-list-item v-else>Sin definir</v-list-item>
                <v-card-title class="headline"><h4 class="text-h5">
                    <v-icon icon="mdi-clock"></v-icon>
                    Turnos:
                  </h4>
                </v-card-title>
                <v-list-item
                  v-for="(turno, index) in cursoSeleccionadoModal.listaTurnos"
                  v-if="cursoSeleccionadoModal.listaTurnos.length > 0"
                  :key="index"
                >
                  <v-list-item-title class="bordered-item">
                    <span class="headline"> {{ turno.nombre }} </span>
                  </v-list-item-title>
                </v-list-item>
                <v-list-item v-else>Sin definir</v-list-item>
              </v-col>
            </div>
          </v-col>
          <!--          <v-divider class="divider-vertical" vertical color="grisOscuro" thickness="2" style="z-index: 10000!important;"></v-divider>-->
          <v-col class="m-0 px-0" cols="12" lg="7" md="7" sm="7" xs="12">
            <v-tabs v-model="ventanaActual" align-tabs="center" slider-color="primary" stacked>
              <v-tab
                v-for="(encabezadoTab, index) in listaEncabezadoTab"
                :key="index"
                disabled
                class="tab-colored"
                :value="encabezadoTab.ventana"
                color="primary"
              >
                <v-icon :icon="encabezadoTab.mdiIcon"></v-icon>
                {{ encabezadoTab.titulo }}
              </v-tab>
            </v-tabs>
            <v-tabs-window v-model="ventanaActual" class="pt-4">
              <v-tabs-window-item :value="1">
                <v-row class="mt-2 px-6">
                  <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                    <h4 class="text-h4">Debe introducir su número de Cédula de Identidad</h4>
                    <p>Aquí va la introducción al formulario de preinscripción.</p>
                    <v-text-field
                      v-model="ciBusqueda"
                      :error-messages="reglas1.ci.$errors.map((e) => e.$message as string)"
                      counter
                      label="Nro. de cédula de identidad"
                      maxlength="50"
                      persistent-counter
                      placeholder="Ingrese su CI"
                      prepend-inner-icon="mdi-magnify"
                      type="text"
                      @blur="reglas1.ci.$touch"
                    >
                    </v-text-field>
                  </v-col>
                  <v-col cols="12" lg="12" md="12" sm="12">
                    <div class="d-flex justify-end pb-2">
                      <v-btn append-icon="mdi-arrow-right" color="primary" @click="moverAVentana2"> Siguiente </v-btn>
                    </div>
                  </v-col>
                </v-row>
              </v-tabs-window-item>
              <v-tabs-window-item :value="2">
                <v-row class="mt-2 px-6">
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field
                      v-model="preinscripcion.persona.nombre"
                      v-uppercase
                      :error-messages="reglas2.persona.nombre.$errors.map((e) => e.$message as string)"
                      label="Nombre:"
                      @blur="reglas2.persona.nombre.$touch"
                    ></v-text-field>
                  </v-col>
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field v-model="preinscripcion.persona.paterno" v-uppercase label="Apellido Paterno:"></v-text-field>
                  </v-col>
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field v-model="preinscripcion.persona.materno" v-uppercase label="Apellido Materno:"></v-text-field>
                  </v-col>
                </v-row>
                <v-row class="mt-2 px-6">
                  <v-col cols="12" lg="6" md="6" sm="6" xs="12">
                    <!-- <v-menu location="bottom" open-on-click>
                      <template v-slot:activator="{ props }">
                        <v-text-field
                          label="Selecciona una fecha"
                          v-model="preinscripcion.persona.fechaNacimiento"
                          v-value="formatoFecha(preinscripcion.persona.fechaNacimiento)"
                          v-bind="props"
                        ></v-text-field>
                      </template>
                      <v-list>
                        <v-list-item>
                          <div class="d-flex align-center ga-2">
                            <v-date-picker v-model="preinscripcion.persona.fechaNacimiento" show-adjacent-months></v-date-picker>
                          </div>
                        </v-list-item>
                      </v-list>
                    </v-menu> -->
                    <v-date-input
                      v-model="preinscripcion.persona.fechaNacimiento"
                      label="Fecha de nacimiento"
                      placeholder="--Seleccione o escriba en día/mes/año--"
                    ></v-date-input>
                  </v-col>
                  <v-col cols="12" lg="6" md="6" sm="6" xs="12">
                    <v-select v-model="preinscripcion.persona.sexo" label="Sexo" :items="['MASCULINO', 'FEMENINO']"></v-select>
                  </v-col>
                </v-row>
                <v-row class="mt-2 px-6">
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field v-model="preinscripcion.persona.direccion" label="Dirección:"></v-text-field>
                  </v-col>
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field
                      v-model="preinscripcion.persona.correo"
                      :error-messages="reglas2.persona.correo.$errors.map((e) => e.$message)"
                      label="Email:"
                      type="email"
                      @blur="reglas2.persona.correo.$touch"
                    ></v-text-field>
                  </v-col>
                  <v-col cols="12" md="4" sm="3" xs="12">
                    <v-text-field v-model="preinscripcion.persona.telefono" label="Nro. Celular:"></v-text-field>
                  </v-col>
                </v-row>
                <v-row class="mt-2 px-6">
                  <v-col cols="12" lg="6" md="6" sm="6" xs="12">
                    <!-- <v-autocomplete v-model="preinscripcion.persona.institucionDto"
                      :error-messages="reglas2.persona.institucionDto.$errors.map(e => e.$message)" :items="listaInstitucion"
                      item-title="nombre" item-value="idInstitucion" label="Institución" return-object
                      @blur="reglas2.persona.institucionDto.$touch">
                    </v-autocomplete> -->
                    <v-autocomplete
                      v-model="preinscripcion.institucionDto"
                      :error-messages="reglas2.institucionDto.$errors.map((e) => e.$message)"
                      :items="listaInstitucion"
                      item-title="nombre"
                      item-value="idInstitucion"
                      label="Institución"
                      return-object
                      @blur="reglas2.institucionDto.$touch"
                    >
                    </v-autocomplete>
                  </v-col>
                  <v-col cols="12" lg="6" md="6" sm="6" xs="12">
                    <v-autocomplete
                      v-model="preinscripcion.nivelAcademico"
                      :error-messages="reglas2.nivelAcademico.$errors.map((e) => e.$message)"
                      :items="listaNivelAcademico"
                      item-title="nivel"
                      item-value="idNivelAcademico"
                      label="Nivel Académico"
                      return-object
                      @blur="reglas2.nivelAcademico.$touch"
                    >
                    </v-autocomplete>
                  </v-col>
                </v-row>
                <v-row class="mt-2 px-6">
                  <v-col class="mb-0 pb-0 mt-2" cols="12" lg="12" md="12" sm="12">
                    <p v-show="reglas1.$error || reglas2.$error" class="text-error">Debe completar los campos obligatorios!</p>
                  </v-col>
                  <v-col class="d-flex justify-space-between ga-2 flex-wrap" cols="12" lg="12" md="12" sm="12">
                    <v-btn append-icon="mdi-arrow-left" class="border-primary" color="primary" variant="tonal" @click="moverAVentana1()">
                      Anterior
                    </v-btn>
                    <v-btn append-icon="mdi-arrow-right" color="primary" @click="moverAVentana3"> Siguiente </v-btn>
                  </v-col>
                </v-row>
              </v-tabs-window-item>
              <v-tabs-window-item :value="3">
                <v-row class="mt-2 px-6">
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-autocomplete
                      v-model="preinscripcion.turno"
                      :error-messages="reglas2.turno.$errors.map((e) => e.$message)"
                      :items="listaTurnosCurso"
                      item-title="nombre"
                      item-value="idTurno"
                      label="Turno"
                      return-object
                      @blur="reglas2.turno.$touch"
                    >
                    </v-autocomplete>
                  </v-col>
                  <v-col cols="12" lg="4" md="4" sm="12" xs="12">
                    <v-text-field v-model="preinscripcion.nroComprobante" label="Nro. de Comprobante:"></v-text-field>
                  </v-col>
                  <v-col cols="12" md="4" sm="3" xs="12">
                    <v-date-input
                      v-model="preinscripcion.fechaDeposito"
                      label="Fecha de Deposito:"
                      placeholder="--Seleccione o escriba en día/mes/año--"
                    ></v-date-input>
                  </v-col>
                </v-row>
                <v-row class="mt-2 px-6">
                  <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                    <h4 class="text-h4">Debe subir su foto de comprobante de pago</h4>
                    <p>Debe subir el archivo de imagen.</p>
                    <v-col cols="12" lg="12" md="12" sm="12" xs="12">
                      <vue3-dropzone
                        v-model="preinscripcion.fotoPagoImg"
                        height="260px"
                        v-ripple
                        :show-select-button="false"
                        :accept="['image/jpeg', 'image/png', 'image/gif', 'image/webp']"
                      >
                        <template v-slot:title>
                          <div class="text-center mb-4">Arrastra y suelta la imagen o pulse aqui buscar la imagen</div>
                        </template>
                        <template v-slot:description>
                          <p class="mt-4 text-muted text-center fs-5">El archivo no debe superar los 2MB</p>
                        </template>
                      </vue3-dropzone>
                    </v-col>
                  </v-col>
                  <v-col cols="12" lg="12" md="12" sm="12">
                    <div class="d-flex justify-end pb-2">
                      <v-col class="d-flex justify-space-between ga-2 flex-wrap" cols="12" lg="12" md="12" sm="12">
                        <v-btn
                          append-icon="mdi-arrow-left"
                          class="border-primary"
                          color="primary"
                          variant="tonal"
                          @click="volverVentana2()"
                        >
                          Anterior
                        </v-btn>
                        <v-btn append-icon="mdi-send" color="primary" @click="enviarFormularioPreinscripcion()"> Enviar </v-btn>
                      </v-col>
                    </div>
                  </v-col>
                </v-row>
              </v-tabs-window-item>
            </v-tabs-window>
          </v-col>
        </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<style lang="scss" scoped>
@import '@/assets/scss/variables';

.border-primary {
  border: 1px solid $azul-cobalto !important;
}

fg .spacer {
  @media (min-width: 1220px) {
    padding: 0 8em !important;
  }

  @media (min-width: 768px) {
    padding: 0 3em !important;
  }
}

.inicio-cursos__card-title {
  border-radius: 1.25em 1.25em 0 0 !important;
  padding: 0 !important;
  border-top: 2px solid rgba(white, 0.5) !important;
  border-left: 2px solid rgba(white, 0.5) !important;
  border-right: 2px solid rgba(white, 0.5) !important;
}

.inicio-cursos__card-text {
  border-radius: 0 0 1.5em 1.5em !important;

  border-bottom: 2px solid $primary !important;
  border-left: 2px solid $primary !important;
  border-right: 2px solid $primary !important;
}

.inicio-cursos__card-text-img-overlay {
  display: flex;
  justify-content: center;
  align-items: center;
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5) !important;
}

.inicio-cursos__card-text-img-error {
  color: #ffffff !important;
  font-weight: 700;
  font-size: 1.125rem;
  text-align: center;
}

.divider-vertical {
  position: absolute !important;
  height: 100% !important;
  left: 50% !important;
  right: 0 !important;
  top: 0 !important;
}

.border-vertical {
  border-top-left-radius: 1em !important;
  border-bottom-left-radius: 1em !important;
  border: 2px solid $azul-cobalto;
  border-left-color: $gris-medio;
  border-top-color: $gris-medio;
  border-bottom-color: $gris-medio;

  @media (max-width: 568px) {
    border-top-left-radius: 0 !important;
    border-bottom-left-radius: 0 !important;
  }

  @media (max-width: 567px) {
    border-radius: 1em !important;
    border-color: $azul-cobalto;
  }
}

.headline {
  font-weight: bold;
}

.bordered-list .bordered-item {
  border-bottom: 1px solid #ccc;
  padding: 8px 0;
}

.tab-colored {
  color: $azul-cobalto !important;
  opacity: 1 !important;
}
</style>
