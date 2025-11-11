package com.uap.cpeyfp.controller.api;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uap.cpeyfp.controller.dto.ArancelDto;
import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.service.interfaces.IArancelService;

import lombok.RequiredArgsConstructor;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/costo") //Anotacion para definir la ruta base de la API
public class ArancelApi {

    private final IArancelService costoService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa

    /**
     * Operacion API REST para obtener todos los Costos
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una lista de Costos
     */
    @GetMapping("/costoCurso/{idCurso}")
    public ResponseEntity<List<ArancelDto>> obtenerCosto(@PathVariable("idCurso")Long idCurso) {
        List<Arancel> listaCosto = costoService.listaCostoCurso(idCurso); //Obtenemos de la base de datos una lista de costo entidad
        List<ArancelDto> listaCostoDto = listaCosto.stream().map(costo -> {
            ArancelDto costoDto = modelMapper.map(costo, ArancelDto.class);
            costoDto.setNivelAcademicoDto(modelMapper.map(costo.getNivelAcademico(), NivelAcademicoDto.class));
            return costoDto;
        }).toList();
        //Transformamos la lista de rol entidad a una lista de rol DTO
        //List<CostoDto> listaCostoDto = listaCosto.stream().map(costo -> modelMapper.map(costo, CostoDto.class)).toList();
        
        return ResponseEntity.ok(listaCostoDto);
    }

    /**
     * Operacion API REST para obtener un Costo por su id
     *
     * @param idCosto el identificador del Costo
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene el Rol
     */
    @GetMapping("/{idCosto}")
    public ResponseEntity<ArancelDto> buscarCostoPorId(@PathVariable Long idCosto) {
        Arancel costo = costoService.findById(idCosto);

        ArancelDto costoDto = modelMapper.map(costo, ArancelDto.class);
        costoDto.setNivelAcademicoDto(modelMapper.map(costo.getNivelAcademico(), NivelAcademicoDto.class));
        return ResponseEntity.ok(costoDto);
    }


    /**
     * Operacion API REST para actualizar un Costo existente
     *
     * @param arancelDto el DTO que contiene la información del Costo
     * @return un ResponseEntity con un estado de OK(200) si el costo se actualizó correctamente
     */
    @PutMapping("/{idArancel}")
    public ResponseEntity<ArancelDto> actualizarArancel(@PathVariable Long idArancel, @RequestBody ArancelDto arancelDto) {
        //Transformamos el DTO de la petición a una Entidad
        Arancel arancel = modelMapper.map(arancelDto, Arancel.class);

        //Guardamos en la base de datos
        arancel.setIdArancel(idArancel);
        costoService.save(arancel);

        return ResponseEntity.ok(arancelDto);
    }


    /**
     * Operacion API REST para crear una nueva costo
     *
     * @param costoDto el DTO que contiene la información del costo
     * @return un ResponseEntity con un estado de CREATED(201) si el costo se creó correctamente
     */
    @PostMapping("/registrar")
    public ResponseEntity<String> crearCosto(@RequestBody ArancelDto costoDto) {
        //Transformamos el DTO de la petición a una Entidad
        Arancel costo = modelMapper.map(costoDto, Arancel.class);

        //Guardamos en la base de datos
        costoService.save(costo);

        return ResponseEntity.ok("registrado");
    }

    @PostMapping("/modificar")
    public ResponseEntity<ArancelDto> modificarCosto(@RequestBody ArancelDto costoDto) {
        //Transformamos el DTO de la petición a una Entidad
        Arancel costo = modelMapper.map(costoDto, Arancel.class);

        //Guardamos en la base de datos
        costoService.save(costo);

        return ResponseEntity.status(HttpStatus.CREATED).body(costoDto);
    }

    @GetMapping("/eliminar/{idCosto}")
    public ResponseEntity<String> eliminar(@PathVariable Long idCosto) {
        costoService.deleteById(idCosto);
        return ResponseEntity.ok("eliminado");
    }
}
