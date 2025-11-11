package com.uap.cpeyfp.controller.api;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javax.mail.MessagingException;

import org.modelmapper.ModelMapper;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.controller.dto.PreinscripcionDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Estudiante;
import com.uap.cpeyfp.model.entity.Matricula;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.entity.Preinscripcion;
import com.uap.cpeyfp.model.service.impls.EmailServiceImpl;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import com.uap.cpeyfp.model.service.interfaces.IEstudianteService;
import com.uap.cpeyfp.model.service.interfaces.IMatriculaService;
import com.uap.cpeyfp.model.service.interfaces.IPreinscripcionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/preinscripcion")
public class PreinscripcionApi {
    private final IPreinscripcionService preinscripcionService;
    private final ModelMapper modelMapper;
    private final IEstudianteService estudianteService;
    private final IMatriculaService matriculaService;
    private final SpringTemplateEngine templateEngine;
    private final EmailServiceImpl emailServiceImpl;
    private final ICursoService cursoService;

    /**
     * Operación API REST para obtener todas las Preinscripciones
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una
     *         lista de Preinscripciones
     */
    @GetMapping
    public ResponseEntity<List<PreinscripcionDto>> obtenerPreinscripcion() {
        List<Preinscripcion> listaPreinscripcion = preinscripcionService.findAll().stream()
                .filter(preinscripcion -> preinscripcion.getEstado().equals(Estado.EN_REVISION)).toList(); // Obtenemos
                                                                                                           // de la base
                                                                                                           // de datos
                                                                                                           // una lista
                                                                                                           // de rol
                                                                                                           // entidad

        // Transformamos la lista de rol entidad a una lista de rol DTO
        List<PreinscripcionDto> listaPreinscripcionDto = listaPreinscripcion.stream()
                .map(preinscripcion -> modelMapper.map(preinscripcion, PreinscripcionDto.class)).toList();

        return ResponseEntity.ok(listaPreinscripcionDto);
    }

    // @PostMapping("/{idPreinscripcion}/aprobar")
    // public ResponseEntity<Void> aprobarPreinscrito(@PathVariable Long idPreinscripcion) {
    //     Preinscripcion preinscripcion = preinscripcionService.findById(idPreinscripcion);
    //     Persona persona = preinscripcion.getPersona();
    //     Curso curso = preinscripcion.getCurso();
    //     NivelAcademico nivelAcademico = preinscripcion.getNivelAcademico();

    //     Matricula matricula = new Matricula();
    //     Estudiante estudiante = estudianteService.getEstudiante(persona.getIdPersona());
    //     if (estudiante == null) {
    //         estudiante = new Estudiante();
    //         estudiante.setEstado(Estado.ADMITIDO);
    //         estudiante.setPersona(persona);
    //         estudiante.setNivelAcademico(nivelAcademico);
    //         estudianteService.save(estudiante);
    //     }

    //     matricula.setEstudiante(estudiante);
    //     matricula.setNivelAcademico(nivelAcademico);
    //     matricula.setEstado(Estado.ADMITIDO);
    //     matricula.setFechaMatriculacion(LocalDate.now());
    //     matricula.setCurso(curso);
    //     matricula.setTurno(preinscripcion.getTurno());
    //     matricula.setFechaDeposito(preinscripcion.getFechaDeposito());
    //     matricula.setRutaFotoPago(preinscripcion.getRutaFotoPago());
    //     matricula.setNroComprobante(preinscripcion.getNroComprobante());
    //     matricula.setHoraMatriculacion(LocalTime.now());
    //     matriculaService.save(matricula);
    //     preinscripcion.setEstado(Estado.APROBADO);
    //     preinscripcionService.save(preinscripcion);
    //     enviarCorreoAprobacionMatricula(matricula);

    //     return ResponseEntity.status(200).build();
    // }

