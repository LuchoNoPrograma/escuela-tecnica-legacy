<script lang="ts" setup>
import {onMounted, ref} from 'vue';
import axiosService from "@/service/axiosService";
import {colores} from "@/theme/colores";

type Estadisticas = { 'nEstudiantes': string, 'estado': string }

const series = ref<any[]>([]);
const chartOptions = ref({
  chart: {
    type: 'pie',
    toolbar: {
      show: false
    }
  },
  colors: [colores.primary, colores.error],
  plotOptions: {
    bar: {
      horizontal: false,
      columnWidth: '55%',
      endingShape: 'flat'
    },
  },
  labels: ['APROBADO', 'REPROBADO'],
  title: {
    text: 'Estudiantes aprobados en el curso 3',
    align: 'center'
  },
  xaxis: {
    title: {
      categories: ['APROBADO, REPROBADO'],
      text: 'Estado'
    }
  },
  yaxis: {
    title: {
      text: 'Cantidad de estudiantes'
    }
  },
});

onMounted(async () => {
  const response = await axiosService.get<Estadisticas[]>('/estadistica');
  series.value = [7, 2];
  chartOptions.value = {
    labels: ['APROBADO - 7 Estudiantes', 'REPROBADO - 2 Estudiantes']
  }
})

</script>

<template>
  <div class="py-4">
    <apexchart :options="chartOptions" :series="series" height="400" width="30%"></apexchart>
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