<script lang="ts" setup>
import {computed, onMounted, type PropType, ref} from 'vue'
import type {CursoPublicoDto} from "@/model/entity";
import axiosService from "@/service/axiosService";
import imgDefault from '@/assets/images/img_default.png';
import {formatoFechaMesLiteral} from "../../utils/formatos";
import {alertaCargando, alertaErrorPersonalizado} from "@/service/sweetAlertService";
import Swal from "sweetalert2";


// Define el estado del curso usando ref para que sea reactivo
const curso = ref({
  fechaLimitePreinscripcion: '2024-09-01T00:00:00', // Ejemplo de fecha límite
  // Otros datos del curso...
});

// Computed para calcular la fecha de ayer
const fechaAyer = computed(() => {
  const today = new Date();
  const yesterday = new Date(today);
  yesterday.setDate(today.getDate() - 1);
  return yesterday;
});

// Método para verificar si la fecha es válida
const esFechaValida = (fechaLimite) => {
  return new Date(fechaLimite) >= fechaAyer.value;
};

const props = defineProps({
  curso: {
    type: Object as PropType<CursoPublicoDto>,
    required: true
  }
})

const emits = defineEmits({
  'click:img': (retornarAlPadre: { imgUrl: string, curso: CursoPublicoDto, cursoTieneImg: boolean }) => true,
  'click:inscribirme': (retornarAlPadre: { imgUrl: string, curso: CursoPublicoDto, cursoTieneImg: boolean }) => true,
  'click:pagar-certificado': (retornarAlPadre: {
    imgUrl: string,
    curso: CursoPublicoDto,
    cursoTieneImg: boolean
  }) => true
});

const cursoTieneImg = ref(false);
const cargandoImg = ref<boolean>(true);
const imgUrl = ref(imgDefault);

const clickImagen = () => {
  emits('click:img', {
    imgUrl: imgUrl.value,
    curso: props.curso,
    cursoTieneImg: cursoTieneImg.value
  })
}

const clickInscribirme = () => {
  emits('click:inscribirme', {
    imgUrl: imgUrl.value,
    curso: props.curso,
    cursoTieneImg: cursoTieneImg.value
  })
}

const clickPagarCertificado = () => {
  emits('click:pagar-certificado', {
    imgUrl: imgUrl.value,
    curso: props.curso,
    cursoTieneImg: cursoTieneImg.value
  })
}

const descargarFichaTecnica = async () => {
  alertaCargando();
  try {
    const response = await axiosService.get(`curso/ficha-tecnica/${props.curso?.idCurso}`, {
      responseType: 'blob'
    });
    const url = window.URL.createObjectURL(new Blob([response.data]));
    const link = document.createElement('a');
    link.href = url;
    console.log(response.headers)
    const disposition = response.headers['content-disposition'];
    let nombreArchivo = decodeURIComponent(disposition.substring(29, disposition.length));
    link.setAttribute('download', nombreArchivo);
    document.body.appendChild(link);
    link.click();
    link.remove();
  } catch (error) {
    console.log(error)
    await alertaErrorPersonalizado({
      titulo: 'Imposible Continuar',
      mensaje: 'Error al descargar la ficha tecnica, vuelva a intentarlo'
    });
  }
  Swal.close();
}


onMounted(async () => {
  setTimeout(async () => {
    const response = await axiosService.get(`/curso/img/${props.curso?.idCurso}`, {
      responseType: 'blob'
    })

    if (response.status !== 200) {
      cargandoImg.value = false
      return;
    }

    imgUrl.value = URL.createObjectURL(response.data);
    cursoTieneImg.value = true
    cargandoImg.value = false
  }, 2000)
})
</script>

<template>
  <v-card
      :loading="cargandoImg"
      class="mx-auto my-2"
      elevation="4"
      max-width="374"
  >
    <template v-slot:loader="{ isActive }">
      <v-progress-linear
          :active="isActive"
          color="deep-purple"
          height="4"
          indeterminate
      ></v-progress-linear>
    </template>

    <v-img v-ripple :ripple="!cargandoImg" :src="imgUrl" class="cursor-pointer" cover height="300" @click="clickImagen">
      <v-btn border="2" class="position-absolute bottom-0 right-0 mr-2 mb-2 btn-ver" color="grisClaro"
             prepend-icon="mdi-information-variant-circle"><span class="text-none">Ver info</span></v-btn>
    </v-img>

    <v-card-item>
      <v-card-title>{{ props.curso.nombreCurso }}</v-card-title>
    </v-card-item>

    <v-card-text>
      <div class="my-1 text-body-1">
        <v-icon icon="mdi-calendar"></v-icon>
        <span class="font-weight-bold ml-1">Fecha inicio: </span>
        {{ formatoFechaMesLiteral(props.curso.fechaInicio) ?? 'Sin definir' }}
      </div>
      <div class="mb-3 text-body-1">
        <v-icon icon="mdi-calendar"></v-icon>
        <span class="font-weight-bold ml-1">Fecha fin: </span>
        {{ formatoFechaMesLiteral(props.curso.fechaFin) ?? 'Sin definir' }}
      </div>
      <v-divider class="position-absolute left-0 right-0" color="#aaa" thickness="2"></v-divider>

      <h4 class="text-h5 mt-6 mb-1">
        Inscripciones abiertas hasta:
        <span class="text-no-wrap text-body-1 d-block">{{
            formatoFechaMesLiteral(props.curso.fechaLimitePreinscripcion) ?? 'Sin definir'
          }}</span>
      </h4>
      <!--      <v-btn variant="text" density="compact" color="primary" class="text-decoration-underline pl-0 mb-2">Ver ficha tecnica</v-btn>-->
      <a href="javascript:void(0)" class="d-block mb-2" @click="descargarFichaTecnica" ref="linkFichaTecnica">Ver ficha
        técnica</a>
      <v-divider class="position-absolute left-0 right-0" color="#aaa" thickness="2"></v-divider>
    </v-card-text>
    <v-card-actions>
      <v-chip size="default" color="error">
        <v-icon icon="mdi-cancel"></v-icon>
        <span class="ml-2">Inscripciones cerradas</span>
      </v-chip>
      <!--      <v-btn color="primary" variant="elevated" @click="clickPagarCertificado">
              Pagar Certificado
            </v-btn>-->
    </v-card-actions>
  </v-card>
</template>

<style lang="scss" scoped>
@import "@/assets/scss/variables";

.btn-ver {
  border-color: $primary !important;
  color: $primary !important;
  font-weight: bold !important;
}
</style>