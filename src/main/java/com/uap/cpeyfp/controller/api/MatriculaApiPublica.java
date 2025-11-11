package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.model.entity.Matricula;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.IMatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.nio.file.Paths;
@RestController
@RequiredArgsConstructor
public class MatriculaApiPublica {
    private final IMatriculaService matriculaService;
    private final IArchivoService archivoService;
    @GetMapping("/matricula/descargarCertificado/{idCurso}/{idMatricula}")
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
    }
}
