<script setup lang="ts">
import NavItem from '../NavItem/NavItem.vue';
import type {EnlaceType} from "@/layouts/dashboard/vertical-sidebar/listaEnlaces";
import type {PropType} from "vue";

const props = defineProps({
    item: Object as PropType<EnlaceType>,
    level: {
        type: Number,
        default: 0
    }
});
</script>

<template>
    <!-- ---------------------------------------------- -->
    <!---Item Childern -->
    <!-- ---------------------------------------------- -->
    <v-list-group no-action>
        <!-- ---------------------------------------------- -->
        <!---Dropdown  -->
        <!-- ---------------------------------------------- -->
        <template v-slot:activator="{ props }">
            <v-list-item v-bind="props" :value="item?.titulo" rounded class="mb-1" color="primary">
                <!---Icon  -->
                <template v-slot:prepend>
                    <component :is="item?.icono" class="iconClass" :level="level"></component>
                </template>
                <!---Title  -->
                <v-list-item-title class="mr-auto">{{ item?.titulo }}</v-list-item-title>
                <!---If Caption-->
                <v-list-item-subtitle v-if="item?.subtitulo" class="text-caption mt-n1 hide-menu">
                    {{ item.subtitulo }}
                </v-list-item-subtitle>
            </v-list-item>
        </template>
        <!-- ---------------------------------------------- -->
        <!---Sub Item-->
        <!-- ---------------------------------------------- -->
        <template v-for="(enlace, i) in item?.subEnlaces" :key="i">
            <NavCollapse :item="enlace" v-if="enlace.subEnlaces" :level="props.level + 1"/>
            <NavItem :item="enlace" :level="props.level + 1" v-else></NavItem>
        </template>
    </v-list-group>

    <!-- ---------------------------------------------- -->
    <!---End Item Sub Header -->
    <!-- ---------------------------------------------- -->
</template>