    @PostMapping("/aprobar")
    public ResponseEntity<String> aprobarPreinscrito(@RequestBody PreinscripcionDto preinscripcionDto) {
        Preinscripcion preinscripcion = preinscripcionService.findById(preinscripcionDto.getIdPreinscripcion());
        Persona persona = preinscripcion.getPersona();
        Curso curso = preinscripcion.getCurso();
        NivelAcademico nivelAcademico = preinscripcion.getNivelAcademico();

        Matricula matricula = new Matricula();
        Estudiante estudiante = estudianteService.getEstudiante(persona.getIdPersona());
        if (estudiante == null) {
            estudiante = new Estudiante();
            estudiante.setEstado(Estado.ADMITIDO);
            estudiante.setPersona(persona);
            estudiante.setNivelAcademico(nivelAcademico);
            estudianteService.save(estudiante);
        }

        matricula.setEstudiante(estudiante);
        matricula.setNivelAcademico(nivelAcademico);
        matricula.setEstado(Estado.ADMITIDO);
        matricula.setFechaMatriculacion(LocalDate.now());
        matricula.setCurso(curso);
        matricula.setTurno(preinscripcion.getTurno());
        matricula.setFechaDeposito(preinscripcion.getFechaDeposito());
        matricula.setRutaFotoPago(preinscripcion.getRutaFotoPago());
        matricula.setNroComprobante(preinscripcion.getNroComprobante());
        matricula.setHoraMatriculacion(LocalTime.now());
        matricula.setObservacion(preinscripcionDto.getObservacion());
        matriculaService.save(matricula);
        preinscripcion.setEstado(Estado.APROBADO);
        preinscripcionService.save(preinscripcion);
        enviarCorreoAprobacionMatricula(matricula);

        return ResponseEntity.ok("continua");
    }

    @PostMapping("/{idPreinscripcion}/rechazar")
    public ResponseEntity<Void> rechazarPreinscrito(@PathVariable Long idPreinscripcion) {
        Preinscripcion preinscripcion = preinscripcionService.findById(idPreinscripcion);
        preinscripcion.setEstado(Estado.RECHAZADO);
        preinscripcionService.save(preinscripcion);
        return ResponseEntity.status(200).build();
    }

    @GetMapping("/reporte/preinscripciones-por-curso/{idCurso}")
    public ResponseEntity<byte[]> imprimirReportePreinscripcionesPorCurso(@PathVariable Long idCurso,
            Authentication authentication) {
        preinscripcionService.reportePreinscripcionesPorCurso(idCurso, authentication);
        Curso cursoEncontrado = cursoService.findById(idCurso);

        HttpHeaders httpHeaders = new HttpHeaders();
        String nombreArchivo = "PREINSCRIPCIONES DEL " + cursoEncontrado.getNombreCurso().toUpperCase();
        httpHeaders
                .setContentDisposition(ContentDisposition.builder("inline").filename(nombreArchivo + ".pdf").build());
        httpHeaders.setContentType(MediaType.APPLICATION_PDF);

        return ResponseEntity
                .status(200)
                .headers(httpHeaders)
                .body(preinscripcionService.reportePreinscripcionesPorCurso(idCurso, authentication));
    }

    public void enviarCorreoAprobacionMatricula(Matricula matricula) {
        Context context = new Context();
        Persona persona = matricula.getEstudiante().getPersona();
        Curso curso = matricula.getCurso();

        context.setVariable("persona", persona);
        context.setVariable("curso", curso);
        context.setVariable("linkAprobacion",
                "http://http://localhost:8191/CPEyFP-uap/realizarPagoMensaje/" + curso.getIdCurso());

        String asunto = "Notificación del curso";
        String plantilla = "email/matriculacion-email.html";

        String htmlContent = templateEngine.process(plantilla, context);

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

    /**
     * Operacion API REST para obtener todos los Preinscritos
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una
     *         lista de Preinscritos
     */
    @GetMapping("/{idCurso}")
    public ResponseEntity<List<PreinscripcionDto>> obtenerPreinscritosPorCurso(@PathVariable("idCurso") Long idCurso) {
        List<Preinscripcion> listaPreinscripcionPorCurso = preinscripcionService
                .listarPreinscripcionesPorCurso(idCurso);

        // Transformamos la lista de rol entidad a una lista de rol DTO
        List<PreinscripcionDto> listaPreinscripcionDto = listaPreinscripcionPorCurso.stream()
                .map(preinscripcion -> modelMapper.map(preinscripcion, PreinscripcionDto.class)).toList();

        return ResponseEntity.ok(listaPreinscripcionDto);
    }

}
