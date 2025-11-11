package com.uap.cpeyfp.controller.api;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itextpdf.text.DocumentException;
import com.uap.cpeyfp.controller.dto.CursoDto;
import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.controller.dto.TutorDto;
import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.entity.Tutor;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.ICertificadoService;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import com.uap.cpeyfp.model.service.interfaces.INivelAcademicoService;
import com.uap.cpeyfp.model.service.interfaces.IPersonaService;
import com.uap.cpeyfp.model.service.interfaces.ITutorService;
import com.uap.cpeyfp.model.service.interfaces.UtilidadService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tutor")
public class TutorApi {

    private final ITutorService tutorService;
    private final IPersonaService personaService;
    private final ModelMapper modelMapper;
    private final ICursoService cursoService;
    private final IArchivoService archivoService;
    private final ICertificadoService certificadoService;
    private final UtilidadService utilidadService;
    private final INivelAcademicoService nivelAcademicoService;

    /**
     * @return
     */
    @GetMapping
    public ResponseEntity<List<TutorDto>> obtenerTutores() {
        List<Tutor> listaTutor = tutorService.findAll();
        List<TutorDto> listaTutorDto = listaTutor.stream().map(tutor -> modelMapper.map(tutor, TutorDto.class))
                .toList();

        return ResponseEntity.ok(listaTutorDto);
    }

    @GetMapping("/listaPersonaTutores")
    public ResponseEntity<List<PersonaSimpleDto>> listarPersonas() {
        List<PersonaSimpleDto> listaPersonaSimpleDto = personaService.listaPersonasTutores().stream()
                .map(persona -> modelMapper.map(persona, PersonaSimpleDto.class)).toList();
        return ResponseEntity.ok(listaPersonaSimpleDto);
    }

    @GetMapping("/listaTutores")
    public ResponseEntity<List<TutorDto>> listaTutores() {
        List<TutorDto> listaTutorDto = new ArrayList<>();
        List<Persona> listaPersona = personaService.listaPersonasTutores();
        for (Persona persona : listaPersona) {
            Tutor tutor = tutorService.buscarUltimoTutorByPersonaId(persona.getIdPersona());
            TutorDto tutorDto = modelMapper.map(tutor, TutorDto.class);
            tutorDto.setPersonaDto(modelMapper.map(persona, PersonaSimpleDto.class));
            tutorDto.setNivelAcademicoDto(modelMapper.map(tutor.getNivelAcademico(), NivelAcademicoDto.class));
            listaTutorDto.add(tutorDto);
        }

        return ResponseEntity.ok(listaTutorDto);
    }

