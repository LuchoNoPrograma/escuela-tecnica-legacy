package com.uap.cpeyfp.model.service.impls;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import com.sun.jdi.event.ExceptionEvent;
import org.apache.commons.io.FileUtils;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.uap.cpeyfp.model.service.interfaces.IArchivoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
@RequiredArgsConstructor
public class ArchivoServiceImpl implements IArchivoService {
    @Override
    public String subirArchivo(MultipartFile archivo, String directorioObjetivo) {
        String uniqueFilename = UUID.randomUUID() + "_" + archivo.getOriginalFilename();

        Path rutaDirectorio = Path.of(directorioObjetivo);
        Path rutaArchivo = rutaDirectorio.resolve(uniqueFilename);
        Path rutaAbsoluta = rutaArchivo.toAbsolutePath();

        try {
            // Crear el directorio si no existe
            crearDirectorio(directorioObjetivo);

            log.info("Guardando en la ruta de archivo: " + rutaAbsoluta + "...");
            Files.copy(archivo.getInputStream(), rutaAbsoluta, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            log.error("Error al subir el archivo: " + rutaAbsoluta, e);
            throw new RuntimeException("Error al subir el archivo", e);
        }

        //Retorna el nombre generado
        return uniqueFilename;
    }

    @Override
    public String crearDirectorio(String directorio) {
        Path rutaDirectorio = Paths.get(directorio);
        Path rutaAbsoluta = rutaDirectorio.toAbsolutePath();

        try {
            if (!Files.exists(rutaAbsoluta)) {
                Files.createDirectories(rutaAbsoluta);
                log.info("Directorio creado: " + rutaAbsoluta);
            } else {
                log.info("El directorio ya existe: " + rutaAbsoluta);
            }
        } catch (FileAlreadyExistsException e) {
            log.warn("El directorio ya existe: " + rutaAbsoluta);
        } catch (IOException e) {
            log.error("Error al crear el directorio: " + rutaAbsoluta, e);
            throw new RuntimeException("Error al crear el directorio", e);
        }
        return rutaAbsoluta.toString();
    }

    @Override
    public String subirArchivoPdf(MultipartFile pdf) {
        return this.subirArchivo(pdf, "uploads/pdf");
    }

    @Override
    public String subirArchivoImg(MultipartFile img) {
        return this.subirArchivo(img, "uploads/img");
    }

    @Override
    public Resource descargarArchivoByRutaAndNombreArchivo(String ruta, String nombre) {
        return new FileSystemResource(ruta + nombre);
    }

    @Override
    public byte[] cargarArchivoYTransformarAByteArray(String rutaArchivo) throws IOException{
        //Este codigo lee la imagen y lo transforma a ByteArray
        return FileUtils.readFileToByteArray(new File(rutaArchivo));
    }
}
