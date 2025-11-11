# EscuelaTecnica

## Generación de Interfaces de Typescript-Frontend desde DTOs de Java-Backend

Este proyecto utiliza Maven y el complemento TypeScript Generator para generar archivos TypeScript a partir de DTOs Java. Sigue los pasos a continuación para generar los archivos TypeScript desde la raíz del directorio utilizando Maven:

```bash
mvn process-classes -P generar-typescript
```
### Explicación
* mvn: Es el comando principal que usas para interactuar con Maven al Proyecto desde la terminal.
* process-classes: Es una instruccion de Maven que indica cómo se deben procesar el proyecto según lo configurado en el archivo pom.xml. 
<strong>Aqui se generan las Interfaces Typescript</strong>
* -P generar-typescript: Es un perfil configurado que permite la generacion de archivos typescript a las clases que esten anotadas con @GenerarTypescript
# frontend-escuela-tecnica
