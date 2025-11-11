<script lang="ts" setup>
import BaseBreadcrumb from '@/components/shared/BaseBreadcrumb.vue';
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import type { CursoDto, Estado, MatriculaDto, NivelAcademicoDto, PersonaSimpleDto, TutorDto } from '@/model/entity';
import { router } from '@/router/router';
import axiosService from '@/service/axiosService';
import {
  alertaCargando,
  alertaConfirmacionPerzonalizado,
  alertaConfirmar,
  alertaEliminado,
  alertaErrorPersonalizado,
  alertaModificado
} from '@/service/sweetAlertService';
import type { DataTableEncabezadoType, EncabezadoTabType } from '@/types/VuetifyType';
import Swal from 'sweetalert2';
import { inject, ref, type Ref, shallowRef } from 'vue';
import { useDescargarArchivo } from '@/utils/useDescargarArchivo';
import { obtenerFormDataConArchivos } from '@/service/formService';
import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';

const listaPersona = ref<PersonaSimpleDto[]>([]);

const enlace = [
  { title: 'Administrar cursos', disabled: false, to: '/curso/administrar-cursos' },
  { title: 'Participantes', disabled: true }
];
const matricula = ref<MatriculaDto[]>([]);
const idCurso = router.currentRoute.value.params.idCurso;
const curso = ref<CursoDto>({});
const listaTutor = ref<TutorDto[]>([]);
const listaMatricula = ref<MatriculaDto[]>([]);
const busqueda = ref('');
const modalFormularioTutor = ref(false);
const ventanaActual = ref<number>(2);
const modalInscritosTutores = inject<Ref<boolean>>('modalInscritosTutores');
//const personaTutor = ref<PersonaSimpleDto>({});
type DropzoneFile = { id: number; file: File };
type PersonaDtoFile = PersonaSimpleDto & { curriculumPdf: DropzoneFile[] };
const personaTutor = ref<PersonaDtoFile>({});

const personaMatricula = ref<PersonaSimpleDto>({});
const page = ref({ title: 'Administrar Tutor' });
const modalFormularioMatriculado = ref(false);
const listaNivelAcademicoDto = ref<NivelAcademicoDto[]>([]);
const breadcrumbs = shallowRef([
  {
    title: `Administrar Tutor`,
    disabled: true
  }
]);

// ================= METODOS INICIALES ===============
async function cargarCurso() {
  try {
    const response = await axiosService.get<CursoDto>(`/api/curso/${idCurso}`);
    if (response.status !== 200) {
      return;
    }
    curso.value = response.data;
    for (const persona of listaPersona.value) {
      console.log(persona);
    }
  } catch (error) { }
}

async function cargarListaNivelAcademico() {
  const response = await axiosService.get<NivelAcademicoDto[]>(`/api/nivel-academico`);
  if (response.status !== 200) {
    return;
  }
  listaNivelAcademicoDto.value = response.data;
}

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

async function cargarListaTutor() {
  const response = await axiosService.get<TutorDto[]>(`/api/tutor/listaTutoresCurso/${idCurso}`);
  if (response.status !== 200) {
    return;
  }
  listaTutor.value = response.data.map((tutor) => {
    return {
      ...tutor,
      nombreCompleto: `${tutor.personaDto?.nombre} ${tutor.personaDto?.paterno} ${tutor.personaDto?.materno}`
    };
  });
}

async function cargarListaMatricula() {
  const response = await axiosService.get<MatriculaDto[]>(`/api/matricula/listaMatriculaIdCurso/${idCurso}`);
  if (response.status !== 200) {
    return;
  }

  listaMatricula.value = response.data.map((matricula) => {
    return {
      ...matricula,
      nombreCompleto: `${matricula.personaDto?.nombre} ${matricula.personaDto?.paterno} ${matricula.personaDto?.materno}`
    };
  });
}

