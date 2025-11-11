package com.uap.cpeyfp.model.service.interfaces;

import com.itextpdf.text.DocumentException;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;

public interface ICertificadoService {

    String credencial(String qr, String fondo, String nombre, String ci, String universidad, String ruta,
                      String codigo);

    void sign(String keystore, char[] password, int level, String src, String dest) throws GeneralSecurityException, IOException, DocumentException;

    String guardarArchivo(MultipartFile archivo);

    String certificado(String qr, String nombre, String curso, String nivel, String ruta, String codigo,
                       String aux,
                       String cargaHoraria, String fechaIni, String fechaFin, String tutor, String datos);

    String certificadoT(String qr, String nombre, String curso, String nivel, String ruta, String codigo,
                        String aux,
                        String cargaHoraria, String fechaIni, String fechaFin, String datos);


    void QR(String data, String IMG_PATH, int aux) throws IOException;

    String plantilla(String archivo, String salida, String plantilla, String codigo) throws IOException, DocumentException;

    String getMD5(String input);

    void eliminarArchivo(String nombre);

}
