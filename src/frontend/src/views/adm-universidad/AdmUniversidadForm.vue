<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import axiosService from "@/service/axiosService";
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import { ref, shallowRef } from 'vue';
import { PencilIcon } from "vue-tabler-icons";

import type { InstitucionDto } from '@/model/entity';
import {
    alertaCargando,
    alertaConfirmar,
    alertaEliminado,
    alertaErrorPersonalizado,
    alertaModificado,
    alertaRegistrado
} from "@/service/sweetAlertService";

const listaUniversidad = ref<InstitucionDto[]>([]);
const institucion = ref<InstitucionDto>({} as InstitucionDto);

const busqueda = ref('');

const modalFormulario = ref(false);

const page = ref({ title: 'Administrar Institucion' });
const breadcrumbs = shallowRef([
    {
        title: `Administrar Universidad`,
        disabled: true,
    }
]);


async function cargarLista() {

    try {
        const response = await axiosService.get<InstitucionDto[]>(`/api/institucion`);
        if (response.status !== 200) {

            return;
        }
        listaUniversidad.value = response.data.map((institucion) => {
            return {
                ...institucion,
                nombre: `${institucion.nombre}`
            }
        });
    } catch (error) {

    }

}

function abrirModalFormulario() {
    institucion.value = {} as InstitucionDto;
    modalFormulario.value = true;
}

async function enviarFormulario() {
    alertaCargando();

    const dto = Object.assign({}, institucion.value);

    if (institucion.value.idInstitucion == null) {
        const response = await axiosService.post(`/api/institucion/registrar`, dto);
        if (response.status !== 200) {
            return;
        }
        if (response.data == 'Ya existe un registro de institucion con este nombre') {
            alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: response.data });
            return;
        }
        if (response.data == 'continua') {
            cargarLista();
            alertaRegistrado();
        }


    } else {
        const response = await axiosService.post(`/api/institucion/modificar`, dto);
        if (response.status !== 200) {
        }
        cargarLista();
        alertaModificado();
    }
    institucion.value = {} as InstitucionDto;
    modalFormulario.value = false;
}

async function deshabilitar(id?: number) {
    await alertaConfirmar({ titulo: "Eliminar Registro", mensaje: '¿Esta seguro de deshabilitar este registro?', botonConfirmarTexto: "Si, Deshabilitar" });
    alertaCargando();
    const response = await axiosService.get('/api/institucion/eliminar/' + id);
    if (response.status !== 200) {
        console.log("ERRROR 200")
        return;
    }
    cargarLista();
    alertaEliminado();
}


async function abrirModalEditFormulario(id?: number) {
    institucion.value = {} as InstitucionDto;
    try {
        const response = await axiosService.get('/api/institucion/' + id);
        if (response.status !== 200) {

            return;
        }
        institucion.value = response.data;

        modalFormulario.value = true;
    } catch (e) {

    }
}

const encabezadoCeldaTabla: DataTableEncabezadoType<InstitucionDto>[] = [{
    title: 'Nombre completo',
    key: 'nombre',
    align: 'center'
},
];
function iniciar() {
    cargarLista();
}
iniciar();

</script>

<template>
    <BaseBreadcrumb :title="page.title" :breadcrumbs="breadcrumbs"></BaseBreadcrumb>
    <usic-card-base :card-actions="true" :card-title="true" title="Lista de Universidades">
        <template v-slot:title>
            Lista de Universidad Registradas
        </template>
        <v-data-table :headers="encabezadoCeldaTabla" :items="listaUniversidad" :items-per-page="50" :search="busqueda"
            class="border rounded-md">
            <template v-slot:top>
                <v-row class="mx-4 mt-4">
                    <v-text-field v-model="busqueda" :clearable="true" append-inner-icon="mdi-magnify"
                        label="Buscar por palabra clave">
                        <template v-slot:append>
                            <v-btn class="ml-6" color="success" @click="abrirModalFormulario();">
                                Registrar
                                <pencil-plus-icon stroke-width="1.5"></pencil-plus-icon>
                            </v-btn>
                        </template>
                    </v-text-field>
                </v-row>
            </template>
            <template v-slot:item.idInstitucion="{ item }">
                <v-btn class="mr-2" color="primary" icon size="small"
                    @click="abrirModalEditFormulario(item.idInstitucion)">
                    <PencilIcon></PencilIcon>
                    <v-tooltip activator="parent" location="top">
                        Editar Registro
                    </v-tooltip>
                </v-btn>
                <v-btn class="mr-2" color="error" icon size="small" @click="deshabilitar(item.idInstitucion)">
                    <TrashIcon></TrashIcon>
                    <v-tooltip activator="parent" location="top">
                        Deshabilitar Registro
                    </v-tooltip>
                </v-btn>
            </template>
        </v-data-table>
    </usic-card-base>


    <!-- MODAL FORMULARIO -->
    <v-dialog v-model="modalFormulario" :persistent="true" :scrollable="true" max-width="1200">
        <v-card class="pb-6">
            <v-card-item class="bg-error pb-2">
                <div class="d-flex justify-space-between flex-nowrap align-center">
                    <div class="flex-shrink-1">
                        <v-card-title class="text-wrap text-h4">
                            REGISTRAR UNIVERSIDAD
                        </v-card-title>
                        <v-card-subtitle class="text-wrap">
                            Lea detenidamente las instrucciónes.
                        </v-card-subtitle>
                    </div>
                    <div class="ml-auto flex-shrink-0">
                        <v-btn icon variant="text" @click="modalFormulario = false">
                            <XIcon width="20" />
                        </v-btn>
                    </div>
                </div>
            </v-card-item>
            <v-card-item>
                <v-row>
                    <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
                        <v-label-required>NOMBRE: </v-label-required>
                        <v-text-field v-model="institucion.nombre" v-uppercase counter maxlength="50" type="text"
                            persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                    </v-col>
                </v-row>
            </v-card-item>
            <v-divider></v-divider>
            <v-card-item class="pb-2">
                <div class="d-flex justify-end pb-2">
                    <v-btn append-icon="mdi-send" color="primary" @click="enviarFormulario()">
                        Enviar
                    </v-btn>
                </div>
            </v-card-item>
        </v-card>
    </v-dialog>
</template>
