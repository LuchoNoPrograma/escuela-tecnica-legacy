//@ts-ignore
import axios from "axios";
import {router} from "@/router/router";
import {useAutenticacionStore} from "@/stores/autenticacionStore";


//@ts-ignore
const URL_BACKEND = import.meta.env.VITE_URL_BACKEND;
// Asegúrate de tener definido VITE_API_URL en tu archivo .env
/*console.log(API_ENDPOINT);*/
const axiosService = axios.create({
    baseURL: URL_BACKEND,
    headers: {
        "Content-Type": "application/json",
    },
});

axiosService.interceptors.request.use((config) => {
    // Agregar el token a los headers de CADA SOLICITUD, asi no ponemos el token en cada peticion con axios a nuestro backend
    const autenticacionStore = useAutenticacionStore();
    const token = autenticacionStore.token;
    if (token) {
        config.headers["Authorization"] = `Bearer ${token}`;
    }
    return config;
});

axiosService.interceptors.response.use(
    (response) => response,
    async (error) => {
        const {response} = error;
        const originalRequest = error.config;

        const autenticacionStore = useAutenticacionStore();

        const errores403 = ['El token ha expirado', 'Ocurrió un error al verificar la firma del token'];
        if (!response) {
            console.log('Conexion inestable')
            return Promise.reject(error);
        }

        if (response.status === 403 && errores403.includes(response.data.error)) {
            // Llamar a la acción logout del store de auth de Pinia si el usuario no tiene el token o cerro sesion
            const result = await autenticacionStore.alertaSesionExpirada();
            if (result.isConfirmed) {
                await autenticacionStore.cerrarSesion();
                await router.push("/auth/login");
            }
            return response
        }

        if (response.status !== 200) {
            return response
        }

        return originalRequest;
    },
);

export default axiosService;