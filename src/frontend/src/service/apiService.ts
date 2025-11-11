export function simularPeticion(duracion: number) {
    return new Promise((resolve) => {
        setTimeout(() => {
            console.log('Petición simulada completada');
            resolve('Petición completada');
        }, duracion);
    });
}