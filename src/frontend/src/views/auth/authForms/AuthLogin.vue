-
<script setup lang="ts">
import { ref } from 'vue';
// icons
import type { UsuarioIniciarSesionDto } from "@/model/entity";
import { useAutenticacionStore } from "@/stores/autenticacionStore";

const checkbox = ref(false);
const valid = ref(false);

const mostrarContrasena = ref(false);
const usuarioIniciarSesion = ref<UsuarioIniciarSesionDto>({
    nombreUsuario: '',
    contrasena: ''
});
const errorPeticion = ref<any>('');
const autenticacionStore = useAutenticacionStore();


async function enviarFormulario() {
    autenticacionStore.iniciarSesion(usuarioIniciarSesion.value).catch(error => {
        errorPeticion.value = error;
    })
}
</script>

<template>
    <div class="d-flex justify-space-between align-center">
        <h3 class="text-h3 text-center mb-0">Bienvenido</h3>
    </div>
    <form @submit.prevent class="mt-7 loginForm">
        <div class="mb-6">
            <v-label>Nombre de usuario</v-label>
            <v-text-field aria-label="email address" v-model="usuarioIniciarSesion.nombreUsuario" class="mt-2" required
                hide-details="auto" variant="outlined" color="primary" label="Nombre de usuario"></v-text-field>
        </div>
        <div>
            <v-label>Contraseña</v-label>
            <v-text-field aria-label="password" v-model="usuarioIniciarSesion.contrasena" required variant="outlined"
                color="primary" hide-details="auto" :type="mostrarContrasena ? 'text' : 'password'"
                class="pwdInput mt-2" label="Contraseña">
                <template v-slot:append>
                    <v-btn color="secondary" icon rounded variant="text">
                        <EyeIcon :style="{ color: 'rgb(var(--v-theme-secondary))' }"
                            v-if="!mostrarContrasena" @click="mostrarContrasena = !mostrarContrasena" />
                        <EyeOffIcon :style="{ color: 'rgb(var(--v-theme-secondary))' }" v-if="mostrarContrasena"
                            @click="mostrarContrasena = !mostrarContrasena" />
                    </v-btn>
                </template>
            </v-text-field>
        </div>

        <div class="d-flex align-center mt-4 mb-7 mb-sm-0">
            <v-checkbox v-model="checkbox" label="Keep me sign in" color="primary" class="ms-n2"
                hide-details></v-checkbox>
            <div class="ml-auto">
                <router-link to="/auth/forgot-pwd1" class="text-darkText link-hover">Forgot Password?</router-link>
            </div>
        </div>
        <v-btn color="primary" block class="mt-5" variant="flat" size="large" :disabled="valid"
            @click="enviarFormulario()" type="click">
            Iniciar Sesion
        </v-btn>
        <div v-if="errorPeticion" class="mt-2">
            <v-alert color="error">{{ errorPeticion }}</v-alert>
        </div>
    </form>
</template>
<style lang="scss">
.loginForm {
    .v-text-field .v-field--active input {
        font-weight: 500;
    }

    border-radius: 8px;
    z-index: 9999;
}
</style>