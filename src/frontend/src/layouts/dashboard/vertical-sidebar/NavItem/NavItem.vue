<script setup lang="ts">
import type {PropType} from "vue";
import type {EnlaceType} from "@/layouts/dashboard/vertical-sidebar/listaEnlaces";

const props = defineProps({
    item: Object as PropType<EnlaceType>,
    level: Number
});
</script>

<template>
    <!---Single Item-->
    <v-list-item
        :to="item?.tipo === 'external' ? '' : item?.ruta"
        :href="item?.tipo === 'external' ? item?.ruta : ''"
        rounded
        class="mb-1"
        color="primary"
        :disabled="item?.desactivado"
        :target="item?.tipo === 'external' ? '_blank' : ''"
    >
        <!---If icon-->
        <template v-slot:prepend>
            <component :is="props.item?.icono" class="iconClass" :level="props.level"></component>
        </template>
        <v-list-item-title>{{ item?.titulo }}</v-list-item-title>
        <!---If Caption-->
        <v-list-item-subtitle v-if="item?.subtitulo" class="text-caption mt-n1 hide-menu">
            {{ item?.subtitulo }}
        </v-list-item-subtitle>
        <!---If any chip or label-->
        <template v-slot:append v-if="item?.chip">
            <v-chip
                label
                :color="item.chipColor"
                class="sidebarchip hide-menu"
                size="small"
                :variant="item.chipVariant"
                :prepend-icon="item.chipIcon"
            >
                {{ item.chip }}
            </v-chip>
        </template>
    </v-list-item>
</template>
