<script lang="ts" setup>
import UsicCardBase from '@/components/shared/UsicCardBase.vue';
import type { NoticiaDto } from "@/model/entity";
import axiosService from "@/service/axiosService";
import type { DataTableEncabezadoType } from '@/types/VuetifyType';
import { ref, shallowRef } from 'vue';
import { PencilIcon } from "vue-tabler-icons";
import moment from "moment/moment";
import Vue3Dropzone from '@jaxtheprime/vue3-dropzone';
import { obtenerFormDataConArchivos } from "@/service/formService";
import { VDateInput } from 'vuetify/labs/VDateInput';
import '@jaxtheprime/vue3-dropzone/dist/style.css';
import {
    alertaCargando,
    alertaConfirmar,
    alertaEliminado,
    alertaModificado,
    alertaRegistrado,
    alertaConfirmacionPerzonalizado
} from "@/service/sweetAlertService";

type DropzoneFile = { id: number, file: File }
type NoticiaDtoConImg = NoticiaDto & { imagenFile: DropzoneFile[] };
const listaNoticia = ref<NoticiaDto[]>([]);
const noticia = ref<NoticiaDtoConImg>({} as NoticiaDto);
const formatoFecha = (fecha?: Date) => moment(fecha).format('DD/MM/YYYY');
const busqueda = ref('');
const imagenActual = ref<any>();
const modalFormulario = ref(false);

const page = ref({ title: 'Administrar Noticia' });
const breadcrumbs = shallowRef([
    {
        title: `Administrar Noticia`,
        disabled: true,
    }
]);

function requiredRule(value?: any) {
    return !!value || 'Este campo es obligatorio.';
}

async function cargarLista() {

    try {
        const response = await axiosService.get<NoticiaDto[]>(`noticia`);
        if (response.status !== 200) {

            return;
        }
        listaNoticia.value = response.data;
    } catch (error) {

    }

}

function abrirModalFormulario() {
    noticia.value = {} as NoticiaDto;
    modalFormulario.value = true;
}

