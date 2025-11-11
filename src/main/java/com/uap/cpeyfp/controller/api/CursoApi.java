package com.uap.cpeyfp.controller.api;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.uap.cpeyfp.controller.dto.CategoriaDto;
import com.uap.cpeyfp.controller.dto.CursoDto;
import com.uap.cpeyfp.controller.dto.FormCursoDto;
import com.uap.cpeyfp.controller.dto.ModalidadDto;
import com.uap.cpeyfp.controller.dto.NivelDto;
import com.uap.cpeyfp.controller.dto.UnidadDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.ICategoriaService;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import com.uap.cpeyfp.model.service.interfaces.IMatriculaService;
import com.uap.cpeyfp.model.service.interfaces.IModalidadService;
import com.uap.cpeyfp.model.service.interfaces.INivelService;
import com.uap.cpeyfp.model.service.interfaces.ITutorService;
import com.uap.cpeyfp.model.service.interfaces.IUnidadService;
import com.uap.cpeyfp.model.service.interfaces.TurnoService;

import lombok.RequiredArgsConstructor;

@RestController // Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor // Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/curso") // Anotacion para definir la ruta base de la API
public class CursoApi {
    private final ICursoService cursoService; // Inyeccion de dependencias, en lugar de @Autowired es private final
    private final IUnidadService unidadService;
    private final ICategoriaService categoriaService;
    private final IModalidadService modalidadService;
    private final INivelService nivelService;
    private final IArchivoService archivoService;
    private final ModelMapper modelMapper;
    private final IMatriculaService matriculaService;
    private final ITutorService tutorService;
        private final TurnoService turnoService;

