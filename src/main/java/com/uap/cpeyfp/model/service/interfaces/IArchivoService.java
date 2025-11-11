package com.uap.cpeyfp.model.service.interfaces;

import java.io.IOException;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface IArchivoService {
    String subirArchivo(MultipartFile archivo, String directorioObjetivo);

    String crearDirectorio(String directorio);

    String subirArchivoPdf(MultipartFile pdf);

    String subirArchivoImg(MultipartFile img);

    public Resource descargarArchivoByRutaAndNombreArchivo(String ruta, String nombre);

    byte[] cargarArchivoYTransformarAByteArray(String rutaArchivo) throws IOException;
}
