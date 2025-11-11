<script setup lang="ts">
import type {EnlaceType} from "@/layouts/dashboard/vertical-sidebar/listaEnlaces";
import type {PropType} from "vue";

const props = defineProps({item: Object as PropType<EnlaceType>});
</script>

<template>
    <v-list-subheader color="lightText" class="smallCap text-subtitle-2">{{ $t(props.item?.encabezado) }}</v-list-subheader>
</template>
