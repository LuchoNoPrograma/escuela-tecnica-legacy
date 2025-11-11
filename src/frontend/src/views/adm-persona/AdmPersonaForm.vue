<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import type { PersonaSimpleDto } from "@/model/entity";
import axiosService from "@/service/axiosService";
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import { ref, shallowRef } from 'vue';
import { PencilIcon } from "vue-tabler-icons";

import {
    alertaCargando,
    alertaConfirmar,
    alertaEliminado,
    alertaErrorPersonalizado,
    alertaModificado,
    alertaRegistrado
} from "@/service/sweetAlertService";

const listaPersona = ref<PersonaSimpleDto[]>([]);
const persona = ref<PersonaSimpleDto>({} as PersonaSimpleDto);

const busqueda = ref('');

const modalFormulario = ref(false);

const page = ref({ title: 'Administrar Persona' });
const breadcrumbs = shallowRef([
    {
        title: `Administrar Persona`,
        disabled: true,
    }
]);


async function cargarLista() {

    try {
        const response = await axiosService.get<PersonaSimpleDto[]>(`/api/persona`);
        if (response.status !== 200) {

            return;
        }
        listaPersona.value = response.data.map((persona) => {
            return {
                ...persona,
                nombreCompleto: `${persona.nombre} ${persona.paterno} ${persona.materno}`
            }
        });
    } catch (error) {

    }

}

function abrirModalFormulario() {
    persona.value = {} as PersonaSimpleDto;
    modalFormulario.value = true;
}

async function enviarFormulario() {
    alertaCargando();

    const dto = Object.assign({}, persona.value);

    if (persona.value.idPersona == null) {
        const response = await axiosService.post(`/api/persona/registrar`, dto);
        if (response.status !== 200) {
            return;
        }
        if (response.data == 'Ya existe un registro de persona con este C.I.') {
            alertaErrorPersonalizado({ titulo: 'Imposible Continuar', mensaje: response.data });
            return;
        }
        if (response.data == 'continua') {
            cargarLista();
            alertaRegistrado();
        }


    } else {
        const response = await axiosService.post(`/api/persona/modificar`, dto);
        if (response.status !== 200) {
        }
        cargarLista();
        alertaModificado();
    }
    persona.value = {} as PersonaSimpleDto;
    modalFormulario.value = false;
}

async function deshabilitar(id?: number) {
    await alertaConfirmar({ titulo: "Eliminar Registro", mensaje: '¿Esta seguro de deshabilitar este registro?', botonConfirmarTexto: "Si, Deshabilitar" });
    alertaCargando();
    const response = await axiosService.get('/api/persona/eliminar/' + id);
    if (response.status !== 200) {
        console.log("ERRROR 200")
        return;
    }
    cargarLista();
    alertaEliminado();
}


async function abrirModalEditFormulario(id?: number) {
    persona.value = {} as PersonaSimpleDto;
    try {
        const response = await axiosService.get('/api/persona/' + id);
        if (response.status !== 200) {

            return;
        }
        persona.value = response.data;

        modalFormulario.value = true;
    } catch (e) {

    }
}

const encabezadoCeldaTabla: DataTableEncabezadoType<PersonaSimpleDto>[] = [{
    title: 'Nombre completo',
    key: 'nombreCompleto',
    align: 'center'
},
{
    title: 'CI',
    key: 'ci',
    align: 'center'
},
{
    title: 'Correo',
    key: 'correo',
    align: 'center'
},
{
    title: 'Telefono',
    key: 'telefono',
    align: 'center'
},
{
    title: 'Direccion',
    key: 'direccion',
    align: 'center'
},
{
    title: 'Operaciones',
    key: 'idPersona',
    align: 'center'
}];
function iniciar() {

    cargarLista();
}
iniciar();

</script>

<template>
        <BaseBreadcrumb :title="page.title" :breadcrumbs="breadcrumbs"></BaseBreadcrumb>
        <usic-card-base :card-actions="true" :card-title="true" title="Lista de personas">
            <template v-slot:title>
                Lista de Personas Registradas
            </template>
            <v-data-table :headers="encabezadoCeldaTabla" :items="listaPersona" :items-per-page="50" :search="busqueda"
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
                <template v-slot:item.idPersona="{ item }">
                    <v-btn class="mr-2" color="primary" icon size="small"
                        @click="abrirModalEditFormulario(item.idPersona)">
                        <PencilIcon></PencilIcon>
                        <v-tooltip activator="parent" location="top">
                            Editar Registro
                        </v-tooltip>
                    </v-btn>
                    <v-btn class="mr-2" color="error" icon size="small" @click="deshabilitar(item.idPersona)">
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
                                REGISTRAR PERSONA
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
                            <v-label-required>Cedula de Identidad: </v-label-required>
                            <v-text-field v-model="persona.ci" v-uppercase counter maxlength="50" type="number"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                        <v-col class="pb-0" cols="6" lg="6" md="6" sm="12">
                            <v-label-required>Nombres: </v-label-required>
                            <v-text-field v-model="persona.nombre" v-uppercase counter maxlength="150"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                    </v-row>
                    <v-row>
                        <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                            <v-label-required>Apellido Paterno: </v-label-required>
                            <v-text-field v-model="persona.paterno" v-uppercase counter maxlength="150"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                        <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                            <v-label-required>Apellido Materno: </v-label-required>
                            <v-text-field v-model="persona.materno" v-uppercase counter maxlength="150"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                    </v-row>
                    <v-row>
                        <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                            <v-label-required>Teléfono: </v-label-required>
                            <v-text-field v-model="persona.telefono" v-uppercase counter maxlength="50" type="number"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                        <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                            <v-label-required>Correo: </v-label-required>
                            <v-text-field v-model="persona.correo" v-uppercase counter maxlength="150" type="email"
                                persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                        </v-col>
                    </v-row>
                    <v-row>
                        <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                            <v-label-required>Dirección: </v-label-required>
                            <v-text-field v-model="persona.direccion" v-uppercase counter maxlength="250"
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
