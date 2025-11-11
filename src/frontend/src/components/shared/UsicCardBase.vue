<script setup lang="ts">
/*LOGICA QUE CONTROLA EL COMPONENTE*/
//Similar a un controlador, que envia informacion a la vista (<template></template>)
const props = defineProps({
    title: {
        type: String,
        required: true
    }
});
</script>

<!--CONTENIDO HTML-->
<template>
    <v-card elevation="3" class="px-4 py-1">
        <v-card-item>
            <div class="d-sm-flex align-center justify-space-between">
                <v-card-title class="text-h3" style="line-height: 1.57">{{ props.title }}</v-card-title>
                <slot name="action"></slot>
            </div>
        </v-card-item>
        <v-divider></v-divider>
        <v-card-text>
            <slot/>
        </v-card-text>
    </v-card>
</template>
