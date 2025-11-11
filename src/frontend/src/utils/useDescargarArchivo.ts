import {alertaCargando, alertaErrorPersonalizado} from "@/service/sweetAlertService";
import axiosService from "@/service/axiosService";
//@ts-ignore
import Swal from "sweetalert2";

export const useDescargarArchivo = async (config: {url: string, formato: 'pdf'|'excel'}) => {
    try {
        alertaCargando();

        const response = await axiosService.get(config.url, {
            responseType: 'blob',
        });

        //obtenemos el header especifico, luego su nombre archivo, ademas se decodifica en UTF-8
        const nombreArchivo = decodeURIComponent(response.headers['content-disposition'].split('filename=')[1]);
        const blob = new Blob([response.data], {type: 'application/pdf'});
        const url = window.URL.createObjectURL(blob);

        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', nombreArchivo);
        link.style.display = 'none';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        window.URL.revokeObjectURL(url);
        Swal.close();
    } catch (error) {
        await alertaErrorPersonalizado({
            titulo: 'Error en la descarga',
            mensaje: `Ocurrió un error inesperado al descargar el archivo ${config.formato.toUpperCase()}. Comuniquese con el administrador.`,
        });
        console.error('Error al descargar el archivo '+config.formato, error);
    }
}
