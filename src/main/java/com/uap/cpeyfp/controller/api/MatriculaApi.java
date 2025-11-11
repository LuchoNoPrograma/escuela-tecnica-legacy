package com.uap.cpeyfp.controller.api;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.mail.MessagingException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.uap.cpeyfp.controller.dto.CursoDto;
import com.uap.cpeyfp.controller.dto.MatriculaDto;
import com.uap.cpeyfp.controller.dto.MatriculaEmailDto;
import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.controller.dto.NivelDto;
import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Matricula;
import com.uap.cpeyfp.model.entity.Nivel;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.entity.Tutor;
import com.uap.cpeyfp.model.service.impls.EmailServiceImpl;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.ICertificadoService;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import com.uap.cpeyfp.model.service.interfaces.IMatriculaService;
import com.uap.cpeyfp.model.service.interfaces.INivelAcademicoService;
import com.uap.cpeyfp.model.service.interfaces.IPersonaService;
import com.uap.cpeyfp.model.service.interfaces.ITutorService;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import com.uap.cpeyfp.model.service.interfaces.UtilidadService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@RestController // Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor // Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/matricula")
public class MatriculaApi {
    private final IMatriculaService matriculaService; // Inyeccion de dependencias, en lugar de @Autowired es private
    // final
    private final ICursoService cursoService; // Inyeccion de dependencias, en lugar de @Autowired es private final
    private final IPersonaService personaService; // Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; // Inyeccion del transformador de DTO a Entidad y Viceversa
    private final SpringTemplateEngine templateEngine;
    private final EmailServiceImpl emailServiceImpl;
    private final IUsuarioService usuarioService;
    private final ICertificadoService certificadoService;
    private final IArchivoService archivoService;
    private final ITutorService tutorService;
    private final UtilidadService utilidadService;
    private final INivelAcademicoService nivelAcademicoService; //Inyeccion de dependencias, en lugar de @Autowired es private final

    /**
     * Operacion API REST para obtener todas las matriculas
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una
     *         lista de matriculas
     */
    @GetMapping
    public ResponseEntity<List<MatriculaDto>> obtenermatriculas() {
        List<Matricula> listaMatricula = matriculaService.findAll(); // Obtenemos de la base de datos una lista de
        // matriculas entidad

        // Transformamos la lista de matriculas entidad a una lista de matriculas DTO
        List<MatriculaDto> listamatriculaDto = listaMatricula.stream()
                .map(matricula -> modelMapper.map(matricula, MatriculaDto.class)).toList();

        return ResponseEntity.ok(listamatriculaDto);
    }

    /**
     * Operacion API REST para obtener una matricula por su id
     *
     * @param idMatricula el identificador de la matricula
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene la
     *         matricula
     */
    @GetMapping("/{idMatricula}")
    public ResponseEntity<MatriculaDto> buscarmatriculaPoridMatricula(@PathVariable Long idMatricula) {
        Matricula matricula = matriculaService.findById(idMatricula);

        MatriculaDto matriculaDto = modelMapper.map(matricula, MatriculaDto.class);
        return ResponseEntity.ok(matriculaDto);
    }

    /**
     * Operacion API REST para crear una nueva matricula
     *
     * @param matriculaDto el DTO que contiene la información de la matricula
     * @return un ResponseEntity con un estado de CREATED(201) si la matricula se
     *         creó correctamente
     */
    @PostMapping
    public ResponseEntity<MatriculaDto> crearmatricula(@RequestBody MatriculaDto matriculaDto) {
        // Transformamos el DTO de la peticion a una Entidad
        Matricula matricula = modelMapper.map(matriculaDto, Matricula.class);

        // Guardamos en la base de datos
        matriculaService.save(matricula);

        return ResponseEntity.status(HttpStatus.CREATED).body(matriculaDto);
    }

    /**
     * Operacion API REST para actualizar una matricula existente
     *
     * @param matriculaDto el DTO que contiene la información de la matricula
     * @return un ResponseEntity con un estado de OK(200) si la matricula se
     *         actualizo correctamente
     */
    @PutMapping("/{idMatricula}")
    public ResponseEntity<MatriculaDto> actualizarmatricula(@PathVariable Long idMatricula,
            @RequestBody MatriculaDto matriculaDto) {
        // Transformamos el DTO de la peticion a una Entidad
        Matricula matricula = modelMapper.map(matriculaDto, Matricula.class);

        // Guardamos en la base de datos
        matriculaService.save(matricula);

        return ResponseEntity.ok(matriculaDto);
    }

