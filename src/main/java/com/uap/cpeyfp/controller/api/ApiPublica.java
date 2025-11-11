package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.CursoDto;
import com.uap.cpeyfp.controller.dto.CursoPublicoDto;
import com.uap.cpeyfp.controller.dto.InstitucionDto;
import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.controller.dto.PreinscripcionDto;
import com.uap.cpeyfp.controller.dto.TurnoDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Institucion;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.entity.Preinscripcion;
import com.uap.cpeyfp.model.entity.Turno;
import com.uap.cpeyfp.model.service.interfaces.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;


@RequiredArgsConstructor
@RestController
public class ApiPublica {
    private final ModelMapper modelMapper;
    private final IUniversidadService universidadService;
    private final INivelAcademicoService nivelAcademicoService;
    private final IPreinscripcionService preinscripcionService;
    private final IPersonaService personaService;
    private final IEstadisticaService estadisticaService;
    private final JdbcTemplate jdbcTemplate;
    private final IArchivoService archivoService;
    private final IMatriculaService matriculaService;
    private final ICursoService cursoService; 
    private final ITutorService tutorService;
    private final InstitucionService institucionService;
    private final TurnoService turnoService;

    @GetMapping("/institucion")
    public ResponseEntity<List<InstitucionDto>> obtenerUniversidad() {
        List<Institucion> listaInstitucion = universidadService.findAll();
        List<InstitucionDto> listaInstitucionDto = listaInstitucion.stream()
                .map(universidad -> modelMapper.map(universidad, InstitucionDto.class)).toList();
        return ResponseEntity.ok(listaInstitucionDto);
    }

    @GetMapping("/nivel-academico")
    public ResponseEntity<List<NivelAcademicoDto>> obtenerNivelAcademico() {
        List<NivelAcademico> listaNivelAcademico = nivelAcademicoService.findAll();
        List<NivelAcademicoDto> listaNivelAcademicoDto = listaNivelAcademico.stream()
                .map(nivelAcademico -> modelMapper.map(nivelAcademico, NivelAcademicoDto.class)).toList();

        return ResponseEntity.ok(listaNivelAcademicoDto);
    }

    @GetMapping("/listarNivelesArancelCurso/{idCurso}")
    public ResponseEntity<List<NivelAcademicoDto>> listarNivelesArancelCurso(@PathVariable Long idCurso) {
        List<NivelAcademico> listaNivelAcademico = nivelAcademicoService.listarNivelesAcademicosPorIdCurso(idCurso);

        List<NivelAcademicoDto> listaNivelAcademicoDto = listaNivelAcademico.stream().map(nivelAcademico -> modelMapper.map(nivelAcademico, NivelAcademicoDto.class)).toList();

        return ResponseEntity.ok(listaNivelAcademicoDto);
    }

    @GetMapping("/listarTurnosCurso/{idCurso}")
    public ResponseEntity<List<TurnoDto>> listarTurnosCurso(@PathVariable Long idCurso) {
        List<Turno> listaTurnos = turnoService.listarTurnosPorIdCurso(idCurso);

        List<TurnoDto> listaTurnosDto = listaTurnos.stream().map(turno -> modelMapper.map(turno, TurnoDto.class)).toList();

        return ResponseEntity.ok(listaTurnosDto);
    }

