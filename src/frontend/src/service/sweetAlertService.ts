import vuetify from "@/plugins/vuetify";
import { colores } from "@/theme/colores";
//@ts-ignore
import Swal from "sweetalert2";

export function alertaCargando() {
    Swal.fire({
        title: 'Por favor, espere...',
        text: 'Su solicitud esta siendo procesada',
        /*html: '<img src="path_to_your_logo.png" class="logo-spin">', // Asegúrate de reemplazar "path_to_your_logo.png" con la ruta a tu logo*/
        showConfirmButton: false,
        allowOutsideClick: false,
        didOpen: () => {
            Swal.showLoading();
        }
    });
}

export async function alertaRegistrado() {
    return Swal.fire({
        icon: 'success',
        title: '¡Registro Exitoso!',
        text: 'El registro se ha realizado con éxito.',
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}

export async function alertaConfirmacionPerzonalizado({titulo, mensaje}: { titulo: string, mensaje: string }) {
    const result = await Swal.fire({
        icon: 'success',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
    return result.isConfirmed;
}

export async function alertaMatriculado({titulo, mensaje}: { titulo: string, mensaje: string }) {
    return Swal.fire({
        icon: 'success',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}

export async function alertaRechazado({titulo, mensaje}: { titulo: string, mensaje: string }) {
    return Swal.fire({
        icon: 'success',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}

export async function alertaModificado() {
    return Swal.fire({
        icon: 'success',
        title: '¡Modificación Exitosa!',
        text: 'El registro se ha modificado con éxito.',
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}

export async function alertaEliminado() {
    return Swal.fire({
        icon: 'success',
        title: '¡Eliminación Exitosa!',
        text: 'El registro se ha eliminado con éxito.',
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}

export async function alertaConfirmar({titulo, mensaje, botonConfirmarTexto}: {
    titulo: string,
    mensaje: string,
    botonConfirmarTexto: string,
}) {
    const result = await Swal.fire({
        title: titulo,
        text: mensaje,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: botonConfirmarTexto,
        cancelButtonText: 'Cancelar',
        confirmButtonColor: colores.azulCobalto,
        cancelButtonColor: colores.error,
        background: colores.grisClaro,
        allowOutsideClick: () => !Swal.isLoading(),
    });

    return result.isConfirmed;
}

export async function alertaErrorPersonalizado({titulo, mensaje}: { titulo: string, mensaje: string }) {
    return Swal.fire({
        icon: 'error',
        title: titulo,
        text: mensaje,
        confirmButtonText: 'OK',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    })
}

export async function alertaErrorConMensaje(mensaje: unknown) {
    return Swal.fire({
        icon: 'error',
        title: '¡Operación Fallida!',
        html: 'Ocurrió un error al realizar la operación.<br> <span class="font-weight-semibold">Motivo: </span>'+mensaje,
        confirmButtonText: 'Entendido',
        background: colores.grisClaro,
        confirmButtonColor: colores.azulCobalto,
        allowOutsideClick: false
    });
}