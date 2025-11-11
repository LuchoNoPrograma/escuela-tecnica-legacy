package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.CategoriaDto;
import com.uap.cpeyfp.controller.dto.CursoDto;
import com.uap.cpeyfp.controller.dto.NivelDto;
import com.uap.cpeyfp.controller.dto.NoticiaDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Nivel;
import com.uap.cpeyfp.model.entity.Noticia;
import com.uap.cpeyfp.model.service.interfaces.IArchivoService;
import com.uap.cpeyfp.model.service.interfaces.INoticiaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class NoticiaApi {
    private final INoticiaService noticiaService;
    private final IArchivoService archivoService;
    private final ModelMapper modelMapper;

    /*
     * @RequestMapping("/api/noticia")
     * public String noticia() {
     * return "noticia";
     * }
     */

    @GetMapping("/noticia")
    public ResponseEntity<List<NoticiaDto>> obtenerNoticias() {
        List<Noticia> listaNoticia = noticiaService.listarNoticias();
        List<NoticiaDto> listaNoticiaDto = listaNoticia.stream()
                .map(noticia -> modelMapper.map(noticia, NoticiaDto.class)).toList();
        return ResponseEntity.ok(listaNoticiaDto);
    }

    @GetMapping("/noticia/img/{idNoticia}")
    public ResponseEntity<Resource> imgAficheCurso(@PathVariable Long idNoticia) {
        Noticia noticia = noticiaService.findById(idNoticia);
        Path projectPath = Paths.get("").toAbsolutePath();
        String ruta = projectPath + "/uploads/noticia/" + idNoticia + "/";

        Resource resource = archivoService.descargarArchivoByRutaAndNombreArchivo(ruta, noticia.getImagen());
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename());
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @PostMapping("/api/noticia/registrar")
    @Transactional(rollbackFor = Exception.class) // si ocurre una excepcion deshacer los cambios de la base de datos
    public ResponseEntity<NoticiaDto> crearNoticia(@RequestPart("data") NoticiaDto noticiaDto,
            @RequestPart MultipartFile fileImg) {
        Noticia noticia = modelMapper.map(noticiaDto, Noticia.class);

        Noticia noti = noticiaService.save(noticia);
        String rutaImg = archivoService.subirArchivo(fileImg, "uploads/noticia/" + noti.getIdNoticia());
        noti.setImagen(rutaImg);
        noticiaService.save(noti);
        return ResponseEntity.status(HttpStatus.CREATED).body(noticiaDto);
    }

    @PostMapping("/api/noticia/modificar")
    @Transactional(rollbackFor = Exception.class) // si ocurre una excepcion deshacer los cambios de la base de datos
    public ResponseEntity<NoticiaDto> modificarNoticia(@RequestPart("data") NoticiaDto noticiaDto,
            @RequestPart(value = "fileImg", required = false) MultipartFile fileImg) {
        // TODO: process POST request
        DateTimeFormatter formatterInput = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaLocalDate = LocalDate.parse(noticiaDto.getFechaText(), formatterInput);

        // Convertir LocalDate a java.util.Date
        Instant instant = fechaLocalDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant();
        Date fechaDate = Date.from(instant);

        Noticia noticia = noticiaService.findById(noticiaDto.getIdNoticia());
        noticia.setEnlace(noticiaDto.getEnlace());
        noticia.setTitulo(noticiaDto.getTitulo());
        noticia.setResumen(noticiaDto.getResumen());
        noticia.setFecha(fechaDate);

        if (fileImg != null) {
            if (!fileImg.getOriginalFilename().equals("sin_archivo_cargado.sin")) {
                String rutaImg = archivoService.subirArchivo(fileImg, "uploads/noticia/" + noticia.getIdNoticia());
                noticia.setImagen(rutaImg);
            }
        }
        noticiaService.save(noticia);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("api/noticia/eliminar/{idNoticia}")
    public ResponseEntity<String> finalizar(@PathVariable Long idNoticia) {
        Noticia noticia = noticiaService.findById(idNoticia);
        noticia.setEstado(Estado.ELIMINADO);
        noticiaService.save(noticia);
        return ResponseEntity.ok("Se ha eliminado la noticia con éxito.");
    }
}
