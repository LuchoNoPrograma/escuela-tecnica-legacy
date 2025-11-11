<script lang="ts" setup>
import {onMounted, ref} from 'vue';
import wordwrap from 'wordwrapjs'
import axiosService from "@/service/axiosService";
import {colores} from "@/theme/colores";
import UsicCardBase from "@/components/shared/UsicCardBase.vue";

type Estadisticas = { nroMatriculas: string, curso: string, gestion: string }

const series = ref<any[]>([]);
const chartOptions = ref({
  chart: {
    type: 'bar',
    toolbar: {
      export: {
        png: {
          filename: 'GRÁFICO DE MATRICULADOS EN CURSOS',
        }
      }
    },
    width: '100%'
  },
  colors: [colores.azulCobalto, colores.error],
  plotOptions: {
    bar: {
      barHeight: '50%',
      horizontal: true,
    },
  },
  tooltip: {
    x: {
      show: false
    }
  },
  xaxis: {
    lines: {
      show: true
    },
    title: {
      text: 'Estudiantes matriculados'
    }
  },
  yaxis: {
    labels: {
      rotate: 0,
      show: true,
      position: 'bottom',
      maxWidth: 320,
      style: {
        fontSize: '10px',
      }
    },
    title: {
      text: 'Cursos'
    }
  },
});

const ajustarTexto = (texto: string) => {
  return wordwrap.wrap(texto, {width: 32}).split('\n');
}

const obtenerTotal = (arreglo: any[]) => {
  return arreglo?.reduce((total: number, dato: any) => total + dato.y, 0);
}

//===== LOGICA DE SELECCIONES ======
const gestionMatriculas = ref<number>(new Date().getFullYear());
const apexChart = ref(null)
onMounted(async () => {
  const response = await axiosService.get<Estadisticas[]>('/estadistica/matriculas-por-curso/' + gestionMatriculas.value);
  series.value = [{
    name: 'Matriculados',
    data: response.data.map(dato => {
      return ({x: ajustarTexto(dato.curso), y: parseInt(dato.nroMatriculas)})
    })
  }]
})

const descargarPng = () => {
  const chart = document.querySelector("#grafico-matriculas-por-curso");
  const exportPngItemEl: any = chart.querySelector(".apexcharts-menu-item.exportPNG");
  exportPngItemEl?.click();
}
</script>

<template>
  <usic-card-base title="Matriculados por cursos">
    <v-row class="justify-center mt-2">
      <v-col cols="12">
        <div class="text-center d-flex justify-center align-center gap-2 mb-0">
          <h5 class="ma-0 text-h5">
            Matriculados en los cursos de la gestión
          </h5>
          <div>
            <v-select v-model="gestionMatriculas" :items="[2024]" hide-details></v-select>
          </div>
        </div>
        <apexchart :options="chartOptions" :series="series" height="400" id="grafico-matriculas-por-curso"></apexchart>
        <div class="d-flex justify-center">
          <table class="table-bordered">
            <tr>
              <td class="table-bordered-titulo">
                <h5 class="d-inline-block mb-0">Total de matriculados en la gestion {{ gestionMatriculas }}:</h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ obtenerTotal(series[0]?.data) }} matriculados</p>
              </td>
            </tr>
          </table>
        </div>
        <v-btn color="primary" variant="tonal" @click="descargarPng" append-icon="mdi-download">Descargar</v-btn>
      </v-col>
    </v-row>
  </usic-card-base>
</template>

<style scoped lang="scss">
@import '@/assets/scss/variables';

.table-bordered {
  border-collapse: collapse;
  border: 1px solid $gris;

  td {
    padding: 0.25em 0.5em;
    border-width: 2px;
    border-style: solid;
    &.table-bordered-titulo {
      border-color: rgb($primary, 0.2);
      background-color: $azul-cobalto;
      color: $blanco;
    }
    &.table-bordered-texto{
      border-color: $gris-medio;
      p {
        font-size: 0.825em !important;
        margin: 0
      }
    }
  }
}
</style>