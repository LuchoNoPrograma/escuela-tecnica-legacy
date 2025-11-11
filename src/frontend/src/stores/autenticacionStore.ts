import {defineStore} from "pinia";

import {router} from "@/router/router";
/*import Swal from "sweetalert2";*/
import * as jwtDecode from "jwt-decode";
import Swal from "sweetalert2";
import type {UsuarioDto, UsuarioIniciarSesionDto} from "@/model/entity";
import axiosService from "@/service/axiosService";

/*
* Definicion de un store, se puede usar variables reactivas de manera global en toda la aplicacion vue
* */
export const useAutenticacionStore = defineStore('autenticacion-store', {
    //State son las variables reactivas por defecto
    state: () => ({
        haIniciadoSesion: false,
        user: null as string | null, //nombre de usuario
        usuarioAutenticado: null as UsuarioDto | null, //Persona autenticada
        token: null as string | null, //el token de tipo string
        returnUrl: null as string | null, //la ultima url redireccionada
    }),

    //Estos son los metodos del store
    actions: {
        /**
         * Metodo para inciar sesion en el frontend, como usamos async, retorna una promesa, si falla en autenticarse, lanza una excepcion, caso contrario nada, solo redirige a la ruta por defecto
         * */
        async iniciarSesion(usuarioIniciarSesionDto: UsuarioIniciarSesionDto) {
            //PRIMERA PETICION PARA OBTENER EL TOKEN
            const tokenAlmacenado = localStorage.getItem('token');
            const responsePeticionIniciarSesion = await axiosService.post('/jwt-auth/generar-token', usuarioIniciarSesionDto);

            
            this.token = responsePeticionIniciarSesion.data;
            localStorage.setItem('token', <string>this.token);

            if (responsePeticionIniciarSesion.status !== 200) {
                this.token = null
                localStorage.removeItem('token');
                throw new Error('Usuario o contraseña incorrectos.');
            }


            this.haIniciadoSesion = true;
            localStorage.setItem('haIniciadoSesion', 'true');

            //SEGUNA PETICION PARA OBTENER DATOS DEL USUARIO
            const responseAutenticado = await axiosService.get<UsuarioDto>('/jwt-auth/obtener-usuario-autenticado');
            this.usuarioAutenticado = responseAutenticado.data;

            //Este valor se pone en el archivo router - afterEach
            const ultimaRuta = localStorage.getItem('ultimaRuta');
            console.log('ultimaRuta:', ultimaRuta);
            await router.push(ultimaRuta ?? '/plataforma');
        },
        async cerrarSesion() {
            this.haIniciadoSesion = false;
            this.user = null;
            this.token = null;
            this.usuarioAutenticado = null

            localStorage.removeItem('haIniciadoSesion');
            localStorage.removeItem('token');

            await router.push('/auth/login');

        },
        /**
         * devuelve un arreglo de las autoridades tipo string del usuario que está en la sesion
         * @returns {string[]|*[]}
         */
        obtenerAutoridades() {
            if (this.token) {
                const tokenDesencriptado: { authorities: string } = jwtDecode.jwtDecode(this.token);

                type AutoridadType = {authority: string}
                let autoridadesObjeto: AutoridadType[] = [];

                //si hay user guardado en el store, entonces del tocen desencriptado, obtener sus autoridades, caso contrario un objeto vacio por defecto
                autoridadesObjeto = JSON.parse(tokenDesencriptado.authorities)

                return autoridadesObjeto.map(autoridad => autoridad.authority);
            } else {
                return [];
            }
        },
        async alertaSesionExpirada() {
            return Swal.fire({
                icon: 'warning',
                title: '¡Sesión Expirada!',
                text: 'Su sesión ha expirado. Por favor, inicie sesión nuevamente.',
                confirmButtonText: 'Iniciar Sesión',
                /*background: BLUE_THEME.colors.background,
                confirmButtonColor: BLUE_THEME.colors.primary,
                color: BLUE_THEME.colors.textPrimary,*/
                allowOutsideClick: false
            });
        },
    }
})