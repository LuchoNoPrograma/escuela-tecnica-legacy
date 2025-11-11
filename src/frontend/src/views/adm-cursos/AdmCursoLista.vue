<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import type { CursoDto } from '@/model/entity';
import axiosService from '@/service/axiosService';
import { alertaCargando, alertaConfirmar, alertaEliminado } from '@/service/sweetAlertService';
import type { DataTableEncabezadoType } from '@/types/VuetifyType';

import BaseBreadcrumb from '@/components/shared/BaseBreadcrumb.vue';
import AdmCursoModalDetalle from '@/views/adm-cursos/AdmCursoModalDetalle.vue';
import AdmCursoModalForm from '@/views/adm-cursos/AdmCursoModalForm.vue';
import AdmCursoModalFormPreinscripcion from '@/views/adm-cursos/AdmCursoModalFormPreinscripcion.vue';
import AdmCursoModalPreinscritos from '@/views/adm-cursos/AdmCursoModalPreinscritos.vue';
import moment from 'moment/moment';
import { onMounted, provide, type Ref, ref } from 'vue';
type CursoDtoConImgYPdf = CursoDto & { aficheImg?: File; afichePdf?: File };
const listaCurso = ref<CursoDto[]>([]);
const busqueda = ref('');
const cargandoTabla = ref<boolean>();
type DropzoneFile = { id: number; file: File };
const curso = ref<CursoDtoConImgYPdf>({});
provide<Ref<CursoDtoConImgYPdf>>('curso', curso);
// Crear un nuevo objeto con las propiedades necesarias

async function cargarLista() {
  cargandoTabla.value = true;
  const responseCurso = await axiosService.get<CursoDto[]>(`/api/curso`);
  if (responseCurso.status !== 200) {
    return;
  }

  //@ts-ignore
  listaCurso.value = responseCurso.data;
  cargandoTabla.value = false;
}

function compararFecha(fecha: Date): boolean {
  const fechaLimite = moment(fecha).add(1, 'days').format('YYYY-MM-DD');
  const fechaActual = moment(new Date()).format('YYYY-MM-DD');
  // console.log("comparcion");
  // console.log("fechaLIMITE: "+ fechaLimite);
  // console.log("fechaACTUAL: "+ fechaActual);
  return fechaActual >= fechaLimite;
}

async function deshabilitar(id?: number) {
  await alertaConfirmar({
    titulo: 'Eliminar Registro',
    mensaje: '¿Esta seguro de deshabilitar este registro?',
    botonConfirmarTexto: 'Si, Deshabilitar'
  });
  alertaCargando();
  const response = await axiosService.delete('/api/curso/' + id);
  if (response.status !== 204) {
    console.log('ERRROR 200');
    return;
  }
  cargarLista();
  alertaEliminado();
}

const encabezadoCeldaTabla: DataTableEncabezadoType<CursoDto>[] = [
  { title: 'Nombre del Curso', key: 'nombreCurso', align: 'center' },
  { title: 'Fecha Inicio', key: 'fechaInicio', align: 'center' },
  { title: 'Fecha Fin', key: 'fechaFin', align: 'center' },
  { title: 'Modalidad y Nivel', key: 'modalidadNivel', align: 'center' },
  { title: 'Turnos', key: 'listaTurnos', align: 'center' },
  { title: 'N° de inscritos', key: 'inscritos', align: 'center' },
  { title: 'Avisos', key: 'avisos', align: 'center' },
  { title: 'Operaciones', key: 'idCurso', align: 'center' }
];

const formatoFecha = (fecha?: Date) => moment(fecha).format('DD/MM/YYYY');

//Compartimos las variables entre los componentes del padre AdmCursoLista a todos sus hijos
//[AdmCursoModalForm, AdmCursoModalDetalles]
//Es como registrar un componente SpringBoot con @Service, y podemos utilizarlo en la aplicacion

//======== AdmCursoModalForm ========
//proveer variables
const modalFormulario = ref(false);

provide<Ref<boolean>>('modalFormulario', modalFormulario);

function nuevoCurso() {
  curso.value = {} as CursoDto;
  modalFormulario.value = true;
}

