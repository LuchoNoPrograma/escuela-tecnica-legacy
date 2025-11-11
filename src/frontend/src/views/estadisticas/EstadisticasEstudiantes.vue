<script lang="ts" setup>
import {onMounted, ref} from 'vue';
import axiosService from "@/service/axiosService";
import {colores} from "@/theme/colores";
import * as ss from 'simple-statistics';
import UsicCardBase from "@/components/shared/UsicCardBase.vue";

// Cálculo de intervalos usando la regla de Sturges
const series = ref<{ name: string, data: any[] }[]>([]);
const chartOptions = ref({
  chart: {
    type: 'line',
  },
  colors: [colores.azulCobalto, colores.error],
  dataLabels: {
    enabled: true,
    enabledOnSeries: [1]
  },
  legend: {
    show: false,
  },
  toolbar: {
    show: false
  },
  xaxis: {
    title: {
      text: 'Edades de estudiantes'
    }
  },
  yaxis: [{
    labels: {
      rotate: 0,
      style: {
        fontSize: '10px',
      }
    },
    title: {
      text: 'Cantidad'
    }
  }, {
    labels: {
      show: false
    }
  }],
});

const obtenerTotal = (arreglo: any[]) => {
  return arreglo?.reduce((total: number, dato: any) => total + dato, 0);
}

const edades = ref<number[]>([]);
const categories = ref<string[]>([]);
const media = ref<number>(0);
const mediana = ref<number>(0);
const moda = ref<number>(0);
//===== LOGICA DE SELECCIONES ======
const gestionMatriculas = ref<number>(new Date().getFullYear());
onMounted(async () => {
  const response = await axiosService.get<number[]>('/estadistica/estudiantes/edades');
  edades.value = await response.data;

  const minEdad = Math.min(...edades.value);
  const maxEdad = Math.max(...edades.value);
  const intervalo = Math.ceil(1 + 3.322 * Math.log10(edades.value.length));
  const amplitud = Math.round((maxEdad - minEdad) / intervalo)

// Crear intervalos y calcular frecuencias
  const intervalos = Array.from({length: intervalo}, (_, i) => ({
    limiteInferior: minEdad + i * amplitud,
    limiteSuperior: minEdad + (i + 1) * amplitud,
    frecuencia: 0
  }));

// Verificar si el último intervalo cubre el valor máximo
  if (maxEdad >= intervalos[intervalos.length - 1].limiteSuperior) {
    const nuevoLimiteInferior = intervalos[intervalos.length - 1].limiteSuperior;
    intervalos.push({
      limiteInferior: nuevoLimiteInferior,
      limiteSuperior: nuevoLimiteInferior + amplitud,
      frecuencia: 0
    });
  }

  console.log('Min', minEdad)
  console.log('Max', maxEdad)
  console.log('N', edades.value.length)
  console.log('Intervalo', intervalo)
  console.log('Amplitud', amplitud)

  edades.value.forEach(edad => {
    for (let intervalo of intervalos) {
      if (edad >= intervalo.limiteInferior && edad <= intervalo.limiteSuperior) {
        intervalo.frecuencia++;
        break;
      }
    }
  });

  for (let intervalo of intervalos) {
    console.log('clase=[' + intervalo.limiteInferior + '-' + intervalo.limiteSuperior + ']', '| fi=', intervalo.frecuencia);
  }

  series.value = [{
    name: 'Estudiantes',
    data: intervalos.map(intervalo => intervalo.frecuencia),
    type: 'column'
  }, {
    name: 'Estudiantes',
    data: intervalos.map(intervalo => intervalo.frecuencia),
    type: 'line'
  }];

  categories.value = intervalos.map(intervalo => `${intervalo.limiteInferior}-${intervalo.limiteSuperior - 1}`);

  // Cálculo de estadísticos
  media.value = ss.mean(edades.value);
  mediana.value = ss.median(edades.value);
  moda.value = ss.mode(edades.value);

  const modaIntervalo = intervalos.find(intervalo => moda.value >= intervalo.limiteInferior && moda.value < intervalo.limiteSuperior);
  chartOptions.value = {
    annotations: {
      xaxis: [{
        x: `${modaIntervalo.limiteInferior}-${modaIntervalo.limiteSuperior - 1}`,
        label: {
          orientation: 'horizontal',
          text: 'Edad más frecuente: ' + Math.round(moda.value),
          style: {
            color: colores.azulCobalto
          }
        }
      }]
    },
    tooltip: {
      enabled: false
    },
    xaxis: {
      categories: categories.value
    }
  }
})
</script>

<template>
  <usic-card-base title="Edades de estudiantes">
    <v-row class="justify-center mt-2">
      <v-col cols="12">
        <div class="text-center d-flex justify-center align-center gap-2 mb-0">
          <h5 class="ma-0 text-h5">
            Demografia de estudiantes
          </h5>
          <div>
            <v-select v-model="gestionMatriculas" :items="[2024]" hide-details></v-select>
          </div>
        </div>
        <apexchart :options="chartOptions" :series="series" height="400"></apexchart>
        <div class="d-flex justify-center">
          <table class="table-bordered">
            <tr>
              <td class="table-bordered-titulo">
                <h5>Total de estudiantes en la gestion {{ gestionMatriculas }}:</h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ obtenerTotal(series[0]?.data) }} estudiantes</p>
              </td>
            </tr>
            <tr>
              <td class="table-bordered-titulo">
                <h5>Edad media de los estudiantes</h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ media.toFixed(2) }} años</p>
              </td>
            </tr>
            <tr>
              <td class="table-bordered-titulo">
                <h5>
                  Media aritmetica
                </h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ media }}</p>
              </td>
            </tr>
            <tr>
              <td class="table-bordered-titulo">
                <h5>Mediana</h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ mediana }}</p>
              </td>
            </tr>
            <tr>
              <td class="table-bordered-titulo">
                <h5>Moda</h5>
              </td>
              <td class="table-bordered-texto">
                <p>{{ moda }}</p>
              </td>
            </tr>
          </table>
        </div>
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
      border-color: $gris-medio;
      background-color: $azul-cobalto;
      color: $blanco;

      h5 {
        display: inline-block;
        margin: 0 !important;
      }
    }

    &.table-bordered-texto {
      border-color: $gris-medio;

      p {
        font-size: 0.825em !important;
        margin: 0
      }
    }
  }
}
</style>