async function descargarExcelInscritos(id?: any) {
  alertaCargando();
  try {
    const response = await axiosService.get('/api/matricula/curso/' + id + '/excel', {
      responseType: 'blob'
    });
    const url = window.URL.createObjectURL(new Blob([response.data]));
    const link = document.createElement('a');
    link.href = url;
    const disposition = response.headers['content-disposition'];
    let nombreArchivo = decodeURIComponent(disposition.substring(29, disposition.length));
    link.setAttribute('download', nombreArchivo); // Nombre del archivo de descarga
    document.body.appendChild(link);
    link.click();
    link.remove();
  } catch (error) {
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el excel, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function descargarPdfInscritos() {
  await useDescargarArchivo({
    url: `/api/matricula/reporte/matriculados-por-curso/${idCurso}`,
    formato: 'pdf'
  });
}

// ============= METODOS DEL CURSO ===============

async function generarCertificadoSoloNombre() {
  const confirmar = await alertaConfirmar({
    titulo: 'Generar certificado para matriculados',
    mensaje: '¿Esta seguro que desea continuar esta acción?',
    botonConfirmarTexto: 'Si, Continuar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/matricula/generar-certificado/${idCurso}?datos=true`);
  if (response.data === 'Certificados Generados con Exito!') {
    cargarLista();
    alertaConfirmacionPerzonalizado({
      titulo: 'Operación Completa',
      mensaje: 'Se han generado los certificados con éxito'
    });
    return;
  } else {
    alertaErrorPersonalizado({
      titulo: 'Error en la operación',
      mensaje: response.data
    });
  }
  if (response.status !== 204) {
    console.log('ERRROR 200');
    return;
  }
  cargarLista();
  alertaConfirmacionPerzonalizado({
    titulo: 'Operación Completa',
    mensaje: 'Se han generado los certificados con éxito'
  });
}

async function generarCertificado() {
  const confirmar = await alertaConfirmar({
    titulo: 'Generar certificado para matriculados',
    mensaje: '¿Esta seguro que desea continuar esta acción?',
    botonConfirmarTexto: 'Si, Continuar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/matricula/generar-certificado/${idCurso}`);
  if (response.data === 'Certificados Generados con Exito!') {
    cargarLista();
    alertaConfirmacionPerzonalizado({
      titulo: 'Operación Completa',
      mensaje: 'Se han generado los certificados con éxito'
    });
    return;
  } else {
    alertaErrorPersonalizado({
      titulo: 'Error en la operación',
      mensaje: response.data
    });
  }
  if (response.status !== 204) {
    console.log('ERRROR 200');
    return;
  }
  cargarLista();
  alertaConfirmacionPerzonalizado({
    titulo: 'Operación Completa',
    mensaje: 'Se han generado los certificados con éxito'
  });
}

async function generarCertificadoTutor() {
  const confirmar = await alertaConfirmar({
    titulo: 'Generar certificado para tutor',
    mensaje: '¿Esta seguro que desea continuar esta acción?',
    botonConfirmarTexto: 'Si, Continuar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/tutor/generar-tutor/${idCurso}`);
  if (response.data === 'Certificados Generados con Exito!') {
    cargarLista();
    alertaConfirmacionPerzonalizado({
      titulo: 'Operación Completa',
      mensaje: 'Se han generado los certificados con éxito'
    });
    return;
  } else {
    alertaErrorPersonalizado({
      titulo: 'Error en la operación',
      mensaje: response.data
    });
  }
  if (response.status !== 204) {
    console.log('ERRROR 200');
    return;
  }
  cargarLista();
  alertaConfirmacionPerzonalizado({
    titulo: 'Operación Completa',
    mensaje: 'Se han generado los certificados con éxito'
  });
}

async function generarCertificadoTutorSoloNombre() {
  const confirmar = await alertaConfirmar({
    titulo: 'Generar certificado para tutor',
    mensaje: '¿Esta seguro que desea continuar esta acción?',
    botonConfirmarTexto: 'Si, Continuar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/tutor/generar-tutor/${idCurso}?datos=true`);
  if (response.data === 'Certificados Generados con Exito!') {
    cargarLista();
    alertaConfirmacionPerzonalizado({
      titulo: 'Operación Completa',
      mensaje: 'Se han generado los certificados con éxito'
    });
    return;
  } else {
    alertaErrorPersonalizado({
      titulo: 'Error en la operación',
      mensaje: response.data
    });
  }
  if (response.status !== 204) {
    console.log('ERRROR 200');
    return;
  }
  alertaConfirmacionPerzonalizado({
    titulo: 'Operación Completa',
    mensaje: 'Se han generado los certificados con éxito'
  });
}

async function enviarMensajeTodos() {
  const confirmar = await alertaConfirmar({
    titulo: 'Enviar Certificados y Notificaciones',
    mensaje: '¿Está seguro de enviar los certificados y notificaciones todos los matriculados?',
    botonConfirmarTexto: 'Sí, Enviar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/matricula/curso/${idCurso}/enviar-correos-matriculados`);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  await alertaConfirmacionPerzonalizado({
    titulo: 'Enviado',
    mensaje: 'La operación se completó con éxito.'
  });
}

async function finalizarCurso() {
  const confirmar = await alertaConfirmar({
    titulo: 'Finalizar Curso',
    mensaje: '¿Está seguro que desea finalizar este curso?',
    botonConfirmarTexto: 'Sí, Finalizar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/curso/finalizar/${idCurso}`);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarCurso();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Enviado',
    mensaje: response.data
  });
}

async function habilitarCurso() {
  const confirmar = await alertaConfirmar({
    titulo: 'Habilitar Curso',
    mensaje: '¿Está seguro que desea habilitar este curso?',
    botonConfirmarTexto: 'Sí, Habilitar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get(`/api/curso/habilitar/${idCurso}`);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarCurso();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Enviado',
    mensaje: response.data
  });
}

// ============= METODOS DE TUTORES ==================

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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el curriculum, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function descargarCertificadoTutor(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/api/tutor/verCertificado/${idCurso}/` + id, {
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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el certificado, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function descargarComprobanteMatriculacion(idMatricula?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/api/matricula/reporte/comprobante-matriculacion/` + idMatricula, {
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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el comprobante de matriculacion, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function descargarCertificadoTutorSinPlantilla(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/api/tutor/verCertificadoSinPlantilla/${idCurso}/` + id, {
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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el certificado, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function eliminarTutor(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Eliminar Registro',
    mensaje: '¿Esta seguro de eliminar este tutor del curso?',
    botonConfirmarTexto: 'Si, Eliminar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.delete('/api/tutor/' + id);
  if (response.data === 'eliminado') {
    cargarListaTutor();
    alertaEliminado();
  }
  if (response.status !== 200) {
    console.log('ERRROR 200');
    return;
  }
}

function abrirModalFormularioTutor(person?: PersonaSimpleDto, tutor?: TutorDto) {
  personaTutor.value = person as PersonaSimpleDto;
  personaTutor.value.nivelAcademicoDto = tutor?.nivelAcademicoDto;
  personaTutor.value.tutorPersona = tutor;
  modalFormularioTutor.value = true;
}

async function enviarDatosTutor() {
  alertaCargando();

  const dto = Object.assign({}, personaTutor.value);

  //const archivos = [{ requestPart: 'filePdf', file: personaTutor.value.curriculumPdf[0].file }];
  const archivos =
    personaTutor.value.curriculumPdf && personaTutor.value.curriculumPdf[0]
      ? [{ requestPart: 'filePdf', file: personaTutor.value.curriculumPdf[0].file }]
      : [];
  //const dto = Object.assign({}, personaTutor.value);
  delete dto.tutorPersona?.personaDto;
  const formData = obtenerFormDataConArchivos<PersonaDtoFile>(archivos, dto);

  const response = await axiosService.post('/api/tutor/modificarPersonaTutor', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  });
  //const response = await axiosService.post(`/api/tutor/modificarPersonaTutor`, dto);

  if (response.status !== 200) {
    await alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: 'Error al guardar los cambios' });
    return;
  }
  cargarListaTutor();
  alertaModificado();
  personaTutor.value = {} as PersonaSimpleDto;
  modalFormularioTutor.value = false;
}

// ============= METODOS DE MATRICULADOS ===============

async function aprobarMatriculado(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Aprobar Matriculado',
    mensaje: '¿Está seguro de aprobar este matriculado?',
    botonConfirmarTexto: 'Sí, Aprobar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/aprobar/' + id);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarListaMatricula();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Realizado',
    mensaje: response.data
  });
}

async function reprobarMatriculado(id?: number) {
  const confirmado = await alertaConfirmar({
    titulo: 'Reprobar Matriculado',
    mensaje: '¿Está seguro de reprobar este matriculado?',
    botonConfirmarTexto: 'Sí, Reprobar'
  });

  if (!confirmado) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/reprobar/' + id);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarListaMatricula();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Realizado',
    mensaje: response.data
  });
}

async function vetarMatriculado(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Vetar Matriculado',
    mensaje: '¿Está seguro de vetar este matriculado?',
    botonConfirmarTexto: 'Sí, Vetar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/vetar/' + id);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarListaMatricula();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Realizado',
    mensaje: response.data
  });
}

async function reatmitirMatriculado(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Reatmitir Matriculado',
    mensaje: '¿Está seguro de reatmitir este matriculado?',
    botonConfirmarTexto: 'Sí, Reatmitir'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/reatmitir/' + id);
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarListaMatricula();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Realizado',
    mensaje: response.data
  });
}

async function notificarReprobado(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Notificar Reprobado',
    mensaje: '¿Está seguro de enviar un mensaje de notificación al reprobado?',
    botonConfirmarTexto: 'Sí, Enviar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/' + id + '/email-reprobado-individual');
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  cargarListaMatricula();
  await alertaConfirmacionPerzonalizado({
    titulo: 'Enviado',
    mensaje: 'La operación se completó con éxito.'
  });
}

async function enviarCertificaco(id?: number) {
  const confirmar = await alertaConfirmar({
    titulo: 'Enviar Certificado',
    mensaje: '¿Está seguro de enviar el certificado a este matriculado?',
    botonConfirmarTexto: 'Sí, Enviar'
  });
  if (!confirmar) return;
  alertaCargando();
  const response = await axiosService.get('/api/matricula/' + id + '/email-certificado-individual');
  if (response.status !== 200) {
    console.log('ERROR ' + response.status);
    return;
  }
  await alertaConfirmacionPerzonalizado({
    titulo: 'Enviado',
    mensaje: 'La operación se completó con éxito.'
  });
}

async function descargarCertificado(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/matricula/descargarCertificado/${idCurso}/` + id, {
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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el certificado, vuelva a intentarlo'
    });
  }
  Swal.close();
}

async function descargarCertificadoSinPlantilla(id?: number) {
  alertaCargando();
  try {
    const response = await axiosService.get(`/api/matricula/verCertificadoSinPlantilla/${idCurso}/` + id, {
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
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar el certificado, vuelva a intentarlo'
    });
  }
  Swal.close();
}

function abrirModalFormularioMatriculado(person?: PersonaSimpleDto, matricula?: MatriculaDto) {
  personaMatricula.value = person as PersonaSimpleDto;
  personaMatricula.value.nivelAcademicoDto = matricula?.nivelAcademicoDto;
  personaMatricula.value.matricula = matricula;
  modalFormularioMatriculado.value = true;
}

async function enviarDatosMatriculado() {
  alertaCargando();

  const dto = Object.assign({}, personaMatricula.value);
  delete dto.matricula?.personaDto;
  delete dto.matricula?.fechaMatricula;
  delete dto.matricula?.horaMatriculacion;
  const response = await axiosService.post(`/api/matricula/modificarPersonaMatricula`, dto);

  if (response.status !== 200) {
    await alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: 'Error al guardar los cambios' });
    return;
  }
  cargarListaMatricula();
  alertaModificado();
  personaMatricula.value = {} as PersonaSimpleDto;
  modalFormularioMatriculado.value = false;
}

// ============== TABLAS DE REGISTROS =====================

const listaEncabezadoTab: EncabezadoTabType[] = [
  { titulo: 'Tutores', mdiIcon: 'mdi-school', ventana: 1 },
  { titulo: 'Matriculados', mdiIcon: 'mdi-school', ventana: 2 }
];

const encabezadoCeldaTabla: DataTableEncabezadoType<TutorDto>[] = [
  { title: 'Nombre Completo', key: 'nombreCompleto', align: 'center' },
  { title: 'CI', key: 'personaDto.ci', align: 'center' },
  { title: 'Correo', key: 'personaDto.correo', align: 'center' },
  { title: 'Telefono', key: 'personaDto.telefono', align: 'center' },
  { title: 'Direccion', key: 'personaDto.direccion', align: 'center' },
  { title: 'Nivel Académico', key: 'nivelAcademicoDto.nivel', align: 'center' },
  { title: 'Operaciones', key: 'idTutor', align: 'center' }
];

const encabezadoCeldaTablaMatricula: DataTableEncabezadoType<MatriculaDto>[] = [
  { title: 'Nombre Completo', key: 'nombreCompleto', align: 'center' },
  { title: 'CI', key: 'personaDto.ci', align: 'center' },
  { title: 'Correo', key: 'personaDto.correo', align: 'center' },
  { title: 'Telefono', key: 'personaDto.telefono', align: 'center' },
  { title: 'Direccion', key: 'personaDto.direccion', align: 'center' },
  { title: 'Nivel Académico', key: 'nivelAcademicoDto.nivel', align: 'center' },
  { title: 'Estado', key: 'estado', align: 'center' },
  { title: 'Operaciones', key: 'idMatricula', align: 'center' }
];

function evaluarEstadoColor(estado?: string): string {
  if (estado === 'APROBADO') {
    return 'success';
  }
  if (estado === 'REPROBADO') {
    return 'error';
  }
  if (estado === 'ADMITIDO') {
    return 'primary';
  }
  if (estado === 'VETADO') {
    return 'secondary';
  }
  return 'light' as string;
}

function mostrarBotonAprobar(estado?: Estado): boolean {
  if (estado === 'REPROBADO') {
    return true;
  }
  if (estado === 'ADMITIDO') {
    return true;
  }
  return false as boolean;
}

function mostrarBotonNotificarReprobado(estado?: Estado): boolean {
  if (estado === 'REPROBADO') {
    return true;
  }

  return false as boolean;
}

function mostrarBotonReprobar(estado?: Estado): boolean {
  if (estado === 'APROBADO') {
    return true;
  }
  if (estado === 'ADMITIDO') {
    return true;
  }
  return false as boolean;
}

function mostrarBotonVetar(estado?: Estado): boolean {
  if (estado === 'APROBADO') {
    return true;
  }
  if (estado === 'REPROBADO') {
    return true;
  }
  if (estado === 'ADMITIDO') {
    return true;
  }
  return false as boolean;
}

function mostrarBotonReadmitir(estado?: Estado): boolean {
  if (estado === 'VETADO') {
    return true;
  }
  return false as boolean;
}

function mostrarBotonVerCertificado(estado?: Estado, certificado?: string): boolean {
  return estado === 'APROBADO' && !!certificado?.trim();
}

function mostrarBotonVerCertificadoTutor(certificado?: string): boolean {
  return !!certificado?.trim();
}

function mostrarBotonVerComprobante(comprobante?: string): boolean {
  return !!comprobante?.trim();
}

function iniciar() {
  cargarCurso();
  cargarListaNivelAcademico();
  cargarListaTutor();
  cargarListaMatricula();
}

iniciar();
</script>
<template>
  <div>
    <base-breadcrumb :breadcrumbs="enlace"></base-breadcrumb>
    <div class="text-center">
      <v-btn color="success" prepend-icon="$vuetify" @click="habilitarCurso()" v-show="curso.estado === 'FINALIZADO'"
        stacked>
        Habilitar Curso
      </v-btn>
      <v-btn color="error" prepend-icon="$vuetify" @click="finalizarCurso()" v-show="curso.estado === 'ACTIVO'" stacked>
        Finalizar Curso
      </v-btn>
      <v-btn color="primary" stacked @click="generarCertificado()">
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none"
          stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
          class="icon icon-tabler icons-tabler-outline icon-tabler-file-certificate">
          <path stroke="none" d="M0 0h24v24H0z" fill="none" />
          <path d="M14 3v4a1 1 0 0 0 1 1h4" />
          <path d="M5 8v-3a2 2 0 0 1 2 -2h7l5 5v11a2 2 0 0 1 -2 2h-5" />
          <path d="M6 14m-3 0a3 3 0 1 0 6 0a3 3 0 1 0 -6 0" />
          <path d="M4.5 17l-1.5 5l3 -1.5l3 1.5l-1.5 -5" />
        </svg>
        Generar Certificado
      </v-btn>
      <v-btn color="primary" @click="generarCertificadoSoloNombre()" stacked>
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none"
          stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
          class="icon icon-tabler icons-tabler-outline icon-tabler-file-certificate">
          <path stroke="none" d="M0 0h24v24H0z" fill="none" />
          <path d="M14 3v4a1 1 0 0 0 1 1h4" />
          <path d="M5 8v-3a2 2 0 0 1 2 -2h7l5 5v11a2 2 0 0 1 -2 2h-5" />
          <path d="M6 14m-3 0a3 3 0 1 0 6 0a3 3 0 1 0 -6 0" />
          <path d="M4.5 17l-1.5 5l3 -1.5l3 1.5l-1.5 -5" />
        </svg>
        Generar Certificado S/N
      </v-btn>
      <v-btn color="primary" @click="generarCertificadoTutor()" stacked>
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none"
          stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
          class="icon icon-tabler icons-tabler-outline icon-tabler-file-certificate">
          <path stroke="none" d="M0 0h24v24H0z" fill="none" />
          <path d="M14 3v4a1 1 0 0 0 1 1h4" />
          <path d="M5 8v-3a2 2 0 0 1 2 -2h7l5 5v11a2 2 0 0 1 -2 2h-5" />
          <path d="M6 14m-3 0a3 3 0 1 0 6 0a3 3 0 1 0 -6 0" />
          <path d="M4.5 17l-1.5 5l3 -1.5l3 1.5l-1.5 -5" />
        </svg>
        Generar Certificado Tutor
      </v-btn>
      <v-btn color="primary" @click="generarCertificadoTutorSoloNombre()" stacked>
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none"
          stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
          class="icon icon-tabler icons-tabler-outline icon-tabler-file-certificate">
          <path stroke="none" d="M0 0h24v24H0z" fill="none" />
          <path d="M14 3v4a1 1 0 0 0 1 1h4" />
          <path d="M5 8v-3a2 2 0 0 1 2 -2h7l5 5v11a2 2 0 0 1 -2 2h-5" />
          <path d="M6 14m-3 0a3 3 0 1 0 6 0a3 3 0 1 0 -6 0" />
          <path d="M4.5 17l-1.5 5l3 -1.5l3 1.5l-1.5 -5" />
        </svg>
        Generar Certificado Tutor S/N
      </v-btn>
      <v-btn color="success" @click="enviarMensajeTodos()" stacked>
        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none"
          stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
          class="icon icon-tabler icons-tabler-outline icon-tabler-mail-fast">
          <path stroke="none" d="M0 0h24v24H0z" fill="none" />
          <path d="M3 7h3" />
          <path d="M3 11h2" />
          <path
            d="M9.02 8.801l-.6 6a2 2 0 0 0 1.99 2.199h7.98a2 2 0 0 0 1.99 -1.801l.6 -6a2 2 0 0 0 -1.99 -2.199h-7.98a2 2 0 0 0 -1.99 1.801z" />
          <path d="M9.8 7.5l2.982 3.28a3 3 0 0 0 4.238 .202l3.28 -2.982" />
        </svg>
        Enviar Certificados a Matriculados
      </v-btn>
    </div>
    <usic-card-base :card-actions="true" :card-title="true" title="Participantes del Curso">
      <v-tabs v-model="ventanaActual" align-tabs="center" slider-color="primary" stacked>
        <v-tab :value="encabezadoTab.ventana" :key="index" v-for="(encabezadoTab, index) in listaEncabezadoTab"
          color="primary">
          <v-icon :icon="encabezadoTab.mdiIcon"></v-icon>
          {{ encabezadoTab.titulo }}
        </v-tab>
      </v-tabs>
      <v-tabs-window v-model="ventanaActual" class="pt-4">
        <v-tabs-window-item :value="1">
          <usic-card-base :card-actions="true" :card-title="true" title="Lista de Tutores Registrados">
            <v-data-table :headers="encabezadoCeldaTabla" :items="listaTutor" :items-per-page="50" :search="busqueda"
              class="border rounded-md">
              <template v-slot:top>
                <v-row class="mx-4 mt-4">
                  <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify"
                    label="Buscar por palabra clave">
                  </v-text-field>
                </v-row>
              </template>
              <template v-slot:item.idTutor="{ item }">
                <v-menu location="start" open-on-hover>
                  <template v-slot:activator="{ props }">
                    <v-btn border="1" color="grisOscuro" icon="mdi-dots-vertical" size="small" v-bind="props"></v-btn>
                  </template>
                  <v-list>
                    <v-list-item @click="abrirModalFormularioTutor(item.personaDto, item)"
                      v-show="curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <edit-icon></edit-icon>
                        Editar datos
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarCertificadoTutor(item.idTutor)"
                      v-show="mostrarBotonVerCertificadoTutor(item.certificado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-file-certificate"></i>
                        Ver certificado
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarCertificadoTutorSinPlantilla(item.idTutor)"
                      v-show="mostrarBotonVerCertificadoTutor(item.certificado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-file-certificate-outline"></i>
                        Ver certificado sin plantilla
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarMonografiaPDF(item.idTutor)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-file-account"></i>
                        Ver curriculum
                      </div>
                    </v-list-item>
                    <v-list-item @click="eliminarTutor(item.idTutor)" v-show="curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-account-off"></i>
                        Eliminar tutor
                      </div>
                    </v-list-item>
                  </v-list>
                </v-menu>
              </template>
            </v-data-table>
          </usic-card-base>
        </v-tabs-window-item>
        <v-tabs-window-item :value="2">
          <usic-card-base :card-actions="true" :card-title="true" title="Lista de Matriculados">
            <v-data-table :headers="encabezadoCeldaTablaMatricula" :items="listaMatricula" :items-per-page="50"
              :search="busqueda" class="border rounded-md">
              <template v-slot:top>
                <v-row class="mx-4 mt-4">
                  <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify"
                    label="Buscar por palabra clave">
                    <template v-slot:append>
                      <v-btn variant="tonal" color="success" append-icon="mdi-microsoft-excel" class="btn-success mr-2"
                        @click="descargarExcelInscritos(idCurso)">
                        Excel
                      </v-btn>
                      <v-btn variant="tonal" color="error" append-icon="mdi-file-document" class="btn-error"
                        @click="descargarPdfInscritos(idCurso)">
                        Pdf
                      </v-btn>
                    </template>
                  </v-text-field>
                </v-row>
              </template>
              <template v-slot:item.estado="{ item }">
                <v-chip :class="evaluarEstadoColor(item.estado)" :color="evaluarEstadoColor(item.estado)">
                  {{ item.estado }}
                </v-chip>
              </template>
              <template v-slot:item.idMatricula="{ item }">
                <v-menu location="start" open-on-hover>
                  <template v-slot:activator="{ props }">
                    <v-btn border="1" color="grisOscuro" icon="mdi-dots-vertical" size="small" v-bind="props"></v-btn>
                  </template>
                  <v-list>
                    <v-list-item @click="abrirModalFormularioMatriculado(item.personaDto, item)"
                      v-show="curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-account-edit"></i>
                        Editar datos
                      </div>
                    </v-list-item>
                    <v-list-item @click="aprobarMatriculado(item.idMatricula)"
                      v-show="mostrarBotonAprobar(item.estado) && curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-checkbox-marked-outline"></i>
                        <span>Aprobar</span>
                      </div>
                    </v-list-item>
                    <v-list-item @click="reprobarMatriculado(item.idMatricula)"
                      v-show="mostrarBotonReprobar(item.estado) && curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-close-box-outline"></i>
                        Reprobar
                      </div>
                    </v-list-item>
                    <v-list-item @click="vetarMatriculado(item.idMatricula)"
                      v-show="mostrarBotonVetar(item.estado) && curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-account-off"></i>
                        Vetar
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarComprobanteMatriculacion(item.idMatricula)"
                      v-show="mostrarBotonVetar(item.estado) && curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-card-bulleted-outline"></i>
                        Comprobante
                      </div>
                    </v-list-item>
                    <v-list-item @click="reatmitirMatriculado(item.idMatricula)"
                      v-show="mostrarBotonReadmitir(item.estado) && curso.estado === 'ACTIVO'">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-account-convert"></i>
                        Reatmitir
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarCertificado(item.idMatricula)"
                      v-show="mostrarBotonVerCertificado(item.estado, item.certificado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-file-certificate"></i>
                        Ver certificado
                      </div>
                    </v-list-item>
                    <v-list-item @click="descargarCertificadoSinPlantilla(item.idMatricula)"
                      v-show="mostrarBotonVerCertificado(item.estado, item.certificado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-file-certificate-outline"></i>
                        Ver certificado sin plantilla
                      </div>
                    </v-list-item>
                    <v-list-item @click="enviarCertificaco(item.idMatricula)"
                      v-show="mostrarBotonVerCertificado(item.estado, item.certificado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-email-seal-outline"></i>
                        Enviar certificado
                      </div>
                    </v-list-item>
                    <v-list-item @click="notificarReprobado(item.idMatricula)"
                      v-show="mostrarBotonNotificarReprobado(item.estado)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-email-arrow-right"></i>
                        Notificar reprobado
                      </div>
                    </v-list-item>
                    <v-list-item @click="" v-show="mostrarBotonVerComprobante(item.matriculaComprobante)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-image-search-outline"></i>
                        Ver comprobante de pago del Curso
                      </div>
                    </v-list-item>
                    <v-list-item @click="" v-show="mostrarBotonVerComprobante(item.certificadoComprobante)">
                      <div class="d-flex align-center ga-2">
                        <i style="font-size: 25px" class="mdi mdi-image-search-outline"></i>
                        Ver comprobante de pago del Certificado
                      </div>
                    </v-list-item>
                  </v-list>
                </v-menu>
              </template>
            </v-data-table>
          </usic-card-base>
        </v-tabs-window-item>
      </v-tabs-window>
    </usic-card-base>

    <!-- MODAL FORMULARIO TUTOR -->
    <v-dialog v-model="modalFormularioTutor" :persistent="true" :scrollable="true" max-width="1200">
      <v-card class="pb-6">
        <v-card-item class="bg-error pb-2">
          <div class="d-flex justify-space-between flex-nowrap align-center">
            <div class="flex-shrink-1">
              <v-card-title class="text-wrap text-h4"> DATOS GENERALES DEL TUTOR </v-card-title>
              <v-card-subtitle class="text-wrap"> Lea detenidamente las instrucciónes. </v-card-subtitle>
            </div>
            <div class="ml-auto flex-shrink-0">
              <v-btn icon variant="text" @click="modalFormularioTutor = false">
                <XIcon width="20" />
              </v-btn>
            </div>
          </div>
        </v-card-item>
        <v-card-item>
          <v-col class="pb-0" cols="6" lg="6" md="6" sm="12"> </v-col>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
              <v-text-field label="Cedula de Identidad" v-model="personaTutor.ci" v-uppercase counter maxlength="50"
                type="number" persistent-counter placeholder="--Introduzca el carnet de identidad--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
              <v-text-field label="Nombres:" v-model="personaTutor.nombre" v-uppercase counter maxlength="150"
                persistent-counter placeholder="--Introduzca nombre--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Apellido Paterno:" v-model="personaTutor.paterno" v-uppercase counter maxlength="150"
                persistent-counter placeholder="--Introduzca el apellido paterno--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Apellido Materno:" v-model="personaTutor.materno" v-uppercase counter maxlength="150"
                persistent-counter placeholder="--Introduzca el apellido materno--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Teléfono:" v-model="personaTutor.telefono" v-uppercase counter maxlength="50"
                type="number" persistent-counter placeholder="--Introduzca el numero de contacto--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Correo:" v-model="personaTutor.correo" v-uppercase counter maxlength="150"
                type="email" persistent-counter placeholder="--Introduzca el correo email vigente--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-textarea label="Dirección:" v-model="personaTutor.direccion" v-uppercase counter maxlength="250"
                persistent-counter placeholder="--Introduzca la dirección de domicilio--"></v-textarea>
            </v-col>
            <v-col cols="6">
              <v-autocomplete v-model="personaTutor.nivelAcademicoDto" :items="listaNivelAcademicoDto"
                :item-title="(item: NivelAcademicoDto) => `${item.nivel}`"
                placeholder="Debe seleccionar un grado académico" label="Grados académicos" return-object>
              </v-autocomplete>
            </v-col>
          </v-row>
          <v-row>
            <v-col cols="12" lg="12" md="12" sm="12" xs="12">
              <vue3-dropzone v-model="personaTutor.curriculumPdf" height="260px" v-ripple :showSelectButton="false"
                :accept="['application/pdf']">
                <template v-slot:placeholder-img>
                  <v-icon icon="mdi-file-pdf-box" :size="60" color="muted"></v-icon>
                </template>
                <template v-slot:title>
                  <div class="text-center mb-4">Arrastra y suelta el curriculum vitae en PDF</div>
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
          <div class="d-flex justify-end pb-2">
            <v-btn append-icon="mdi-send" color="primary" @click="enviarDatosTutor()"> Enviar </v-btn>
          </div>
        </v-card-item>
      </v-card>
    </v-dialog>

    <!-- MODAL FORMULARIO MATRICULADO -->
    <v-dialog v-model="modalFormularioMatriculado" :persistent="true" :scrollable="true" max-width="1200">
      <v-card class="pb-6">
        <v-card-item class="bg-error pb-2">
          <div class="d-flex justify-space-between flex-nowrap align-center">
            <div class="flex-shrink-1">
              <v-card-title class="text-wrap text-h4"> DATOS GENERALES DEL MATRICULADO </v-card-title>
              <v-card-subtitle class="text-wrap"> Lea detenidamente las instrucciónes. </v-card-subtitle>
            </div>
            <div class="ml-auto flex-shrink-0">
              <v-btn icon variant="text" @click="modalFormularioMatriculado = false">
                <XIcon width="20" />
              </v-btn>
            </div>
          </div>
        </v-card-item>
        <v-card-item>
          <v-col class="pb-0" cols="6" lg="6" md="6" sm="12"> </v-col>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
              <v-text-field label="Cedula de Identidad" v-model="personaMatricula.ci" v-uppercase counter maxlength="50"
                type="number" persistent-counter placeholder="--Introduzca el carnet de identidad--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
              <v-text-field label="Nombres:" v-model="personaMatricula.nombre" v-uppercase counter maxlength="150"
                persistent-counter placeholder="--Introduzca nombre--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Apellido Paterno:" v-model="personaMatricula.paterno" v-uppercase counter
                maxlength="150" persistent-counter placeholder="--Introduzca el apellido paterno--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Apellido Materno:" v-model="personaMatricula.materno" v-uppercase counter
                maxlength="150" persistent-counter placeholder="--Introduzca el apellido materno--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Teléfono:" v-model="personaMatricula.telefono" v-uppercase counter maxlength="50"
                type="number" persistent-counter placeholder="--Introduzca el numero de contacto--"></v-text-field>
            </v-col>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-text-field label="Correo:" v-model="personaMatricula.correo" v-uppercase counter maxlength="150"
                type="email" persistent-counter placeholder="--Introduzca el correo email vigente--"></v-text-field>
            </v-col>
          </v-row>
          <v-row>
            <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
              <v-textarea label="Dirección:" v-model="personaMatricula.direccion" v-uppercase counter maxlength="250"
                persistent-counter placeholder="--Introduzca la dirección de domicilio--"></v-textarea>
            </v-col>
            <v-col cols="6">
              <v-autocomplete v-model="personaMatricula.nivelAcademicoDto" :items="listaNivelAcademicoDto"
                :item-title="(item: NivelAcademicoDto) => `${item.nivel}`"
                placeholder="Debe seleccionar un grado académico" label="Grados académicos" return-object>
              </v-autocomplete>
            </v-col>
          </v-row>
        </v-card-item>
        <v-divider></v-divider>
        <v-card-item class="pb-2">
          <div class="d-flex justify-end pb-2">
            <v-btn append-icon="mdi-send" color="primary" @click="enviarDatosMatriculado()"> Enviar </v-btn>
          </div>
        </v-card-item>
      </v-card>
    </v-dialog>
  </div>
</template>
<style scoped lang="scss">
@import '@/assets/scss/variables';

.hoverDrop:hover {
  cursor: pointer;
  background-color: rgb(226, 226, 226);
}

.btn-success {
  border: 1px solid $success !important;
}

.btn-error {
  border: 1px solid $error !important;
}
</style>