function abrirModalEditFormulario(item: CursoDto) {
  curso.value = item as CursoDto;
  //curso.value.fechaLimitePreinscripcion = formatoFecha(item.fechaLimitePreinscripcion)
  modalFormulario.value = true;
}
//======== AdmCursoModalDetalles ========
//proveer variables
const modalDetalles = ref<boolean>(false);
const ventanaActual = ref<number>(1);
provide<Ref<boolean>>('modalDetalles', modalDetalles);
provide<Ref<number>>('ventanaActual', ventanaActual);
const abrirModalDetalle = (item: CursoDto, ventana?: number) => {
  curso.value = item;
  modalDetalles.value = true;
  if (ventana) ventanaActual.value = ventana;
};

//======== AdmCursoModalPreinscritos ========
//proveer variables
const verModalPreinscritos = ref<boolean>(false);
const cursoPreinscritosSeleccionado = ref<CursoDto>({});
provide<Ref<CursoDto>>('cursoPreinscritos', cursoPreinscritosSeleccionado);
provide<Ref<boolean>>('verModalPreinscritos', verModalPreinscritos);

const abrirModalPreinscritos = async (item: CursoDto) => {
  cursoPreinscritosSeleccionado.value = item;
  verModalPreinscritos.value = true;
};

//======== AdmCursoModalFormPreinscripcion ========
const verModalFormPreinscripcion = ref(false);

provide<Ref<boolean>>('verModalFormPreinscripcion', verModalFormPreinscripcion);

const abrirModalFormPreinscripcion = async (item: CursoDto) => {
  verModalFormPreinscripcion.value = true;
};

onMounted(async () => {
  await cargarLista();
});
</script>

