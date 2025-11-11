<script lang="ts" setup>
import {ref} from 'vue';
import {median, mode, sampleKurtosis, variance} from 'simple-statistics';

const ingresos = [
  7290.62, 6641.63, 7855.10, 7661.24, 2716.04, 6550.97, 8072.16, 4549.59, 3336.72, 6898.58,
  8601.56, 7715.67, 9496.25, 4684.82, 2694.07, 7093.65, 8738.63, 7934.89, 9076.25, 5071.71,
  3640.58, 5452.45, 6496.01, 7695.86, 7923.90, 8279.11, 4437.80, 2873.25, 8593.55, 3272.31,
  4677.26, 8950.37, 6013.03, 4724.79, 7612.90, 3554.83, 6778.64, 6416.16, 8244.67, 3545.02,
  3347.70, 5001.27, 5021.52, 5697.56, 2875.18, 7253.34, 8820.44, 8600.39, 7299.33, 7471.45,
  7146.27, 3688.74, 7884.68, 3089.52, 6851.26, 3776.51, 3016.23, 9490.43, 3026.91, 4644.33,
  5942.99, 9800.34, 8280.47, 7085.44, 6139.71, 9990.39, 4287.85, 9982.90, 6552.36, 8454.87,
  7379.63, 3213.64, 5564.23, 4015.12, 8390.96, 4949.89, 5392.69, 8241.11, 2907.92, 3671.22,
  9758.11, 4965.41, 5557.82, 6799.91, 9826.54, 5779.41, 2505.66, 7664.00, 8001.23, 9902.83,
  9199.89, 6509.00, 8073.12, 3015.29, 9685.15, 5498.64, 9809.90, 4960.70, 9173.20, 2858.39,
  6255.20, 3085.07, 5882.12, 3817.62, 3888.61, 9748.47, 2975.77, 7066.17, 8160.44, 8338.26,
  3469.34, 3715.59, 6764.11, 5227.83, 7861.53, 3876.24, 4954.25, 7639.35, 9297.98, 6131.60,
  2910.30, 3587.64, 4680.59, 4228.96, 6282.50, 4535.46, 5998.55, 6785.05, 8922.71, 6842.96,
  8656.01, 4480.12, 4909.14, 4705.27, 2565.32, 4533.02, 8419.60, 8956.38, 8365.73, 3724.53,
  5454.99, 4843.10, 8694.23, 9932.12, 6320.23, 9515.36, 3152.17, 5328.50, 2759.81, 8223.44,
  8969.86, 5863.42, 9273.54, 8770.37, 5091.00, 5724.02, 6006.37, 4103.17, 8419.36, 8733.67,
  7177.29, 8229.15, 9309.97, 6774.83, 8016.60, 4452.40, 3889.55, 6638.98, 7556.24, 8146.26
];

const media = 6313.35;
const desviacion_estandar = 2176.86;

// Calculando la cantidad de personas en cada rango definido por la media y la desviación estándar
const mediaMenosDosDesviaciones = ingresos.filter(ingreso => ingreso < media - (2 * desviacion_estandar)).length;
const mediaMenosDesviacion = ingresos.filter(ingreso => ingreso >= media - (2 * desviacion_estandar) && ingreso < media - desviacion_estandar).length;
const mediaMasDesviacion = ingresos.filter(ingreso => ingreso >= media - desviacion_estandar && ingreso < media).length;
const mediaMasDesviacionMas1 = ingresos.filter(ingreso => ingreso >= media && ingreso < media + desviacion_estandar).length;
const mediaMasDosDesviaciones = ingresos.filter(ingreso => ingreso >= media + desviacion_estandar && ingreso < media + (2 * desviacion_estandar)).length;

const chartOptions = ref({
  chart: {
    toolbar: {
      show: false
    }
  },
  series: [{
    name: 'Ingresos',
    data: [
      mediaMenosDosDesviaciones,
      mediaMenosDesviacion,
      mediaMasDesviacion,
      mediaMasDesviacionMas1,
      mediaMasDosDesviaciones
    ]
  }],
  plotOptions: {
    bar: {
      horizontal: false,
      columnWidth: '55%',
      endingShape: 'flat'
    },
  },
  xaxis: {
    categories: [
      `Media - 2 * Desviación (${(media - (2 * desviacion_estandar)).toFixed(2)})`,
      `Media - Desviación (${(media - desviacion_estandar).toFixed(2)})`,
      `Media (${media.toFixed(2)})`,
      `Media + Desviación (${(media + desviacion_estandar).toFixed(2)})`,
      `Media + 2 * Desviación (${(media + (2 * desviacion_estandar)).toFixed(2)})`
    ],
    title: {
      text: 'Rango de Ingresos'
    }
  },
  yaxis: {
    title: {
      text: 'Cantidad de Personas'
    }
  },
  title: {
    text: 'Distribución de Ingresos Mensuales',
    align: 'left'
  }
});

const chartSeries = ref([
  {
    name: 'Ingresos',
    data: [
      mediaMenosDosDesviaciones,
      mediaMenosDesviacion,
      mediaMasDesviacion,
      mediaMasDesviacionMas1,
      mediaMasDosDesviaciones
    ]
  }
]);

const estadisticas = ref({
  media,
  mediana: median(ingresos),
  moda: mode(ingresos),
  varianza: variance(ingresos), 
  desviacion_estandar,
  coeficiente_variacion: (desviacion_estandar / media) * 100,
  curtosis: sampleKurtosis(ingresos)
});
</script>

<template>
  <div class="py-4">
    <h1>Estadísticas de Ingresos Mensuales con ApexCharts</h1>
    <apexchart :options="chartOptions" :series="chartSeries" height="400" type="area" width="75%"></apexchart>
    <div class="estadisticas">
      <p><b>Media:</b> La media es el promedio de todos los ingresos mensuales: {{ estadisticas.media.toFixed(2) }}</p>
      <p><b>Mediana:</b> La mediana es el valor central que separa la mitad superior de la mitad inferior de los
        ingresos: {{ estadisticas.mediana.toFixed(2) }}</p>
      <p><b>Varianza:</b> La varianza mide cuánto varían los ingresos respecto a la media:
        {{ estadisticas.varianza.toFixed(2) }}</p>
      <p><b>Desviación Estándar:</b> La desviación estándar indica la dispersión de los ingresos respecto a la media:
        {{ estadisticas.desviacion_estandar.toFixed(2) }}</p>
      <p><b>Coeficiente de Variación:</b> El coeficiente de variación es una medida de la variabilidad relativa de los
        ingresos respecto a su media: {{ estadisticas.coeficiente_variacion.toFixed(2) }}%</p>
      <p><b>Curtosis:</b> La curtosis es una medida de la forma de la distribución de los ingresos:
        {{ estadisticas.curtosis.toFixed(2) }}</p>
    </div>
  </div>
</template>

<style scoped>
.estadisticas {
  margin-top: 20px;
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 5px;
}
</style>