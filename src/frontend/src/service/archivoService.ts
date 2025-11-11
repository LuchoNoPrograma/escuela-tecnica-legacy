export function archivoBase64AFile(base64String: string, nombreArchivo?: string): File {
    // Decodificar el string Base64
    const binaryString = atob(base64String);

    // Convertir el string binario a un array de bytes
    const bytes = new Uint8Array(binaryString.length);
    for (let i = 0; i < binaryString.length; i++) {
        bytes[i] = binaryString.charCodeAt(i);
    }

    // Crear el objeto Blob
    const blob = new Blob([bytes], { type: 'application/octet-stream' });

    // Crear un objeto File a partir del Blob
    const file = new File([blob], nombreArchivo || 'archivo'); // Se puede proporcionar un nombre de archivo opcional

    return file;
}