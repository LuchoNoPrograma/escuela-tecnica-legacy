package com.uap.cpeyfp.model.service.impls;

import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfSignatureAppearance;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.security.BouncyCastleDigest;
import com.itextpdf.text.pdf.security.ExternalDigest;
import com.itextpdf.text.pdf.security.ExternalSignature;
import com.itextpdf.text.pdf.security.MakeSignature;
import com.itextpdf.text.pdf.security.PrivateKeySignature;
import com.uap.cpeyfp.model.service.interfaces.ICertificadoService;

@Service
public class CertificadoServiceImpl implements ICertificadoService {
    private final Logger log = LoggerFactory.getLogger(getClass());

    public String credencial(String qr, String fondo, String nombre, String ci, String universidad, String ruta,
                             String codigo) {
        try {
            // create a new document

            Document document = new Document(PageSize.A4, 70, 150, 200, 10);
            PdfWriter.getInstance(document, new FileOutputStream(ruta + ".pdf"));

            document.open();
            Image imagen = Image.getInstance(fondo);

            document.add(new Paragraph(""));
            // add a couple of blank lines
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);

            imagen.setAbsolutePosition(0f, 0f);
            document.add(imagen);

            imagen = Image.getInstance(qr);

            imagen.setAbsolutePosition(200f, 400f);
            document.add(imagen);

            // =================================================================================
            Paragraph parafo = new Paragraph("NOMBRE:", new Font(Font.FontFamily.HELVETICA, 25, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            parafo = new Paragraph(nombre, new Font(Font.FontFamily.HELVETICA, 23, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);

            document.add(parafo);

            // =================================================================================

            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 8, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            // =================================================================================
            parafo = new Paragraph("CARNET DE IDENTIDAD:", new Font(Font.FontFamily.HELVETICA, 25, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            parafo = new Paragraph(ci, new Font(Font.FontFamily.HELVETICA, 23, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);

            document.add(parafo);

            // =================================================================================

            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 8, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            // =================================================================================
            parafo = new Paragraph("UNIVERSIDAD:", new Font(Font.FontFamily.HELVETICA, 25, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            parafo = new Paragraph(universidad, new Font(Font.FontFamily.HELVETICA, 23, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);

            document.add(parafo);

            // =================================================================================

            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 8, 1));
            parafo.setAlignment(Element.ALIGN_LEFT);
            document.add(parafo);

            // =================================================================================

            parafo.clear();
            document.close();

            return codigo + ".pdf";
        } catch (Exception e) {
            System.out.print(e.getMessage());
            return null;
        }
    }

    public void sign(String keystore, char[] password, int level, String src, String dest)
            throws GeneralSecurityException, IOException, DocumentException {

        System.out.print(keystore + " " + password.toString() + " " + level + " " + src + " " + dest);

        KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
        ks.load(new FileInputStream(keystore), password);
        String alias = (String) ks.aliases().nextElement();
        PrivateKey pk = (PrivateKey) ks.getKey(alias, password);
        Certificate[] chain = ks.getCertificateChain(alias);
        // Creating the reader and the stamper
        PdfReader reader = new PdfReader(src);
        FileOutputStream os = new FileOutputStream(dest);
        PdfStamper stamper = PdfStamper.createSignature(reader, os, '\0', null, true);
        // Creating the appearance
        PdfSignatureAppearance appearance = stamper.getSignatureAppearance();
        // appearance.setVisibleSignature(name);
        appearance.setReason("USIC Unidad de Sistemas de Informacion y Comunicacion");
        appearance.setLocation("Cobija - Pando");
        appearance.setCertificationLevel(level);
        // Creating the signature
        ExternalSignature pks = new PrivateKeySignature(pk, "SHA-256", "BC");
        ExternalDigest digest = new BouncyCastleDigest();
        MakeSignature.signDetached(appearance, digest, pks, chain, null, null, null, 0, MakeSignature.CryptoStandard.CMS);

        os.close();
        stamper.close();
        reader.close();
    }


    public String guardarArchivo(MultipartFile archivo) {
        String uniqueFilename = UUID.randomUUID().toString() + "_" + archivo.getOriginalFilename();

        Path rootPath = Paths.get("uploads/").resolve(uniqueFilename);
        Path rootAbsolutPath = rootPath.toAbsolutePath();

        log.info("rootPath: " + rootPath);
        log.info("rootAbsolutPath: " + rootAbsolutPath);

        try {

            Files.copy(archivo.getInputStream(), rootAbsolutPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return uniqueFilename;
    }

    public String certificado(String qr, String nombre, String curso, String nivel, String ruta, String codigo,
                              String aux,
                              String cargaHoraria, String fechaIni, String fechaFin, String tutor, String datos) {
        try {
            // create a new document
            Document document = new Document(PageSize.A4.rotate(), 70, 70, 95, 10);
            PdfWriter.getInstance(document, new FileOutputStream(ruta + ".pdf"));

            String val = "";

            if (fechaFin.equals("null") || fechaFin.equals(null) || fechaFin.equals("") || fechaIni.equals(fechaFin)) {
                val = "DESARROLLADO EL " + fechaIni;
            } else {
                val = "DESARROLLADO DEL " + fechaIni + " AL " + fechaFin;
            }

            String texto = "IMPARTIDO POR: " + tutor + " CON UNA CARGA HORARIA DE " + cargaHoraria + " HORAS ACADÉMICAS "
                    + val;

            // texto = texto + " COMO PARTE DE LAS JORNADAS DE EVALUACIÓN DEL MODELO
            // ACADÉMICO EN LA UNIVERSIDAD AMAZÓNICA DE PANDO";
            // texto = "REALIZADO DE MANERA SATISFACTORIA LOS DÍAS 27, 28, 29 DE NOVIEMBRE
            // DEL 2020 EN OCASIÓN DE LOS XXVII ANIVERSARIO DE LA UNIVERSIDAD AMAZÓNICA DE
            // PANDO";
            // texto = "DESARROLLADO DEL 4 DE JUNIO AL 26 DE JUNIO DEL 2021 CON EL OBJETIVO
            // DE REALZAR EL DEPORTE DENTRO DEL ÁREA DE CIENCIA Y TECNOLOGÍA DIRIGIDO PARA
            // DOCENTE Y ESTUDIANTES";
            // texto = "DONDE SE APRENDIÓ LOS CONCEPTOS BÁSICOS DE CONSERVACIÓN AMBIENTAL Y
            // PROTECCIÓN DE LOS POLINIZADORES CON UNA CARGA HORARIA DE 6 HORAS , Y QUE ESTA
            // APTO PARA HACER EL USO DEL APRENDIZAJE, COMO UN: “GUARDIÁN DE LAS ABEJAS
            // NATIVAS Y DE LA AMAZONIA”";
            int a = 0;

            if (curso.length() <= 65) {
                a = 18;
            }

            if (curso.length() <= 130 && curso.length() >= 65) {
                a = 15;
            }

            if (curso.length() >= 130) {
                a = 12;
            }

            document.open();
            Image imagen = Image.getInstance(qr);

            document.add(new Paragraph(""));
            // add a couple of blank lines
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);

            Paragraph parafo = new Paragraph("A: " + nombre, new Font(Font.FontFamily.HELVETICA, 25, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);

            imagen.setAbsolutePosition(728f, 20f);

            document.add(parafo);
            // parafo = new Paragraph(" ", new Font(Font.FontFamily.HELVETICA, 12, 1));
            // parafo.setAlignment(Element.ALIGN_CENTER);
            // document.add(parafo);

            if (datos != null) {
                parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            } else {
                parafo = new Paragraph(aux, new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            // ==========================================================================
            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 12, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);
            // ==========================================================================

            if (datos != null) {
                parafo = new Paragraph("    ", new Font(Font.FontFamily.HELVETICA, 18, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);

            } else {
                parafo = new Paragraph(curso, new Font(Font.FontFamily.HELVETICA, 18, 1));
                parafo.setSpacingAfter(-10);
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);

                parafo = new Paragraph(nivel, new Font(Font.FontFamily.HELVETICA, 18, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            // ==========================================================================
            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 12, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);
            // ==========================================================================

            if (datos != null) {
                parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 27, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            } else {
                parafo = new Paragraph(texto, new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            document.add(imagen);

            Paragraph p2 = new Paragraph("INCLUYE FIRMA DIGITAL AVALADO POR ADSIB",
                    new Font(Font.FontFamily.HELVETICA, 9, 1));
            p2.setLeading(0, a);
            p2.setAlignment(Element.ALIGN_LEFT);
            document.add(p2);

            document.add(new Paragraph("COD. DE CERTIFICADO: " + codigo, new Font(Font.FontFamily.HELVETICA, 9, 1)));

            parafo.clear();
            document.close();

            return codigo + ".pdf";
        } catch (Exception e) {
            System.out.print(e.getMessage());
            return null;
        }
    }

    public String certificadoT(String qr, String nombre, String curso, String nivel, String ruta, String codigo,
                               String aux,
                               String cargaHoraria, String fechaIni, String fechaFin, String datos) {
        try {
            // create a new document
            Document document = new Document(PageSize.A4.rotate(), 70, 70, 95, 10);
            PdfWriter.getInstance(document, new FileOutputStream(ruta + ".pdf"));

            String val = "";

            if (fechaFin.equals("null") || fechaFin.equals(null) || fechaFin.equals("") || fechaIni.equals(fechaFin)) {
                val = " EL " + fechaIni;
            } else {
                val = " DEL " + fechaIni + " AL " + fechaFin;
            }

            String parrafo = "REALIZADO DE MANERA SATISFACTORIA " + val + " CON UNA CARGA HORARIA DE " + cargaHoraria
                    + " HORAS ACADÉMICAS Y DE ESTA MANERA CONTRIBUIR AL DESARROLLO DEL CONOCIMIENTO A NIVEL NACIONAL E INTERNACIONAL";

            // parrafo = "POR SU PARTICIPACION COMO EXPERTO EN LA MESA SECTORIAL DE
            // VALIDACION DEL DISEÑO CURRICULAR DE LA CARRERA DE INGENIERIA FINANCIERA,
            // REALIZADA EL DIA 29 DE JUNIO DEL AÑO EN CURSO, CON UNA CARGA HORARIA DE 10
            // HORAS ACADEMICAS";

            int a = 0;

            /*
             * , REALIZADA EN OCASIÓN DE LOS XXVII ANIVERSARIO DE NUESTRA CASA SUPERIOR DE
             * ESTUDIOS
             * if (curso.length() <= 60) {
             * a = 21;
             * }
             *
             * if (curso.length() <= 120 && curso.length() >= 60) {
             * a = 18;
             * }
             *
             * if (curso.length() >= 120) {
             * a = 16;
             * }
             */
            if (curso.length() < 70) {
                a = 15;
            }

            if (curso.length() < 120 && curso.length() > 70) {
                a = 13;
            }

            if (curso.length() > 120) {
                a = 10;
            }

            document.open();
            Image imagen = Image.getInstance(qr);

            document.add(new Paragraph(""));
            // add a couple of blank lines
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);
            document.add(Chunk.NEWLINE);

            if (datos != null) {
                document.add(Chunk.NEWLINE);
            }
            imagen.setAbsolutePosition(728f, 20f);

            // =================================================================================
            Paragraph parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 9, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);
            // =================================================================================

            parafo = new Paragraph("A: " + nombre, new Font(Font.FontFamily.HELVETICA, 24, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);

            if (datos != null) {
                parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);

                parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            } else {
                parafo = new Paragraph(aux, new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            // =================================================================================
            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 12, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);
            // =================================================================================

            if (datos != null) {
                parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);

                /*
                 * parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                 * parafo.setAlignment(Element.ALIGN_CENTER);
                 * document.add(parafo);
                 */
            } else {
                parafo = new Paragraph(curso + " " + nivel, new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            // =================================================================================
            parafo = new Paragraph("   ", new Font(Font.FontFamily.HELVETICA, 12, 1));
            parafo.setAlignment(Element.ALIGN_CENTER);
            document.add(parafo);
            // =================================================================================

            document.add(imagen);

            if (datos != null) {
                parafo = new Paragraph("     ", new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            } else {
                parafo = new Paragraph(parrafo, new Font(Font.FontFamily.HELVETICA, 14, 1));
                parafo.setAlignment(Element.ALIGN_CENTER);
                document.add(parafo);
            }

            document.add(Chunk.NEWLINE);

            Paragraph p2 = new Paragraph("INCLUYE FIRMA DIGITAL AVALADO POR ADSIB",
                    new Font(Font.FontFamily.HELVETICA, 9, 1));
            p2.setLeading(0, a);
            p2.setAlignment(Element.ALIGN_LEFT);
            document.add(p2);

            document.add(new Paragraph("COD. DE CERTIFICADO: " + codigo, new Font(Font.FontFamily.HELVETICA, 9, 1)));

            parafo.clear();
            document.close();

            return codigo + ".pdf";
        } catch (Exception e) {
            System.out.print(e.getMessage());
            return null;
        }
    }

    public void QR(String data, String IMG_PATH, int aux) throws FileNotFoundException, IOException {

        int qr_image_width = 120;
        int qr_image_height = 120;
        if (aux != 1) {
            qr_image_width = 210;
            qr_image_height = 210;
        }
        String IMAGE_FORMAT = "png";

        // Encode URL in QR format
        BitMatrix matrix;
        Writer writer = new QRCodeWriter();

        try {
            matrix = writer.encode(data, BarcodeFormat.QR_CODE, qr_image_width, qr_image_height);
        } catch (WriterException e) {
            e.printStackTrace(System.err);
            return;
        }
        // Create buffered image to draw to
        BufferedImage image = new BufferedImage(qr_image_width, qr_image_height, BufferedImage.TYPE_INT_RGB);
        // Iterate through the matrix and draw the pixels to the image
        for (int y = 0; y < qr_image_height; y++) {
            for (int x = 0; x < qr_image_width; x++) {
                int grayValue = (matrix.get(x, y) ? 0 : 1) & 0xff;
                image.setRGB(x, y, (grayValue == 0 ? 0 : 0xFFFFFF));
            }
        }
        // Write the image to a file
        FileOutputStream qrCode = new FileOutputStream(IMG_PATH);
        ImageIO.write(image, IMAGE_FORMAT, qrCode);
        qrCode.close();
    }

    public String plantilla(String archivo, String salida, String plantilla, String codigo)
            throws IOException, DocumentException {
        // Leo el contenido de mi PDF base
        PdfReader reader = new PdfReader(archivo);
        // Creo el stamper especificando el contenido base y el archivo de salida
        PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(salida));
        // Obtengo el contenido del pdf. Si utilizo getUnderContent lo que agregue
        // aparecera debajo del contenido de mi PDF original
        // si utilizo getOverContent los elementos agregados apareceran encima del
        // contenido de mi PDF original
        PdfContentByte cb = stamp.getUnderContent(1);
        // Creo una imagen para agregarla y le pongo propiedades de posicion y escala
        Image image = Image.getInstance(plantilla);
        image.setAbsolutePosition(0, 0);
        image.scalePercent(24);
        // Agrego una imagen, la cual ya tiene las propiedades de posicion
        cb.addImage(image);
        // Cierro el stamper y se crea el archivo.
        stamp.close();
        reader.close();

        return codigo + ".pdf";
    }

    public String getMD5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger number = new BigInteger(1, messageDigest);
            String hashtext = number.toString(16);

            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
            return hashtext;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public void eliminarArchivo(String nombre) {
        // Construye la ruta completa del archivo
        Path ruta = Paths.get("uploads", nombre);

        try {
            // Verificar si el archivo existe y es un archivo regular
            if (Files.exists(ruta) && Files.isRegularFile(ruta)) {
                // Intentar eliminar el archivo
                Files.delete(ruta);
                System.out.println("Archivo eliminado correctamente.");
            } else {
                System.out.println("El archivo no existe o no es un archivo regular.");
            }
        } catch (IOException e) {
            System.out.println("Error al intentar eliminar el archivo: " + e.getMessage());
        }
    }
}
