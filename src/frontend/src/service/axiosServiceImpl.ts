import axiosService from "@/service/axiosService";

export const axiosServiceSinCatch = axiosService.create();
axiosServiceSinCatch.interceptors.response.use(
    (response) => response,
    async (error) => {
        const { response } = error;

        if (!response) {
            console.log('Conexion inestable');
            return;
        }

        if (response.status !== 200) {
            //console.log(Error: ${response.status} - ${response.statusText});
            return response;
        }

        return response;
    }
);