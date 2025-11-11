package com.uap.cpeyfp.util;

import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.functions.standard.DateTimeFunctions;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JasperReportManager {
    private static final String REPORT_FOLDER = "classpath:reportes";
    private final ResourceLoader resourceLoader;
    private final String logoCPEyFP = "http://localhost:6969/img/logoCPEyFP.png";
    private final String logoUAP = "http://localhost:6969/img/logoUAP.png";

    public ByteArrayOutputStream compilarAndExportarReporte(String nombreArchivo, Map<String, Object> params, Connection connection) throws IOException, JRException {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        /*ClassPathResource resource = new ClassPathResource(REPORT_FOLDER + File.separator + nombreArchivo);
        InputStream reportStream = resource.getInputStream();*/

        Resource resource = resourceLoader.getResource(REPORT_FOLDER + File.separator + nombreArchivo);
        InputStream reportStream = resource.getInputStream();

        params.put("logo_cpeyfp", this.logoCPEyFP);
        params.put("logo_uap", this.logoUAP);
        params.put("fecha_impresion", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        try {
            JasperDesign jasperDesign = JRXmlLoader.load(reportStream);
            jasperDesign.addImport("static com.uap.cpeyfp.util.JasperFunctions.*");

            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, connection);
            JasperExportManager.exportReportToPdfStream(jasperPrint, stream);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Cerrar la conexión en el bloque finally para garantizar su cierre
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return stream;
    }

}