    /**
     * Operacion API REST para crear un nuevo curso
     *
     * @param cursoDto el DTO que contiene la información del curso
     * @return un ResponseEntity con un estado de CREATED(201) si el curso se creó
     *         correctamente
     */
    @PostMapping
    @Transactional(rollbackFor = Exception.class) // si ocurre una excepcion deshacer los cambios de la base de datos
    public ResponseEntity<Void> crearCurso(@RequestPart("data") CursoDto cursoDto, @RequestPart MultipartFile fileImg,
            @RequestPart MultipartFile filePdf) {

        Curso cursoEntidad = modelMapper.map(cursoDto, Curso.class);
        Curso curso = cursoService.save(cursoEntidad);
        String rutaImg = archivoService.subirArchivo(fileImg, "uploads/curso/" + curso.getIdCurso());
        String rutaPdf = archivoService.subirArchivo(filePdf, "uploads/curso/" + curso.getIdCurso());

        curso.setAfiche(rutaImg);
        curso.setFichaTecnica(rutaPdf);
        cursoService.save(curso);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/registrarPlantilla")
    public ResponseEntity<String> registrarPlantilla(@RequestPart("data") CursoDto cursoDto,
            @RequestPart MultipartFile fileImg) {
        try {
            Curso curso = cursoService.findById(cursoDto.getIdCurso());

            String rutaImg = archivoService.subirArchivo(fileImg, "uploads/curso/" + curso.getIdCurso());

            curso.setPlantilla(rutaImg);
            cursoService.save(curso);
            return ResponseEntity.ok("registrado");
        } catch (Exception e) {
            return ResponseEntity.ok("Error: " + e.getMessage());
        }
    }

    @PostMapping("/registrarPlantillaTutor")
    public ResponseEntity<String> registrarPlantillaTutor(@RequestPart("data") CursoDto cursoDto,
            @RequestPart MultipartFile fileImg) {
        try {
            Curso curso = cursoService.findById(cursoDto.getIdCurso());

            String rutaImg = archivoService.subirArchivo(fileImg, "uploads/curso/" + curso.getIdCurso());

            curso.setExpositor(rutaImg);
            cursoService.save(curso);
            return ResponseEntity.ok("registrado");
        } catch (Exception e) {
            return ResponseEntity.ok("Error: " + e.getMessage());
        }
    }

    @GetMapping("/formulario")
    public ResponseEntity<FormCursoDto> crearFormulario() {
        FormCursoDto formulario = FormCursoDto.builder()
                .listaUnidad(unidadService.findAll().stream().map(unidad -> modelMapper.map(unidad, UnidadDto.class))
                        .toList())
                .listaCategoria(categoriaService.findAll().stream()
                        .map(categoria -> modelMapper.map(categoria, CategoriaDto.class)).toList())
                .listaModalidad(modalidadService.findAll().stream()
                        .map(modalidad -> modelMapper.map(modalidad, ModalidadDto.class)).toList())
                .listaNivel(
                        nivelService.findAll().stream().map(nivel -> modelMapper.map(nivel, NivelDto.class)).toList())
                .build();
        return ResponseEntity.ok(formulario);
    }

    @GetMapping("/{idCurso}")
    public ResponseEntity<CursoDto> buscarPorId(@PathVariable Long idCurso) {
        Curso cursoEntidad = cursoService.findById(idCurso);
        return ResponseEntity.ok(modelMapper.map(cursoEntidad, CursoDto.class));
    }

    @GetMapping
    public ResponseEntity<List<CursoDto>> listarCursos() {
        DateTimeFormatter formatoDeseado = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        List<Curso> listaCursos = cursoService.listarCursos();
        List<CursoDto> listaCursosDto = listaCursos.stream().map(curso -> {
            CursoDto cursoDto = modelMapper.map(curso, CursoDto.class);
            cursoDto.setNroInscritosMatriculas(matriculaService.listarMatriculasPorIdCurso(curso.getIdCurso()).size());
            cursoDto.setNroInscritosTutores(tutorService.listaTutoresByIdCurso(curso.getIdCurso()).size());
            //cursoDto.setListaTurnos(curso.getListaTurnos());
            // Verificar y formatear la fecha límite de preinscripción
            LocalDate fechaLimitePreinscripcion = cursoDto.getFechaLimitePreinscripcion();
            LocalDate fechaLimiteInicio = cursoDto.getFechaInicio();
            LocalDate fechaLimiteFinal = cursoDto.getFechaFin();
            if (fechaLimitePreinscripcion != null) {
                String fechaLimiteFormateada = fechaLimitePreinscripcion.format(formatoDeseado);
                String fechaLimiteFormateadaIni = fechaLimiteInicio.format(formatoDeseado);
                String fechaLimiteFormateadaFin = fechaLimiteFinal.format(formatoDeseado);
                // LocalDate nuevaFecha = LocalDate.parse(fechaLimiteFormateada,
                // formatoDeseado);
                // cursoDto.setFechaLimitePreinscripcion(nuevaFecha);
                cursoDto.setFechaLimitePreinscripcionText(fechaLimiteFormateada);
                cursoDto.setFechaInicioText(fechaLimiteFormateadaIni);
                cursoDto.setFechaFinText(fechaLimiteFormateadaFin);
            }
            System.out.println(cursoDto.getFechaLimitePreinscripcion());
            return cursoDto;
        }).toList();

        // primeramente obtenemos una lista de cursos y luego la convertimos en una
        // lista de DTOs
        // con el método .map que lo convierte el class Curso a class CursoDto
        // y por Último retornamos la lista de DTOs
        return ResponseEntity.ok(listaCursosDto);
    }

    /**
     * Operacion API REST para actualizar un Curso existente
     *
     * @param cursoDto el DTO que contiene la información del Curso
     * @return un ResponseEntity con un estado de OK(200) si el costo se actualizó
     *         correctamente
     */
    @PutMapping("/{idCurso}")
    public ResponseEntity<CursoDto> actualizarCurso(@PathVariable Long idCurso, @RequestBody CursoDto cursoDto) {
        // Transformamos el DTO de la petición a una Entidad
        Curso curso = modelMapper.map(cursoDto, Curso.class);

        // Guardamos en la base de datos
        curso.setIdCurso(idCurso);
        cursoService.save(curso);

        return ResponseEntity.ok(cursoDto);
    }

    @PostMapping("/modificar")
    public ResponseEntity<CursoDto> modifificarCurso(@RequestPart("data") CursoDto cursoDto,
            @RequestPart(value = "fileImg", required = false) MultipartFile fileImg,
            @RequestPart(value = "filePdf", required = false) MultipartFile filePdf) {

        DateTimeFormatter formatterInput = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        LocalDate fechaLocalDatePrecioncion = LocalDate.parse(cursoDto.getFechaLimitePreinscripcionText(), formatterInput);
        LocalDate fechaLocalDateFinal = LocalDate.parse(cursoDto.getFechaFinText(), formatterInput);
        LocalDate fechaLocalDateInicio = LocalDate.parse(cursoDto.getFechaInicioText(), formatterInput);
        
        DateTimeFormatter formatterOutput = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateadaPre = fechaLocalDatePrecioncion.format(formatterOutput);
        String fechaFormateadaIni = fechaLocalDateInicio.format(formatterOutput);
        String fechaFormateadaFin = fechaLocalDateFinal.format(formatterOutput);
        LocalDate fechaLocalDatePreincripcionF = LocalDate.parse(fechaFormateadaPre, formatterOutput);
        LocalDate fechaLocalDateFinalF = LocalDate.parse(fechaFormateadaFin, formatterOutput);
        LocalDate fechaLocalDateInicioF = LocalDate.parse(fechaFormateadaIni, formatterOutput);

        Curso cursoEntidad = modelMapper.map(cursoDto, Curso.class);

        System.out.println("FECHA PRE: "+fechaLocalDatePreincripcionF);
        System.out.println("FECHA INI: "+fechaLocalDateInicioF);
        System.out.println("FECHA FIN: "+fechaLocalDateFinalF);

        Curso curso = cursoService.findById(cursoEntidad.getIdCurso());
        curso.setCargaHoraria(cursoEntidad.getCargaHoraria());
        curso.setCategoria(cursoEntidad.getCategoria());
        curso.setEstado(cursoEntidad.getEstado());
        curso.setFechaLimitePreinscripcion(fechaLocalDatePreincripcionF);
        curso.setFechaFin(fechaLocalDateFinalF);
        curso.setFechaInicio(fechaLocalDateInicioF);
        curso.setNivel(cursoEntidad.getNivel());
        curso.setListaTurnos(cursoEntidad.getListaTurnos());
        curso.setNombreCurso(cursoEntidad.getNombreCurso());
        curso.setNroPragrama(cursoEntidad.getNroPragrama());
        curso.setPeriodo(cursoEntidad.getPeriodo());
        curso.setGestion(cursoEntidad.getGestion());
        
        if (fileImg != null) {
            if (!fileImg.getOriginalFilename().equals("sin_archivo_cargado.sin")) {
                String rutaImg = archivoService.subirArchivo(fileImg, "uploads/curso/" + curso.getIdCurso());
                curso.setAfiche(rutaImg);
            }
        }
        if (filePdf != null) {
            if (!filePdf.getOriginalFilename().equals("sin_archivo_cargado.sin")) {
                String rutaPdf = archivoService.subirArchivo(filePdf, "uploads/curso/" + curso.getIdCurso());
                curso.setFichaTecnica(rutaPdf);
            }
        }
        cursoService.save(curso);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * @param idCurso
     * @return ResponseEntity con un estado de NO_CONTENT(204) y su cuerpo vacio
     */
    @DeleteMapping("/{idCurso}")
    public ResponseEntity<Void> deshabilitarCurso(@PathVariable Long idCurso) {
        // Solo deshabilito el estado del curso
        cursoService.deleteById(idCurso);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/finalizar/{idCurso}")
    public ResponseEntity<String> finalizar(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        curso.setEstado(Estado.FINALIZADO);
        cursoService.save(curso);
        return ResponseEntity.ok("Se ha finalizado el curso con éxito.");
    }

    @GetMapping("/habilitar/{idCurso}")
    public ResponseEntity<String> habilitar(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        curso.setEstado(Estado.ACTIVO);
        cursoService.save(curso);
        return ResponseEntity.ok("Se ha habilitado el curso con éxito.");
    }

    @GetMapping("/imgPlantillaCertificado/{idCurso}")
    public ResponseEntity<?> descargarCurriculumTutor(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/curso/" + idCurso + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, curso.getPlantilla());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @GetMapping("/imgPlantillaCertificadoTutor/{idCurso}")
    public ResponseEntity<?> imgPlantillaCertificadoTutor(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/curso/" + idCurso + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, curso.getExpositor());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @GetMapping("/imgAficheCurso/{idCurso}")
    public ResponseEntity<?> imgAficheCurso(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/curso/" + idCurso + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, curso.getAfiche());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @GetMapping("/pdfFichaTecnica/{idCurso}")
    public ResponseEntity<?> pdfFichaTecnica(@PathVariable Long idCurso) {
        Curso curso = cursoService.findById(idCurso);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/curso/" + idCurso + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, curso.getFichaTecnica());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}