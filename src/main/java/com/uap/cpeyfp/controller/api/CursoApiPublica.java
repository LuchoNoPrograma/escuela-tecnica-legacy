package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.CursoPublicoDto;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/curso")
@CrossOrigin(origins = "*")
public class CursoApiPublica {
    private final ModelMapper modelMapper;
    private final ICursoService cursoService;
    private final IArchivoService archivoService;

    @GetMapping
    public ResponseEntity<List<CursoPublicoDto>> findCursos() {
        List<CursoPublicoDto> listaCursos = cursoService.findAll().stream().map(c -> modelMapper.map(c, CursoPublicoDto.class)).toList();
        return ResponseEntity.status(200).body(listaCursos);
    }

    @GetMapping("/img/{idCurso}")
    public ResponseEntity<Resource> imgAficheCurso(@PathVariable Long idCurso) {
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

    @GetMapping("/ficha-tecnica/{idCurso}")
    public ResponseEntity<Resource> fichaTecnicaCurso(@PathVariable Long idCurso){
        Curso curso = cursoService.findById(idCurso);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/curso/" + idCurso + "/";
        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, curso.getFichaTecnica());
        HttpHeaders headers = new HttpHeaders();
        headers.setAccessControlExposeHeaders(List.of(HttpHeaders.CONTENT_DISPOSITION));
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}
