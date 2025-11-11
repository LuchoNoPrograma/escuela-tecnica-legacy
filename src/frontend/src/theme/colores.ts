//@ts-ignore
import coloresScss from '@/assets/scss/colores.module.scss';

type ColoresType = {
    primary: string;
    success: string;
    error: string;

    azulOscuro: string;
    azulCobalto: string,
    grisClaro: string;
    grisOscuro: string;
}

export const colores = coloresScss as ColoresType;