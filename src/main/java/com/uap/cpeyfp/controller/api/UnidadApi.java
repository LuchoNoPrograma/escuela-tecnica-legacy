package com.uap.cpeyfp.controller.api;

import java.util.List;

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

import com.uap.cpeyfp.controller.dto.UnidadDto;
import com.uap.cpeyfp.model.entity.Unidad;
import com.uap.cpeyfp.model.service.interfaces.IUnidadService;

import lombok.RequiredArgsConstructor;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/unidad") 
public class UnidadApi {
    private final IUnidadService unidadService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa
    
    @GetMapping
    public ResponseEntity<List<UnidadDto>> obtenerunidads() {
        List<Unidad> listaUnidad = unidadService.findAll(); //Obtenemos de la base de datos una lista de unidads entidad

        //Transformamos la lista de unidads entidad a una lista de unidads DTO
        List<UnidadDto> listaUnidadDto = listaUnidad.stream().map(unidad -> modelMapper.map(unidad, UnidadDto.class)).toList();

        return ResponseEntity.ok(listaUnidadDto);
    }

    /**
     * Operacion API REST para obtener una unidad por su id
     *
     * @param idUnidad el identificador de la unidad
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene la unidad
     */
    @GetMapping("/{idUnidad}")
    public ResponseEntity<UnidadDto> buscarunidadPorIdunidad(@PathVariable("idUnidad") Long idUnidad) {
        Unidad unidad = unidadService.findById(idUnidad);

        UnidadDto unidadDto = modelMapper.map(unidad, UnidadDto.class);
        return ResponseEntity.ok(unidadDto);
    }

    /**
     * Operacion API REST para crear una nueva unidad
     *
     * @param unidadDto el DTO que contiene la información de la unidad
     * @return un ResponseEntity con un estado de CREATED(201) si la unidad se creó correctamente
     */
    @PostMapping
    public ResponseEntity<UnidadDto> crearunidad(@RequestBody UnidadDto unidadDto) {
        //Transformamos el DTO de la peticion a una Entidad
        Unidad unidad = modelMapper.map(unidadDto, Unidad.class);

        //Guardamos en la base de datos
        unidadService.save(unidad);

        return ResponseEntity.status(HttpStatus.CREATED).body(unidadDto);
    }

    /**
     * Operacion API REST para actualizar una unidad existente
     *
     * @param unidadDto el DTO que contiene la información de la unidad
     * @return un ResponseEntity con un estado de OK(200) si la unidad se actualizo correctamente
     */
    @PutMapping("/{idUnidad}")
    public ResponseEntity<UnidadDto> actualizarunidad(@PathVariable("idUnidad") Long idUnidad, @RequestBody UnidadDto unidadDto) {
        //Transformamos el DTO de la peticion a una Entidad
        Unidad unidad = modelMapper.map(unidadDto, Unidad.class);

        //Guardamos en la base de datos
        unidadService.save(unidad);

        return ResponseEntity.ok(unidadDto);
    }

    /**
     * Operacion API REST para borrar una unidad existente
     *
     * @param idunidad el identificador de la unidad
     * @return un ResponseEntity con un estado de NO_CONTENT(204) si la unidad se elimino correctamente
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarunidad(@PathVariable Long idunidad) {
        unidadService.deleteById(idunidad);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/subUnidades/{idUnidad}")
    public ResponseEntity<List<UnidadDto>> obtenerSubUnidadesByUnidadPadre(@PathVariable("idUnidad") Long idUnidad) {
        List<Unidad> listaUnidad = unidadService.listarSubUnidadesByIdUnidadPadre(idUnidad); //Obtenemos de la base de datos una lista de unidads entidad

        //Transformamos la lista de unidads entidad a una lista de unidads DTO
        List<UnidadDto> listaUnidadDto = listaUnidad.stream().map(unidad -> modelMapper.map(unidad, UnidadDto.class)).toList();

        return ResponseEntity.ok(listaUnidadDto);
    }
}