    @GetMapping("/ultimoTutor/{personaId}")
    public ResponseEntity<Tutor> obtenerTutorPersona(@PathVariable Long personaId) {
        Tutor tutor = tutorService.buscarUltimoTutorByPersonaId(personaId);
        if (tutor != null) {
            return ResponseEntity.ok(tutor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/listaTutoresCurso/{idCurso}")
    public ResponseEntity<List<TutorDto>> listaTutoresCurso(@PathVariable Long idCurso) {
        List<Tutor> listaTutor = tutorService.listaTutoresByIdCurso(idCurso);
        List<TutorDto> listaTutorDto = listaTutor.stream().map(tutor -> {
            TutorDto tutorDto = modelMapper.map(tutor, TutorDto.class);
            tutorDto.setPersonaDto(modelMapper.map(tutor.getPersona(), PersonaSimpleDto.class));
            tutorDto.setNivelAcademicoDto(modelMapper.map(tutor.getNivelAcademico(), NivelAcademicoDto.class));
            return tutorDto;
        }).toList();

        return ResponseEntity.ok(listaTutorDto);
    }

    /**
     * @param idTutor
     * @return
     */
    @GetMapping("/{idTutor}")
    public ResponseEntity<TutorDto> buscarTutorPorIdTutor(@PathVariable Long idTutor) {
        Tutor tutor = tutorService.findById(idTutor);
        TutorDto tutorDto = modelMapper.map(tutor, TutorDto.class);

        return ResponseEntity.ok(tutorDto);
    }

    @GetMapping(value = "/{idTutor}/detalle")
    public String detalle(@PathVariable(value = "id") Long id, Model model, HttpServletRequest request,
            RedirectAttributes flash, @RequestParam(value = "success", required = false) String success) {
        if (request.getSession().getAttribute("userLog") != null) {
            model.addAttribute("success", success);
            model.addAttribute("personas", personaService.listaPersonasTutores());
            model.addAttribute("costo", new Arancel());

            return "tutor/AdmTutorForm";
        } else {
            return "redirect:/tutor/administrar-tutor";
        }
    }

    /**
     * @param tutorDto
     * @return
     */
    @PostMapping
    public ResponseEntity<String> crearTutor(@RequestPart("data") TutorDto tutorDto,
            @RequestPart MultipartFile filePdf) {
        try {
            if (tutorService.buscarTutorByIdCursoAndCi(tutorDto.getCursoDto().getIdCurso(),
                    tutorDto.getPersonaDto().getCi()) == null) {
                Tutor tutor = modelMapper.map(tutorDto, Tutor.class);
                Tutor tutorGuardado = tutorService.save(tutor);

                String rutaPdf = archivoService.subirArchivo(filePdf, "uploads/tutor/" + tutorGuardado.getIdTutor());
                tutorGuardado.setCv(rutaPdf);
                tutorService.save(tutorGuardado);
                return ResponseEntity.status(200).body("registrado");
            } else {
                return ResponseEntity.status(500).body("Este tutor ya esta registrado en este Curso");
            }

        } catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }
    }

    @PostMapping("/registrarNuevoTutor")
    public ResponseEntity<String> registrarNuevoTutor(@RequestPart("data") PersonaSimpleDto personaDto,
            @RequestPart MultipartFile filePdf) {

        try {
            if (tutorService.buscarTutorByIdCursoAndCi(personaDto.getCursoDto().getIdCurso(),
                    personaDto.getCi()) == null) {
                Persona persona = personaService.buscarPorCi(personaDto.getCi());
                if (persona == null) {
                    Persona personaEntidad = modelMapper.map(personaDto, Persona.class);
                    personaService.save(personaEntidad);

                    Tutor tutor = new Tutor();
                    tutor.setPersona(personaEntidad);
                    tutor.setCurso(cursoService.findById(personaDto.getCursoDto().getIdCurso()));
                    tutor.setNivelAcademico(nivelAcademicoService.findById(personaDto.getNivelAcademicoDto().getIdNivelAcademico()));
                    Tutor tutorGuardado = tutorService.save(tutor);

                    String rutaPdf = archivoService.subirArchivo(filePdf,
                            "uploads/tutor/" + tutorGuardado.getIdTutor());
                    System.out.println(rutaPdf);
                    tutorGuardado.setCv(rutaPdf);
                    tutorService.save(tutorGuardado);
                } else {
                    Persona personaEntidad = modelMapper.map(personaDto, Persona.class);
                    persona.setNombre(personaEntidad.getNombre());
                    persona.setPaterno(personaEntidad.getPaterno());
                    persona.setMaterno(personaEntidad.getMaterno());
                    persona.setDireccion(personaEntidad.getDireccion());
                    persona.setCi(personaEntidad.getCi());
                    persona.setCorreo(personaEntidad.getCorreo());
                    persona.setTelefono(personaEntidad.getTelefono());
                    personaService.save(persona);
                    Tutor tutor = new Tutor();
                    tutor.setPersona(persona);
                    tutor.setCurso(cursoService.findById(personaDto.getCursoDto().getIdCurso()));
                    tutor.setNivelAcademico(nivelAcademicoService.findById(personaDto.getNivelAcademicoDto().getIdNivelAcademico()));
                    Tutor tutorGuardado = tutorService.save(tutor);

                    String rutaPdf = archivoService.subirArchivo(filePdf,
                            "uploads/tutor/" + tutorGuardado.getIdTutor());
                    System.out.println(rutaPdf);
                    tutorGuardado.setCv(rutaPdf);
                    tutorService.save(tutorGuardado);
                }
            } else {
                return ResponseEntity.ok("Este tutor ya esta registrado en este Curso");
            }

            return ResponseEntity.status(HttpStatus.CREATED).body("registrado");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Error:" + e.getMessage());
        }
    }

    /**
     * @param tutorDto
     * @return
     */
    @PutMapping("/{idTutor}")
    public ResponseEntity<TutorDto> actualizarTutor(@PathVariable Long idTutor, @RequestBody TutorDto tutorDto) {
        Tutor tutor = modelMapper.map(tutorDto, Tutor.class);
        tutor.setIdTutor(idTutor);
        tutorService.save(tutor);

        return ResponseEntity.ok(tutorDto);
    }

    /**
     * @param idTutor
     * @return
     */
    @DeleteMapping("/{idTutor}")
    public ResponseEntity<String> borrarTutor(@PathVariable Long idTutor) {
        tutorService.deleteById(idTutor);
        return ResponseEntity.ok("eliminado");
    }

    @GetMapping("/descargarCurriculumTutor/{idTutor}")
    public ResponseEntity<?> descargarCurriculumTutor(@PathVariable Long idTutor) {
        Tutor tutor = tutorService.findById(idTutor);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/tutor/" + idTutor + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, tutor.getCv());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @GetMapping(value = "/generar-tutor/{id_curso}")
    public ResponseEntity<String> generarT(@PathVariable(value = "id_curso") Long id_curso, Model model,
            RedirectAttributes flash,
            HttpServletRequest request, @RequestParam(value = "aux", required = false) String aux,
            @RequestParam(value = "datos", required = false) String datos)
            throws FileNotFoundException, IOException, DocumentException {
        Curso curso = cursoService.findById(id_curso);
        Path rootPath = Paths.get("uploads", "curso", String.valueOf(id_curso));
        Path rootAbsolutPath = rootPath.toAbsolutePath();

        String cur[] = curso.getNombreCurso().split(":");

        String c = "";
        for (int i = 1; i < cur.length; i++) {
            c = c + cur[i] + " ";
        }
        List<Tutor> listaTutores = tutorService.listaTutoresByIdCurso(id_curso);
        for (Tutor tutor : listaTutores) {
            File fichero = new File(rootAbsolutPath + "/" + tutor.getPlantilla());
            if (fichero.delete()) {
                System.out.println("El fichero ha sido borrado satisfactoriamente");
                fichero = new File(rootAbsolutPath + "/" + tutor.getCertificado());
                if (fichero.delete()) {
                    System.out.println("El fichero ha sido borrado satisfactoriamente C");
                } else {
                    System.out.println("El fichero no puede ser borrado C");
                }
            } else {
                System.out.println("El fichero no puede ser borrado");
            }

            certificadoService.QR("http://virtual.uap.edu.bo:8090/CPEyFP-uap/curso/certificadoT/" + tutor.getIdTutor(),
                    rootAbsolutPath + "/" + certificadoService.getMD5(tutor.getIdTutor() + "T") + ".png", 1);

            tutor.setPlantilla(
                    certificadoService.certificadoT(
                            rootAbsolutPath + "/" + certificadoService.getMD5(tutor.getIdTutor() + "T") + ".png",
                            tutor.getNivelAcademico().getSigla() + " " + tutor.getPersona().getNombre() + " "
                                    + tutor.getPersona().getPaterno() + " " + tutor.getPersona().getMaterno(),
                            c, curso.getNivel().getNombre(),
                            rootAbsolutPath + "/" + certificadoService.getMD5(tutor.getIdTutor() + "T"),
                            certificadoService.getMD5(tutor.getIdTutor() + "T"),
                            "POR SU EXCELENTE PARTICIPACIÓN EN " + cur[0] + ":", curso.getCargaHoraria(),
                            utilidadService.fechaTexto(curso.getFechaInicio()),
                            utilidadService.fechaTexto(curso.getFechaFin()), datos));

            tutor.setCertificado("_" + certificadoService.plantilla(rootAbsolutPath + "/" + tutor.getPlantilla(),
                    rootAbsolutPath + "/" + "_" + tutor.getPlantilla(), rootAbsolutPath + "/" + curso.getExpositor(),
                    certificadoService.getMD5(tutor.getIdTutor() + "T")));

            tutor.setFecha_certificado(new Date());
            tutor.setHora_certificado(new Date());
            tutorService.save(tutor);
        }

        return ResponseEntity.ok("Certificados Generados con Exito!");
    }

    @GetMapping("/verCertificado/{idCurso}/{idTutor}")
    public ResponseEntity<?> descargarCurriculumTutor(@PathVariable Long idCurso, @PathVariable Long idTutor) {
        Tutor tutor = tutorService.findById(idTutor);

        Path rootPath = Paths.get("uploads", "curso", String.valueOf(idCurso));
        String ruta = rootPath + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, tutor.getCertificado());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @GetMapping("/verCertificadoSinPlantilla/{idCurso}/{idTutor}")
    public ResponseEntity<?> verCertificadoSinPlantilla(@PathVariable Long idCurso, @PathVariable Long idTutor) {
        Tutor tutor = tutorService.findById(idTutor);

        Path rootPath = Paths.get("uploads", "curso", String.valueOf(idCurso));
        String ruta = rootPath + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, tutor.getPlantilla());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    @PostMapping(value = "/modificarPersonaTutor")
    public void modificar(@RequestPart("data") PersonaSimpleDto personaSimpleDto, @RequestPart(required = false) MultipartFile filePdf) {
        Persona persona = modelMapper.map(personaSimpleDto, Persona.class);
        personaService.save(persona);
        NivelAcademico nivelAcademico = nivelAcademicoService.findById(personaSimpleDto.getNivelAcademicoDto().getIdNivelAcademico());
        Tutor tutor = tutorService.findById(personaSimpleDto.getTutorPersona().getIdTutor());
        tutor.setNivelAcademico(nivelAcademico);
        if (filePdf!=null && !filePdf.isEmpty()) {
            String rutaPdf = archivoService.subirArchivo(filePdf,
                            "uploads/tutor/" + tutor.getIdTutor());
                            System.out.println(rutaPdf);
                            tutor.setCv(rutaPdf);
        } 
        
        tutorService.save(tutor);
    }
}
