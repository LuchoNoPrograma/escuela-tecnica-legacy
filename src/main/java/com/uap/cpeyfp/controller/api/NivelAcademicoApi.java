package com.uap.cpeyfp.controller.api;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.service.interfaces.INivelAcademicoService;

import lombok.RequiredArgsConstructor;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/nivel-academico") //Anotacion para definir la ruta base de la API
public class NivelAcademicoApi {
    private final INivelAcademicoService nivelAcademicoService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa

    /**
     * Operacion API REST para obtener todos los idNivelAcademico
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una lista de idNivelAcademico
     */
    @GetMapping
    public ResponseEntity<List<NivelAcademicoDto>> obtenerNivelAcademico() {
        List<NivelAcademico> listaNivelAcademico = nivelAcademicoService.findAll(); //Obtenemos de la base de datos una lista de categorias entidad

        //Transformamos la lista de categorias entidad a una lista de categorias DTO
        List<NivelAcademicoDto> listaNivelAcademicoDto = listaNivelAcademico.stream().map(nivelAcademico -> modelMapper.map(nivelAcademico, NivelAcademicoDto.class)).toList();
    
        return ResponseEntity.ok(listaNivelAcademicoDto);
    }

    /**
     * Operacion API REST para obtener un idNivelAcademico por su id
     *
     * @param idNivelAcademico el identificador del idNivelAcademico
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene la categoria
     */
    @GetMapping("/{idNivelAcademico}")
    public ResponseEntity<NivelAcademicoDto> buscarNivelAcademicoPorIdNivelAcademico(@PathVariable Long idNivelAcademico) {
        NivelAcademico nivelAcademico = nivelAcademicoService.findById(idNivelAcademico);

        NivelAcademicoDto nivelAcademicoDto = modelMapper.map(nivelAcademico, NivelAcademicoDto.class);
        return ResponseEntity.ok(nivelAcademicoDto);
    }

    @PostMapping
    public ResponseEntity<NivelAcademicoDto> crearNivelAcademico(@RequestBody NivelAcademicoDto nivelAcademicoDto) {
        NivelAcademico nivelAcademico = modelMapper.map(nivelAcademicoDto, NivelAcademico.class);
        return ResponseEntity.ok(modelMapper.map(nivelAcademicoService.save(nivelAcademico), NivelAcademicoDto.class));
    }

    @PutMapping
    public ResponseEntity<NivelAcademicoDto> actualizarNivelAcademico(@RequestBody NivelAcademicoDto nivelAcademicoDto) {
        NivelAcademico nivelAcademico = modelMapper.map(nivelAcademicoDto, NivelAcademico.class);
        return ResponseEntity.ok(modelMapper.map(nivelAcademicoService.save(nivelAcademico), NivelAcademicoDto.class));
    }

    @DeleteMapping
    public ResponseEntity<NivelAcademicoDto> eliminarNivelAcademico(@RequestBody NivelAcademicoDto nivelAcademicoDto) {
        NivelAcademico nivelAcademico = modelMapper.map(nivelAcademicoDto, NivelAcademico.class);
        nivelAcademicoService.deleteById(nivelAcademico.getIdNivelAcademico());
        return ResponseEntity.notFound().build();
    }
}