    /**
     * Operacion API REST para borrar una matricula existente
     *
     * @param idMatricula el identificador de la matricula
     * @return un ResponseEntity con un estado de NO_CONTENT(204) si la matricula se
     *         elimino correctamente
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarmatricula(@PathVariable Long idMatricula) {
        matriculaService.deleteById(idMatricula);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/curso/{idCurso}")
    public ResponseEntity<List<MatriculaDto>> listaByIdCurso(@PathVariable("idCurso") Long idCurso) {
        List<Matricula> listaMatricula = matriculaService.listarMatriculasPorIdCurso(idCurso); // Obtenemos de la base
        // de datos una lista de
        // matriculas entidad

        // Transformamos la lista de matriculas entidad a una lista de matriculas DTO
        List<MatriculaDto> listamatriculaDto = listaMatricula.stream()
                .map(matricula -> modelMapper.map(matricula, MatriculaDto.class)).toList();

        return ResponseEntity.ok(listamatriculaDto);
    }

    @GetMapping("/reporte/matriculados-por-curso/{idCurso}")
    public ResponseEntity<byte[]> reporteMatriculadosPorCurso(@PathVariable Long idCurso, Authentication authentication) {
        matriculaService.reporteMatriculadosPorCurso(idCurso, authentication);
        Curso cursoEncontrado = cursoService.findById(idCurso);

        HttpHeaders httpHeaders = new HttpHeaders();
        String nombreArchivo = "MATRICULADOS DEL  " + cursoEncontrado.getNombreCurso().toUpperCase();
        httpHeaders.setAccessControlExposeHeaders(List.of("Content-Disposition"));
        httpHeaders.setContentDisposition(ContentDisposition.builder("attachment").filename(nombreArchivo + ".pdf").build());
        httpHeaders.setContentType(MediaType.APPLICATION_PDF);

        return ResponseEntity
                .status(200)
                .headers(httpHeaders)
                .body(matriculaService.reporteMatriculadosPorCurso(idCurso, authentication));
    }

    @GetMapping("/reporte/comprobante-matriculacion/{idMatricula}")
    public ResponseEntity<byte[]> imprimirComprobantePreinscripcion(@PathVariable Long idMatricula,
            Authentication authentication) {
        matriculaService.comprobanteMatriculacion(idMatricula, authentication);
        Matricula matricula = matriculaService.findById(idMatricula);

        HttpHeaders httpHeaders = new HttpHeaders();
        String nombreArchivo = "COMPROBANTE_" + matricula.getEstudiante().getPersona().getNombreCompleto().toUpperCase();
        httpHeaders.setContentDisposition(
                ContentDisposition.builder("attachment").filename(nombreArchivo + ".pdf").build());
        httpHeaders.setContentType(MediaType.APPLICATION_PDF);

        return ResponseEntity
                .ok()
                .headers(httpHeaders)
                .body(matriculaService.comprobanteMatriculacion(idMatricula, authentication));
    }

    @GetMapping("/curso/{idCurso}/excel")
    public ResponseEntity<?> exportarExcel(@PathVariable("idCurso") Long idCurso) {
        List<Matricula> listaMatricula = matriculaService.listarMatriculasPorIdCurso(idCurso);

        // Obtener el nombre del curso a partir del idCurso
        Curso curso = cursoService.findById(idCurso);
        String nombreCurso = curso.getNombreCurso(); // Suponiendo que el método getNombre() devuelve el nombre del
                                                     // curso

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Matriculas");

            // Definir el color personalizado
            byte[] rgbColor = new byte[] { (byte) 0x2f, (byte) 0x42, (byte) 0x8c };
            XSSFColor customColor = new XSSFColor(rgbColor, null);

            // Crear un estilo para el título
            CellStyle titleStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font titleFont = workbook.createFont();
            titleFont.setFontHeightInPoints((short) 16);
            titleFont.setBold(true);
            titleFont.setColor(IndexedColors.WHITE.getIndex());
            titleStyle.setFont(titleFont);
            titleStyle.setFillForegroundColor(customColor);
            titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Crear la fila del título y fusionar celdas
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Lista de inscritos en el curso");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));

            // Crear un estilo para los encabezados
            CellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setFontHeightInPoints((short) 12);
            headerFont.setBold(true);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(customColor);
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);

            // Crear fila de encabezados
            Row headerRow = sheet.createRow(1);
            String[] headers = { "#", "Nombre del Inscrito", "C.I.", "Nro Celular", "Email", "Dirección",
                    "Grado Académico" };
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Crear un estilo para las celdas de datos
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setAlignment(HorizontalAlignment.CENTER);

            // Crear filas de datos
            int rowNum = 2;
            int counter = 1; // Contador para el número de registros
            for (Matricula matricula : listaMatricula) {
                Row row = sheet.createRow(rowNum++);

                // Establecer el contador en la primera columna
                Cell cellCounter = row.createCell(0);
                cellCounter.setCellValue(counter++);
                cellCounter.setCellStyle(dataStyle);

                // Llenar las demás columnas con datos
                Cell cellNombre = row.createCell(1);
                cellNombre.setCellValue(matricula.getEstudiante().getPersona().getNombre() + " "
                        + matricula.getEstudiante().getPersona().getPaterno() + " "
                        + matricula.getEstudiante().getPersona().getMaterno());
                cellNombre.setCellStyle(dataStyle);

                Cell cellCi = row.createCell(2);
                cellCi.setCellValue(matricula.getEstudiante().getPersona().getCi());
                cellCi.setCellStyle(dataStyle);

                Cell cellTelefono = row.createCell(3);
                cellTelefono.setCellValue(matricula.getEstudiante().getPersona().getTelefono());
                cellTelefono.setCellStyle(dataStyle);

                Cell cellCorreo = row.createCell(4);
                cellCorreo.setCellValue(matricula.getEstudiante().getPersona().getCorreo());
                cellCorreo.setCellStyle(dataStyle);

                Cell cellDireccion = row.createCell(5);
                cellDireccion.setCellValue(matricula.getEstudiante().getPersona().getDireccion());
                cellDireccion.setCellStyle(dataStyle);

                Cell cellGrado = row.createCell(6);
                cellGrado.setCellValue(matricula.getEstudiante().getNivelAcademico().getNivel());
                cellGrado.setCellStyle(dataStyle);
            }

            // Ajustar el tamaño de las columnas
            sheet.setColumnWidth(0, 5 * 256); // Ancho de la columna del contador
            sheet.setColumnWidth(1, 30 * 256); // Ancho de la columna "Nombre del Inscrito"
            sheet.setColumnWidth(5, 30 * 256); // Ancho de la columna "Dirección"
            for (int i = 2; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Convertir workbook a byte array
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            byte[] excelBytes = bos.toByteArray();

            HttpHeaders headersResponse = new HttpHeaders();
            // Codificar el nombre del archivo en UTF-8
            String nombreArchivo = URLEncoder.encode(nombreCurso, StandardCharsets.UTF_8).replace("+", "%20");
            headersResponse.add("Content-Disposition",
                    "attachment; filename*=UTF-8''" + "LISTA DE MATRICULADOS AL CURSO DE " + nombreArchivo + ".xlsx");

            return new ResponseEntity<>(excelBytes, headersResponse, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/curso/{idCurso}/pdf")
    public ResponseEntity<?> exportarPDF(@PathVariable("idCurso") Long idCurso) {
        List<Matricula> listaMatricula = matriculaService.listarMatriculasPorIdCurso(idCurso);

        // Obtener el nombre del curso a partir del idCurso
        Curso curso = cursoService.findById(idCurso);
        String nombreCurso = curso.getNombreCurso(); // Suponiendo que el método getNombre() devuelve el nombre del
                                                     // curso

        ByteArrayOutputStream bos = new ByteArrayOutputStream();

        try {
            // Crear el documento PDF
            Document document = new Document(PageSize.LETTER);
            PdfWriter.getInstance(document, bos);
            document.open();

            // Añadir el título
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.WHITE);
            PdfPTable titleTable = new PdfPTable(1);
            PdfPCell titleCell = new PdfPCell(new Phrase("Lista de inscritos en el curso", titleFont));
            titleCell.setBackgroundColor(new BaseColor(47, 66, 140));
            titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            titleCell.setPadding(10);
            titleTable.setWidthPercentage(100);
            titleTable.addCell(titleCell);
            document.add(titleTable);
            document.add(Chunk.NEWLINE);

            // Crear la tabla de datos
            PdfPTable table = new PdfPTable(7);
            table.setWidthPercentage(100);
            table.setWidths(new float[] { 1, 3, 2, 2, 3, 3, 3 });

            // Añadir los encabezados
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
            String[] headers = { "#", "Nombre del Inscrito", "C.I.", "Nro Celular", "Email", "Dirección",
                    "Grado Académico" };
            for (String header : headers) {
                PdfPCell headerCell = new PdfPCell(new Phrase(header, headerFont));
                headerCell.setBackgroundColor(new BaseColor(47, 66, 140));
                headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                headerCell.setPadding(5);
                table.addCell(headerCell);
            }

            // Añadir las filas de datos
            Font dataFont = new Font(Font.FontFamily.HELVETICA, 10);
            int counter = 1;
            for (Matricula matricula : listaMatricula) {
                table.addCell(new PdfPCell(new Phrase(String.valueOf(counter++), dataFont)));
                table.addCell(new PdfPCell(new Phrase(matricula.getEstudiante().getPersona().getNombre() + " "
                        + matricula.getEstudiante().getPersona().getPaterno() + " "
                        + matricula.getEstudiante().getPersona().getMaterno(), dataFont)));
                table.addCell(new PdfPCell(new Phrase(matricula.getEstudiante().getPersona().getCi(), dataFont)));
                table.addCell(new PdfPCell(new Phrase(matricula.getEstudiante().getPersona().getTelefono(), dataFont)));
                table.addCell(new PdfPCell(new Phrase(matricula.getEstudiante().getPersona().getCorreo(), dataFont)));
                table.addCell(
                        new PdfPCell(new Phrase(matricula.getEstudiante().getPersona().getDireccion(), dataFont)));
                table.addCell(
                        new PdfPCell(new Phrase(matricula.getEstudiante().getNivelAcademico().getNivel(), dataFont)));
            }

            document.add(table);
            document.close();

            HttpHeaders headersResponse = new HttpHeaders();
            String nombreArchivo = URLEncoder.encode(nombreCurso, StandardCharsets.UTF_8).replace("+", "%20");
            headersResponse.add("Content-Disposition",
                    "attachment; filename*=UTF-8''" + "LISTA DE MATRICULADOS AL CURSO DE " + nombreArchivo + ".pdf");

            return new ResponseEntity<>(bos.toByteArray(), headersResponse, HttpStatus.OK);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/listaMatriculaIdCurso/{idCurso}")
    public ResponseEntity<List<MatriculaDto>> listaMatriculaIdCurso(@PathVariable Long idCurso) {
        List<MatriculaDto> listaMatriculaDto = new ArrayList<>();
        List<Matricula> lsitaMatriculas = matriculaService.listarMatriculasPorIdCurso(idCurso);
        for (Matricula matricula2 : lsitaMatriculas) {
            MatriculaDto matriculaDto = modelMapper.map(matricula2, MatriculaDto.class);
            matriculaDto.setNivelAcademicoDto(modelMapper.map(matricula2.getNivelAcademico(), NivelAcademicoDto.class));
            matriculaDto
                    .setPersonaDto(modelMapper.map(matricula2.getEstudiante().getPersona(), PersonaSimpleDto.class));
            listaMatriculaDto.add(matriculaDto);
        }

        return ResponseEntity.ok(listaMatriculaDto);

    }

    @GetMapping("/ci/{ci}/curso/{idCurso}")
    public ResponseEntity<MatriculaDto> buscarMatriculaByCiAndByCurso(@PathVariable String ci,
            @PathVariable("idCurso") Long idCurso) {
        Matricula matricula = matriculaService.getMatriculaCiAndCurso(ci, idCurso);
        matricula.setCurso(matricula.getCurso());

        MatriculaDto matriculaDto = modelMapper.map(matricula, MatriculaDto.class);
        return ResponseEntity.ok(matriculaDto);
    }

    @GetMapping(value = "/{idMatricula}/email-certificado-individual")
    public ResponseEntity<Void> enviarCertificadoInvididual(@PathVariable Long idMatricula) {
        Matricula matricula = matriculaService.findById(idMatricula);
        Persona persona = matricula.getEstudiante().getPersona();
        Curso curso = matricula.getCurso();
        Nivel nivel = curso.getNivel();

        MatriculaEmailDto matriculaEmailDto = modelMapper.map(matricula, MatriculaEmailDto.class);
        CursoDto cursoDto = modelMapper.map(curso, CursoDto.class);
        NivelDto nivelDto = modelMapper.map(nivel, NivelDto.class);
        cursoDto.setNivel(nivelDto);
        PersonaSimpleDto personaDto = modelMapper.map(persona, PersonaSimpleDto.class);

        matriculaEmailDto.setCurso(cursoDto);
        matriculaEmailDto.setPersonaSimpleDto(personaDto);

        this.enviarCorreoIndividual(matriculaEmailDto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{idMatricula}/email-reprobado-individual")
    public ResponseEntity<Void> notificarReprobadoIndividual(@PathVariable Long idMatricula) {
        Matricula matricula = matriculaService.findById(idMatricula);
        Persona persona = matricula.getEstudiante().getPersona();
        Curso curso = matricula.getCurso();
        Nivel nivel = curso.getNivel();

        MatriculaEmailDto matriculaEmailDto = modelMapper.map(matricula, MatriculaEmailDto.class);
        CursoDto cursoDto = modelMapper.map(curso, CursoDto.class);
        NivelDto nivelDto = modelMapper.map(nivel, NivelDto.class);
        cursoDto.setNivel(nivelDto);
        PersonaSimpleDto personaDto = modelMapper.map(persona, PersonaSimpleDto.class);

        matriculaEmailDto.setCurso(cursoDto);
        matriculaEmailDto.setPersonaSimpleDto(personaDto);

        this.enviarCorreoIndividual(matriculaEmailDto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/curso/{idCurso}/enviar-correos-matriculados")
    public ResponseEntity<String> enviarCorreosTodosMatriculados(@PathVariable Long idCurso) {
        List<Matricula> listaMatricula = matriculaService.listarMatriculasPorIdCurso(idCurso);

        ExecutorService executorService = Executors.newFixedThreadPool(10); // Crear un pool de 10 hilos
        CompletableFuture[] futures = new CompletableFuture[listaMatricula.size()];

        // Para cada matrícula, enviar correo en un hilo separado

        List<MatriculaEmailDto> listaMatriculaEmailDto = listaMatricula.stream().map(matricula -> {
            Persona persona = matricula.getEstudiante().getPersona();
            Curso curso = matricula.getCurso();
            Nivel nivel = curso.getNivel();

            MatriculaEmailDto matriculaEmailDto = modelMapper.map(matricula, MatriculaEmailDto.class);
            CursoDto cursoDto = modelMapper.map(curso, CursoDto.class);
            NivelDto nivelDto = modelMapper.map(nivel, NivelDto.class);
            cursoDto.setNivel(nivelDto);
            PersonaSimpleDto personaDto = modelMapper.map(persona, PersonaSimpleDto.class);

            matriculaEmailDto.setCurso(cursoDto);
            matriculaEmailDto.setPersonaSimpleDto(personaDto);

            return matriculaEmailDto;
        }).toList();

        for (int i = 0; i < listaMatriculaEmailDto.size(); i++) {
            MatriculaEmailDto matriculaEmailDto = listaMatriculaEmailDto.get(i);
            futures[i] = CompletableFuture.runAsync(() -> this.enviarCorreoIndividual(matriculaEmailDto),
                    executorService);
        }

        // Esperar a que todas las tareas se completen
        CompletableFuture<Void> allOf = CompletableFuture.allOf(futures);
        allOf.join();

        executorService.shutdown();
        return ResponseEntity.ok("Se han enviado correos electrónicos a todos los matriculados.");
    }

    public void enviarCorreoIndividual(MatriculaEmailDto matriculaEmailDto) {
        Context context = new Context();
        PersonaSimpleDto persona = matriculaEmailDto.getPersonaSimpleDto();
        CursoDto curso = matriculaEmailDto.getCurso();

        context.setVariable("persona", persona);
        context.setVariable("curso", curso);
        context.setVariable("matricula", matriculaEmailDto);
        context.setVariable("linkCertificado", "http://virtual.uap.edu.bo:6969/matricula/descargarCertificado/" + curso.getIdCurso()+"/"+matriculaEmailDto.getIdMatricula());

        String asunto;
        String plantilla;
        String htmlContent;

        if (matriculaEmailDto.getEstado().equals(Estado.APROBADO)) {
            asunto = "Aprobación del curso";
            plantilla = "email/certificado-email.html";
        } else {
            asunto = "Notificación del curso";
            plantilla = "email/reprobado-email.html";
        }

        htmlContent = templateEngine.process(plantilla, context);

        System.out.println(
                ("Enviando correo para el estudiante " + persona.getNombre() + " del curso " + curso.getNombreCurso())
                        + " - ESTADO DE ENVIO: ");
        try {
            
            emailServiceImpl.enviarEmail(persona.getCorreo(), asunto + " : " + curso.getNombreCurso(), htmlContent);
            System.out.print("EXITO");
        } catch (MessagingException | jakarta.mail.MessagingException e) {
            System.out.print("ERROR");
            throw new RuntimeException("Error al enviar el correo electrónico", e);
        }
    }

    @GetMapping(value = "/generar-certificado/{id_curso}")
    public ResponseEntity<String> generar(@PathVariable(value = "id_curso") Long id_curso,
            HttpServletRequest request, @RequestParam(value = "aux", required = false) String aux,
            @RequestParam(value = "datos", required = false) String datos)
            throws FileNotFoundException, IOException, DocumentException {

        try {
            Curso curso = cursoService.findById(id_curso);

            Path rootPath = Paths.get("uploads", "curso", String.valueOf(id_curso));
            Path rootAbsolutPath = rootPath.toAbsolutePath();

            for (Matricula matricula : matriculaService.listarMatriculasPorIdCurso(id_curso)) {
                if (matricula.getEstado().equals(Estado.APROBADO)) {
                    certificadoService.QR(
                            "http://virtual.uap.edu.bo:8090/CPEyFP-uap/curso/certificado/" + matricula.getIdMatricula(),
                            rootAbsolutPath + "/" + certificadoService.getMD5(matricula.getIdMatricula() + "") + ".png",
                            1);

                    System.out.println("AUX: " + aux);
                    System.out.println("Dato: " + datos);

                    String tut = "";
                    List<Tutor> listaTutores = tutorService.listaTutoresByIdCurso(id_curso);
                    if (listaTutores.size() > 1) {
                        for (Tutor tutor : listaTutores) {
                            char mat[] = tutor.getPersona().getMaterno().toCharArray();
                            tut = tut + tutor.getNivelAcademico().getSigla() + " " + tutor.getPersona().getNombre()
                                    + " "
                                    + tutor.getPersona().getPaterno() + " " + mat[0] + ". ";
                        }
                    } else {
                        for (Tutor tutor : listaTutores) {
                            tut = tut + tutor.getNivelAcademico().getSigla() + " " + tutor.getPersona().getNombre()
                                    + " "
                                    + tutor.getPersona().getPaterno() + " " + tutor.getPersona().getMaterno() + " ";
                        }
                    }

                    String cur[] = matricula.getCurso().getNombreCurso().split(":");

                    if (aux != null) {
                        aux = "POR SU PARTICIPACIÓN EN " + cur[0];
                        File fichero = new File(rootAbsolutPath + "/" + matricula.getPlantilla());
                        if (fichero.delete()) {
                            System.out.println("El fichero ha sido borrado satisfactoriamente");
                        } else {
                            System.out.println("El fichero no puede ser borrado");
                        }
                    } else {
                        aux = "POR SU PARTICIPACIÓN EN EL " + cur[0] + ":";
                    }

                    String cursoText = "";
                    for (int i = 1; i < cur.length; i++) {
                        cursoText = cursoText + cur[i] + " ";
                    }

                    matricula.setCertificado(certificadoService.certificado(
                            rootAbsolutPath + "/" + certificadoService.getMD5(matricula.getIdMatricula() + "") + ".png",
                            matricula.getNivelAcademico().getSigla() + " "
                                    + matricula.getEstudiante().getPersona().getNombre() + " "
                                    + matricula.getEstudiante().getPersona().getMaterno() + " "
                                    + matricula.getEstudiante().getPersona().getPaterno(),
                            cursoText, curso.getNivel().getNombre(),
                            rootAbsolutPath + "/" + certificadoService.getMD5(matricula.getIdMatricula() + ""),
                            certificadoService.getMD5(matricula.getIdMatricula() + ""), aux,
                            curso.getCargaHoraria(),
                            utilidadService.fechaTexto(curso.getFechaInicio()),
                            utilidadService.fechaTexto(curso.getFechaFin()), tut, datos));
                    matricula.setPlantilla(
                            "_" + certificadoService.plantilla(rootAbsolutPath + "/" + matricula.getCertificado(),
                                    rootAbsolutPath + "/" + "_" + matricula.getCertificado(),
                                    rootAbsolutPath + "/" + curso.getPlantilla(),
                                    certificadoService.getMD5(matricula.getIdMatricula() + "")));
                    matriculaService.save(matricula);
                }
            }
            return ResponseEntity.ok("Certificados Generados con Exito!");
        } catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.ok("error:" + e.getMessage());
        }

    }

    /*@GetMapping("/verCertificado/{idCurso}/{idMatricula}")
    public ResponseEntity<?> descargarCurriculumTutor(@PathVariable Long idCurso, @PathVariable Long idMatricula) {
        Matricula matricula = matriculaService.findById(idMatricula);

        Path rootPath = Paths.get("uploads", "curso", String.valueOf(idCurso));
        String ruta = rootPath + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, matricula.getPlantilla());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }*/