<template>
  <div>
    <base-breadcrumb :breadcrumbs="[{ title: 'Administrar cursos', disabled: true }]"></base-breadcrumb>
    <usic-card-base :card-actions="true" :card-title="true" title="Lista de Cursos">
      <template v-slot:title> Lista de cursos Registrados </template>
      <v-data-table
        :headers="encabezadoCeldaTabla"
        :items="listaCurso"
        :items-per-page="50"
        :search="busqueda"
        class="border rounded-md"
        color="primary"
        density="compact"
        loading-text="Cargando... Por favor Espere"
        :loading="cargandoTabla"
        hover
      >
        <template v-slot:top>
          <v-row class="mx-4 mt-4">
            <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify" label="Buscar por palabra clave">
              <template v-slot:append>
                <v-btn class="ml-6" color="success" @click="nuevoCurso()">
                  Registrar Curso
                  <pencil-plus-icon stroke-width="1.5"></pencil-plus-icon>
                </v-btn>
              </template>
            </v-text-field>
          </v-row>
        </template>
        <template v-slot:item="{ item }">
          <tr style="height: 80px">
            <td>{{ item.nombreCurso }}</td>
            <td>
              {{ formatoFecha(item.fechaInicio) }}
            </td>
            <td>
              {{ formatoFecha(item.fechaFin) }}
            </td>
            <td style="width: 40px !important; max-width: 50px">
              <span class="font-weight-bold">Modalidad</span> {{ item.modalidad?.nombre }}
              <hr />
              <span class="font-weight-bold">Nivel</span> {{ item.nivel?.nombre }}
            </td>
            <td>
              <v-chip v-for="turno in item.listaTurnos" color="secondary" variant="flat">
                {{ turno.nombre }}
              </v-chip>
            </td>
            <td>
              <div class="d-flex ga-2 flex-wrap">
                <v-chip class="font-weight-bold chip-primary" color="primary">
                  {{
                    item?.nroInscritosTutores ?? 0
                      ? `${item.nroInscritosTutores} Tutores`
                      : `${item.nroInscritosTutores}
                  Tutor`
                  }}
                </v-chip>
                <v-chip class="font-weight-bold chip-success" color="success">
                  {{
                    item?.nroInscritosMatriculas ?? 0
                      ? `${item.nroInscritosMatriculas} Matriculas`
                      : `${item.nroInscritosMatriculas} Matricula`
                  }}
                </v-chip>
              </div>
            </td>
            <td style="max-width: 266px">
              <v-chip
                v-if="item?.costos?.length == 0"
                class="font-weight-bold mb-1 mr-2"
                color="warning"
                label
                variant="elevated"
                density="compact"
                @click="abrirModalDetalle(item, 1)"
              >
                Falta registrar costos
              </v-chip>
              <v-chip
                v-if="item.nroInscritosTutores == 0"
                class="font-weight-bold mb-1"
                color="warning"
                label
                variant="elevated"
                density="compact"
                @click="abrirModalDetalle(item, 3)"
              >
                Falta registrar tutores
              </v-chip>
              <v-chip
                v-if="!item.plantilla"
                class="font-weight-bold mb-1"
                color="warning"
                label
                variant="elevated"
                density="compact"
                @click="abrirModalDetalle(item, 3)"
              >
                Falta plantilla de certificado estudiante
              </v-chip>
              <v-chip
                v-if="!item.expositor"
                class="font-weight-bold mb-1"
                color="warning"
                label
                variant="elevated"
                density="compact"
                @click="abrirModalDetalle(item, 4)"
              >
                Falta plantilla de certificado tutor
              </v-chip>
              <v-chip
                v-if="compararFecha(item.fechaLimitePreinscripcion)"
                class="font-weight-bold mb-1"
                color="error"
                label
                variant="elevated"
                density="compact"
              >
                Preinscripciones cerradas
              </v-chip>
              <v-chip
                v-if="item.estado === 'ACTIVO'"
                class="font-weight-bold mb-1"
                color="success"
                label
                variant="elevated"
                density="compact"
              >
                Curso Activo
              </v-chip>
              <v-chip
                v-if="item.estado === 'FINALIZADO'"
                class="font-weight-bold mb-1"
                color="error"
                label
                variant="elevated"
                density="compact"
              >
                Curso Finalizado
              </v-chip>
            </td>
            <td class="text-center" style="width: 40px !important">
              <v-menu location="start" open-on-click>
                <template v-slot:activator="{ props }">
                  <v-btn border="1" color="grisOscuro" icon="mdi-dots-vertical" size="small" v-bind="props"></v-btn>
                </template>
                <v-list>
                  <v-list-item @click="abrirModalDetalle(item)">
                    <div class="d-flex align-center ga-2">
                      <v-icon icon="mdi-file-document-edit"></v-icon>
                      Administrar detalles
                    </div>
                  </v-list-item>

                  <v-list-item class="d-flex align-center" :to="'/curso/administrar-InscritoTutores/' + item.idCurso">
                    <div class="d-flex align-center ga-2">
                      <v-icon icon="mdi-account-group"></v-icon>
                      Ver inscritos y tutores
                    </div>
                  </v-list-item>

                  <v-list-item @click="abrirModalPreinscritos(item)">
                    <div class="d-flex align-center ga-2">
                      <v-icon icon="mdi-account-cog"></v-icon>
                      Administrar preinscritos
                    </div>
                  </v-list-item>

                  <v-list-item @click="abrirModalFormPreinscripcion(item)">
                    <div class="d-flex align-center ga-2">
                      <v-icon icon="mdi-file-account"></v-icon>
                      Formulario de preinscripción
                    </div>
                  </v-list-item>

                  <v-list-item @click="abrirModalEditFormulario(item)">
                    <div class="d-flex align-center ga-2">
                      <edit-icon></edit-icon>
                      Editar
                    </div>
                  </v-list-item>

                  <v-list-item @click="deshabilitar(item.idCurso)">
                    <div class="d-flex align-center ga-2">
                      <trash-icon></trash-icon>
                      Deshabilitar
                    </div>
                  </v-list-item>
                </v-list>
              </v-menu>
            </td>
          </tr>
        </template>
      </v-data-table>
    </usic-card-base>

    <!-- MODAL FORMULARIO -->
    <adm-curso-modal-form @formulario-enviado="cargarLista()"></adm-curso-modal-form>
    <adm-curso-modal-form-preinscripcion @formulario-enviado="cargarLista()"></adm-curso-modal-form-preinscripcion>
    <adm-curso-modal-detalle @formulario-enviado="cargarLista()"></adm-curso-modal-detalle>
    <adm-curso-modal-preinscritos @formulario-enviado="cargarLista()"></adm-curso-modal-preinscritos>
  </div>
</template>

<style lang="scss" scoped>
@import '@/assets/scss/variables';

.chip-primary {
  border: 1px solid $primary !important;
}

.chip-warning {
  border: 1px solid $warning !important;
}

.chip-error {
  border: 1px solid $error !important;
}

.chip-success {
  border: 1px solid $success !important;
}
</style>
