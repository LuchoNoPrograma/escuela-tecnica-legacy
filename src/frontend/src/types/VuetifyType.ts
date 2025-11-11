export interface DataTableEncabezadoType<T> {
    title: string;
    key: keyof T | string;
    align: 'start' | 'end' | 'center';
    [key: string]: any;
}

export interface EncabezadoTabType {
    titulo: string,
    mdiIcon: string,
    ventana: number,
}