    @GetMapping("/verCertificadoSinPlantilla/{idCurso}/{idMatricula}")
    public ResponseEntity<?> verCertificadoSinPlantilla(@PathVariable Long idCurso, @PathVariable Long idMatricula) {
        Matricula matricula = matriculaService.findById(idMatricula);

        Path rootPath = Paths.get("uploads", "curso", String.valueOf(idCurso));
        String ruta = rootPath + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, matricula.getCertificado());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @GetMapping(value = "/vetar/{id_matricula}")
    public ResponseEntity<String> vetar(@PathVariable(value = "id_matricula") Long id_matricula) {
        Matricula matricula = matriculaService.findById(id_matricula);
        matricula.setEstado(Estado.VETADO);

        matriculaService.save(matricula);

        return ResponseEntity.ok("Se completó la operación con éxito");
    }

    @GetMapping(value = "/reatmitir/{id_matricula}")
    public ResponseEntity<String> reatmitir(@PathVariable(value = "id_matricula") Long id_matricula) {
        Matricula matricula = matriculaService.findById(id_matricula);
        matricula.setEstado(Estado.ADMITIDO);

        matriculaService.save(matricula);

        return ResponseEntity.ok("Se completó la operación con éxito");
    }

    @GetMapping(value = "/reprobar/{id_matricula}")
    public ResponseEntity<String> reprobar(@PathVariable(value = "id_matricula") Long id_matricula) {
        Matricula matricula = matriculaService.findById(id_matricula);
        matricula.setEstado(Estado.REPROBADO);

        matriculaService.save(matricula);

        return ResponseEntity.ok("Se completó la operación con éxito");
    }

    @GetMapping(value = "/aprobar/{id_matricula}")
    public ResponseEntity<String> aprobar(@PathVariable(value = "id_matricula") Long id_matricula) {
        Matricula matricula = matriculaService.findById(id_matricula);
        matricula.setEstado(Estado.APROBADO);
        matriculaService.save(matricula);

        return ResponseEntity.ok("Se completó la operación con éxito");
    }

    @PostMapping(value = "/modificarPersonaMatricula")
    public void modificar(@RequestBody PersonaSimpleDto personaSimpleDto) {
        Persona persona = modelMapper.map(personaSimpleDto, Persona.class);
        personaService.save(persona);
        NivelAcademico nivelAcademico = nivelAcademicoService.findById(personaSimpleDto.getNivelAcademicoDto().getIdNivelAcademico());
        Matricula matricula = matriculaService.findById(personaSimpleDto.getMatricula().getIdMatricula());
        matricula.setNivelAcademico(nivelAcademico);
        matriculaService.save(matricula);
    }

}
