import {
    between,
    email,
    helpers,
    maxLength,
    minLength,
    numeric,
    required,
    requiredIf,
} from '@vuelidate/validators'
import moment from "moment";

export const esRequerido =
    helpers.withMessage('Este campo es obligatorio', required);

export const esRequeridoSi = (callbackReturnBoolean: any) => {
    return helpers.withMessage('Este campo es obligatorio',
        requiredIf(callbackReturnBoolean));
}

export const esCorreo =
    helpers.withMessage("El dato ingresado no es un email válido", email);


export const esEmailDisponible = (promise: any) =>
    helpers.withMessage("El email ingresado ya se encuentra registrado para otra persona.",
        helpers.withAsync(promise));

export const esNombreValido =
    helpers.withMessage('El Nombre no es válido, verifique que no tenga signos ni espacios al final',
        helpers.regex(/^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$/));

export const esNumerico =
    helpers.withMessage('Debe ingresa números que sean válidos', numeric);

export const limiteMaximo = (mensaje: string, max: number) =>
    helpers.withMessage(mensaje, maxLength(max));

export const longitudMinima = (min: number) =>
    helpers.withMessage(`Debe ingresar más de ${min} caracteres`, minLength(min));

export const entreValores = (min: number, max: number) =>
    helpers.withMessage(`Debe ingresar un valor entre ${min} y ${max}`, between(min, max));

export const minimoCaracteres = (min: number) =>
    helpers.withMessage(`El minimo de caractéres requeridos es de ${min}`, minLength(min));

export const maximoCaracteres = (max: number) =>
    helpers.withMessage(`El máximo de caractéres permitidos es de ${max}`, maxLength(max));

export const esFechaValida =
    helpers.withMessage('Debe ingresar la fecha en el formato requerido. Ejemplo: 30/03/2002', value => {
        return moment(value as string, 'DD/MM/YYYY', true).isValid();
    });

export const esFechaMenorQue = (fechaLimite: string) =>
    helpers.withMessage(`La fecha debe ser menor que ${fechaLimite}`, value => {
        return moment(value as string, 'DD/MM/YYYY').isBefore(moment(fechaLimite, 'DD/MM/YYYY'));
    });

export const esFechaMayorQue = (fechaLimite: string) =>
    helpers.withMessage(`La fecha debe ser mayor que ${fechaLimite}`, value => {
        return moment(value as string, 'DD/MM/YYYY').isAfter(moment(fechaLimite, 'DD/MM/YYYY'));
    });

export const esFechaEnRangoOIgual = (fechaInicio: string, fechaFin: string) =>
    helpers.withMessage(`La fecha debe estar entre ${fechaInicio} y ${fechaFin}`, value => {
            const fecha = moment(value as string, 'DD/MM/YYYY');
            return fecha.isSameOrAfter(moment(fechaInicio, 'DD/MM/YYYY')) && fecha.isSameOrBefore(moment(fechaFin, 'DD/MM/YYYY'));
        }
    );

export const esCi =
    helpers.withMessage("El dato ingresado no es un formato válido",
        helpers.regex(/^[0-9]{5,14}(-[0-9A-Z]+)?$/));

export const esTelefono =
    helpers.withMessage("El dato ingresado no es un numero de celular válido, debe contener entre 6 a 14 caractéres",
        helpers.regex(/^\+?\d{6,14}$/));

export const esPdf = () =>
    helpers.withMessage(`El archivo abjunto no esta en formato pdf`, (value: File[]) => {
        return !value || (value.length > 0 && value[0].type === 'application/pdf');
    });

export const esArchivoPdfOrWord = () =>
    helpers.withMessage(`El archivo adjunto no está en formato PDF, DOCX o DOC`, (value: File[]) => {
        return !value || (value.length > 0 && (value[0].type === 'application/pdf' || value[0].type === 'application/vnd.openxmlformats-officedocument.wordprocessingml.document' || value[0].type === 'application/msword'));
    });

export const esArchivoWord = () =>
    helpers.withMessage(`El archivo adjunto no está en formato DOCX o DOC`, (value: File[]) => {
        return !value || (value.length > 0 && (value[0].type === 'application/vnd.openxmlformats-officedocument.wordprocessingml.document' || value[0].type === 'application/msword'));
    });

export const esTamanhoLimite = (limiteEnMB: number) =>
    helpers.withMessage(`El archivo abjunto sobrepasa el limite permitido de ${limiteEnMB} MB`, (value: File[]) => {
        return !value || !value.length || value[0].size < (limiteEnMB * 1024 * 1024);
    });


export const esNumeroEconomico =
    helpers.withMessage(`El número ingresado no debe tener mas de 2 decimales`,
        helpers.regex(/^\d+(\.\d{1,2})?$/gm));