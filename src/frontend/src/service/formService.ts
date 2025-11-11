export function obtenerFormDataConArchivos<T>(archivos: { requestPart: string; file: File }[], objeto: T): FormData {
    const formData = new FormData();

    archivos.forEach(({ requestPart, file }) => {
        formData.append(requestPart, file, file.name);
    });

    const data = new Blob([JSON.stringify(objeto)], { type: 'application/json' });
    formData.append('data', data);

    return formData;
}