    @GetMapping("/persona/ci/{ci}")
    public ResponseEntity<PersonaSimpleDto> obtenerPersona(@PathVariable String ci) {
        Persona personaEncontrada = personaService.buscarPorCi(ci);
        if (personaEncontrada == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(modelMapper.map(personaEncontrada, PersonaSimpleDto.class));
    }

    @PostMapping("/preinscripcion")
    public ResponseEntity<PreinscripcionDto> registrarPreinscripcion(
            @RequestPart("data") PreinscripcionDto preinscripcionDto,
            @RequestPart(value = "fileImg", required = false) MultipartFile fileImg) {
        Preinscripcion preinscripcion = modelMapper.map(preinscripcionDto, Preinscripcion.class);
        Persona persona = preinscripcion.getPersona();
        persona.setInstitucion(institucionService.buscarPorId(preinscripcionDto.getInstitucionDto().getIdInstitucion()));
        personaService.save(persona);

        if (fileImg != null) {
            if (!fileImg.getOriginalFilename().equals("sin_archivo_cargado.sin")) {
                String rutaImg = archivoService.subirArchivo(fileImg, "uploads/preinscripcion/");
                preinscripcion.setRutaFotoPago(rutaImg);
            }
        }

        preinscripcion.setFechaInscripcion(LocalDateTime.now());
        preinscripcion.setPersona(persona);
        preinscripcion.setEstado(Estado.EN_REVISION);
        preinscripcion = preinscripcionService.save(preinscripcion);
        return ResponseEntity.ok(modelMapper.map(preinscripcion, PreinscripcionDto.class));
    }
    // @PostMapping("/preinscripcion")
    // public ResponseEntity<String> registrarPreinscripcion(@RequestPart("data")
    // PreinscripcionDto preinscripcionDto,
    // @RequestPart(value = "fileImg", required = false) MultipartFile fileImg) {

    // Preinscripcion preinscripcion = modelMapper.map(preinscripcionDto,
    // Preinscripcion.class);
    // Persona persona = preinscripcion.getPersona();
    // if (matriculaService.getMatriculaCiAndCurso(persona.getCi(),
    // preinscripcion.getCurso().getIdCurso()) != null) {
    // return ResponseEntity.ok("Ya existe una matricula con este ci en este
    // curso");
    // }
    // if (preinscripcionService.preinscripcionByCursoEnRevision(persona.getCi(),
    // preinscripcion.getCurso().getIdCurso()) != null) {
    // return ResponseEntity.ok("Ya existe una matricula con este ci en este
    // curso");
    // }
    // personaService.save(persona);

    // if (fileImg != null) {
    // if (!fileImg.getOriginalFilename().equals("sin_archivo_cargado.sin")) {
    // String rutaImg = archivoService.subirArchivo(fileImg,
    // "uploads/preinscripcion/");
    // preinscripcion.setRutaFotoPago(rutaImg);
    // }
    // }

    // preinscripcion.setFechaInscripcion(LocalDateTime.now());
    // preinscripcion.setPersona(persona);
    // preinscripcion.setEstado(Estado.EN_REVISION);
    // preinscripcion = preinscripcionService.save(preinscripcion);
    // return ResponseEntity.ok("registrado");
    // }

    @GetMapping("/imgComprobantePago/{idPreincripcion}")
    public ResponseEntity<?> descargarFotoComprobantePago(@PathVariable Long idPreincripcion) {
        Preinscripcion preinscripcion = preinscripcionService.findById(idPreincripcion);

        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/preinscripcion/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta,
                preinscripcion.getRutaFotoPago());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }
    
    @GetMapping("/validarPreinscripcion/{ci}/{idCurso}")
    public ResponseEntity<String> validarPreinscripcion(@PathVariable String ci, @PathVariable Long idCurso) {
        //System.out.println("se ejecuto el metodo validad inscripcion");
        try {
            if (matriculaService.getMatriculaCiAndCurso(ci, idCurso) != null) {
                //System.out.println("matricula existe en este curso");
                return ResponseEntity.ok("Ya existe una matrícula con este CI en este curso");
            }
            if (preinscripcionService.preinscripcionByCursoEnRevision(ci, idCurso) != null) {
                //System.out.println("preinscripción existe en este curso");
                return ResponseEntity.ok("Ya se realizó una preinscripción con este CI en este curso");
            }
            //System.out.println("continua");
            return ResponseEntity.ok("continua");
        } catch (Exception e) {
            System.out.println("error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: " + e.getMessage());
        }
    }

    @GetMapping("/listarCursosConPreincripcionCerrada")
    public ResponseEntity<List<CursoPublicoDto>> listarCursosConPreincripcionCerrada() {
        List<CursoPublicoDto> listaCursos = cursoService.listarCursosConPreincripcionCerrada().stream().map(c -> modelMapper.map(c, CursoPublicoDto.class)).toList();
        return ResponseEntity.status(200).body(listaCursos);
    }

    @GetMapping("/listarCursosConPreincripcionVigente")
    public ResponseEntity<List<CursoPublicoDto>> listarCursosConPreincripcionVigente() {
        List<CursoPublicoDto> listaCursos = cursoService.listarCursosConPreincripcionVigente().stream().map(c -> modelMapper.map(c, CursoPublicoDto.class)).toList();
        return ResponseEntity.status(200).body(listaCursos);
    }

}
