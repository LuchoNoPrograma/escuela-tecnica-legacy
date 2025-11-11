package com.uap.cpeyfp.controller.api;
import java.util.List;

import com.uap.cpeyfp.model.entity.Institucion;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.uap.cpeyfp.controller.dto.InstitucionDto;
import com.uap.cpeyfp.model.service.interfaces.IUniversidadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor

@RequestMapping("/api/universidad")
public class InstitucionApi {

    private final IUniversidadService universidadService;
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<InstitucionDto>> obtenerInstitucion() {
        List<Institucion> listaInstitucion = universidadService.findAll(); // Obtenemos de la base de datos una lista de
                                                                           // categorias entidad

        // Transformamos la lista de categorias entidad a una lista de categorias DTO
        List<InstitucionDto> listaInstitucionDto = listaInstitucion.stream()
                .map(universidad -> modelMapper.map(universidad, InstitucionDto.class)).toList();
        return ResponseEntity.ok(listaInstitucionDto);
    }

    @GetMapping("/{idInstitucion}")
    public ResponseEntity<InstitucionDto> buscarInstituciconPorIdInstitucion(@PathVariable Long idInstitucion) {
        Institucion institucion = universidadService.findById(idInstitucion);

        InstitucionDto institucionDto = modelMapper.map(institucion, InstitucionDto.class);
        return ResponseEntity.ok(institucionDto);
    }

    /**
     * Operacion API REST para crear una nueva categoria
     *
     * @param institucionDto el DTO que contiene la información de la categoria
     * @return un ResponseEntity con un estado de CREATED(201) si la categoria se
     *         creó correctamente
     */
    @PostMapping
    public ResponseEntity<InstitucionDto> crearInstitucion(@RequestBody InstitucionDto institucionDto) {
        Institucion institucion = modelMapper.map(institucionDto, Institucion.class);
        universidadService.save(institucion);
        return ResponseEntity.status(HttpStatus.CREATED).body(institucionDto);
    }

    /**
     * Operacion API REST para actualizar una categoria existente
     *
     * @param institucionDto el DTO que contiene la información de la categoria
     * @return un ResponseEntity con un estado de OK(200) si la categoria se
     *         actualizo correctamente
     */
    @PutMapping("/{idInstitucion}")
    public ResponseEntity<InstitucionDto> actualizarInstitucion(@PathVariable Long idInstitucion,
                                                                @RequestBody InstitucionDto institucionDto) {
        Institucion institucion = modelMapper.map(institucionDto, Institucion.class);
        universidadService.save(institucion);
        return ResponseEntity.ok(institucionDto);
    }

    @DeleteMapping
    public ResponseEntity<Void> borrarInstitucion(@PathVariable Long idInstitucion) {
        universidadService.deleteById(idInstitucion);
        return ResponseEntity.noContent().build();
    }
}