async function enviarFormulario() {
    alertaCargando();
    const dto = Object.assign({}, noticia.value);
    const archivos = [
        { requestPart: 'fileImg', file: noticia.value.imagenFile[0].file }
    ];
    const formData = obtenerFormDataConArchivos<NoticiaDtoConImg>(archivos, dto);

    if (noticia.value.idNoticia == null) {
        const response = await axiosService.post('/api/noticia/registrar', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
        // if (response.status !== 200) {
        //     return;
        // }
        cargarLista();
        alertaRegistrado();
    } else {
        const response = await axiosService.post('/api/noticia/modificar', formData, { headers: { 'Content-Type': 'multipart/form-data' } });
        // if (response.status !== 200) {
        // }
        cargarLista();
        alertaModificado();
    }
    noticia.value = {} as NoticiaDto;
    modalFormulario.value = false;
}

async function deshabilitar(id?: number) {
    await alertaConfirmar({ titulo: "Eliminar Registro", mensaje: '¿Esta seguro de deshabilitar este registro?', botonConfirmarTexto: "Si, Deshabilitar" });
    alertaCargando();
    const response = await axiosService.get('/api/noticia/eliminar/' + id);
    if (response.status !== 200) {
        console.log("ERRROR 200")
        return;
    }
    cargarLista();
    alertaEliminado();
}

async function cargarImg() {
    const response = await axiosService.get('/noticia/img/' + noticia?.value.idNoticia, { responseType: 'blob' });
    imagenActual.value = URL.createObjectURL(response.data);
}

async function abrirModalEditFormulario(item: NoticiaDto) {
    noticia.value = {} as NoticiaDto;
    try {
        // const response = await axiosService.get('/api/noticia/' + id);
        // if (response.status !== 200) {
        //     return;
        // }
        // noticia.value = response.data;
        noticia.value = item;
        noticia.value.fechaText = formatoFecha(noticia.value.fecha);
        cargarImg();
        reInicializarDropzone();
        modalFormulario.value = true;
    } catch (e) {

    }
}

async function reInicializarDropzone() {
    try {
        const response = await axiosService.get(`/noticia/img/${noticia.value.idNoticia}`, {
            responseType: 'blob' // Esto indica a Axios que esperamos una respuesta de tipo blob (imagen)
        });
        const blob = new Blob([response.data], { type: 'image/jpeg' }); // Crea un Blob de la imagen
        const file = new File([blob], 'sin_archivo_cargado.sin'); // Convierte el Blob a un archivo File
        //const dropzoneFile = { id: 1, file };
        noticia.value.imagenFile = [{ id: 0, file: file }]; // Asigna la imagen al modelo curso.aficheImg        
    } catch (error) {
        console.error('Error al cargar la imagen del afiche:', error);
    }
}

async function eliminarNoticia(idNoticia?: number) {
    const confirmar = await alertaConfirmar({
        titulo: "Eliminar Noticia",
        mensaje: '¿Está seguro que desea eliminar esta noticia?',
        botonConfirmarTexto: "Sí, Eliminar"
    });
    if (!confirmar) return;
    alertaCargando();
    const response = await axiosService.get(`api/noticia/eliminar/${idNoticia}`);
    if (response.status !== 200) {
        console.log("ERROR " + response.status);
        return;
    }
    cargarLista();
    alertaEliminado();
}

const encabezadoCeldaTabla: DataTableEncabezadoType<NoticiaDto>[] = [{
    title: 'Titulo',
    key: 'titulo',
    align: 'center'
},
{
    title: 'Resumen',
    key: 'resumen',
    align: 'center'
},
{
    title: 'Enlace',
    key: 'enlace',
    align: 'center'
},
{
    title: 'Fecha',
    key: 'fecha',
    align: 'center'
},
{
    title: 'Operaciones',
    key: 'idNoticia',
    align: 'center'
}];
function iniciar() {

    cargarLista();
}
iniciar();

</script>

<template>
    <BaseBreadcrumb :title="page.title" :breadcrumbs="breadcrumbs"></BaseBreadcrumb>
    <usic-card-base :card-actions="true" :card-title="true" title="Lista de noticias">
        <template v-slot:title>
            Lista de noticias Registradas
        </template>
        <v-data-table :headers="encabezadoCeldaTabla" :items="listaNoticia" :items-per-page="50" :search="busqueda"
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
            <template v-slot:item.fecha="{ item }">
                {{ formatoFecha(item.fecha) }}
            </template>
            <template v-slot:item.idNoticia="{ item }">
                <v-btn class="mr-2" color="primary" icon size="small" @click="abrirModalEditFormulario(item)">
                    <PencilIcon></PencilIcon>
                    <v-tooltip activator="parent" location="top">
                        Editar Registro
                    </v-tooltip>
                </v-btn>
                <v-btn class="mr-2" color="error" icon size="small" @click="eliminarNoticia(item.idNoticia)">
                    <TrashIcon></TrashIcon>
                    <v-tooltip activator="parent" location="top">
                        Eliminar Registro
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
                            REGISTRAR NOTICIA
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
                    <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                        <v-label-required>Titulo: </v-label-required>
                        <v-text-field v-model="noticia.titulo" maxlength="100" type="text" hide-details="auto"
                            persistent-counter label="Titulo" placeholder="--ESCRIBA--"></v-text-field>
                    </v-col>
                </v-row>
                <v-row>
                    <v-col class="pb-0" cols="12" lg="12" md="12" sm="12">
                        <v-label-required>Resumen: </v-label-required>
                        <v-textarea v-model="noticia.resumen" maxlength="250" label="Resumen" hide-details="auto"
                            persistent-counter placeholder="--ESCRIBA--"></v-textarea>
                    </v-col>
                </v-row>
                <v-row>
                    <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-label-required>Enlace: </v-label-required>
                        <v-text-field v-model="noticia.enlace" maxlength="150" label="Enlace" hide-details="auto"
                            persistent-counter placeholder="--ESCRIBA--"></v-text-field>
                    </v-col>
                    <v-col class="pb-0" cols="6" lg="6" md="12" sm="12">
                        <v-label-required>Fecha: </v-label-required>
                        <v-text-field v-model="noticia.fechaText" label="Fecha de incio del curso" v-show="noticia.idNoticia != null"></v-text-field>
                        <v-date-input v-model="noticia.fecha" v-uppercase counter maxlength="150" label="Fecha" v-show="noticia.idNoticia == null"
                            persistent-counter placeholder="--ESCRIBA--"></v-date-input>
                    </v-col>
                </v-row>
                <v-row>
                    <v-col cols="12" lg="12" md="12" sm="12" xs="12">
                        <!--
                        La documentacion no es tan clara, pero dejo referencias
                        repositorio github: https://github.com/JaxThePrime/vue3-dropzone
                        archivo componente: https://github.com/JaxThePrime/vue3-dropzone/blob/master/src/components/Vue3Dropzone.vue
                        demo: https://vue-dropzone-preview.vercel.app/
                        -->
                        <vue3-dropzone v-model="noticia.imagenFile" height="260px" v-ripple :show-select-button="false"
                            :accept="['image/jpeg', 'image/png', 'image/gif', 'image/webp']"
                            :rules="[requiredRule(noticia.imagenFile)]">
                            <template v-slot:title>
                                <div class="text-center mb-4">
                                    Arrastra y suelta la imagen el afiche del curso
                                </div>
                            </template>
                            <template v-slot:description>
                                <p class="mt-4 text-muted text-center fs-5">
                                    El archivo no debe superar los 2MB
                                </p>
                            </template>
                        </vue3-dropzone>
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
            <v-card-item v-show="noticia.idNoticia != null">
            <v-row>
                <v-col cols="12">
                    <div class="text-h4 text-center">
                        Imagen actual de la noticia
                    </div>
                </v-col>
            </v-row>
            <v-row>
                <v-img class="mx-auto" height="300" max-width="500" :src="`${imagenActual}`">
                    <template v-slot:error>
                        <v-img class="mx-auto" height="300" max-width="500"
                            src="https://upload.wikimedia.org/wikipedia/commons/6/65/No-Image-Placeholder.svg"></v-img>
                    </template>
                </v-img>
            </v-row>
        </v-card-item>
        </v-card>
    </v-dialog>
</template>
<style scoped lang="scss">
.hoverDrop:hover {
    cursor: pointer;
    background-color: rgb(226, 226, 226);
}
</style>
