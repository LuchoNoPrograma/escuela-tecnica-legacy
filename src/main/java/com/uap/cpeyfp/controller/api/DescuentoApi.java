package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.ArancelDto;
import com.uap.cpeyfp.controller.dto.DescuentoDto;
import com.uap.cpeyfp.controller.dto.NivelAcademicoDto;
import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.entity.Descuento;
import com.uap.cpeyfp.model.service.interfaces.IArancelService;
import com.uap.cpeyfp.model.service.interfaces.IDescuentoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/descuento") //Anotacion para definir la ruta base de la API
public class DescuentoApi {

    private final IDescuentoService descuentoService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final IArancelService arancelService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa

    /**
     * Operacion API REST para crear una nueva descuento
     *
     * @param descuentoDto el DTO que contiene la información del descuentoDto
     * @return un ResponseEntity con un estado de CREATED(201) si el costo se creó correctamente
     */
    @PostMapping("/registrar")
    public ResponseEntity<String> crearDescuento(@RequestBody DescuentoDto descuentoDto) {
        //Transformamos el DTO de la petición a una Entidad
        Descuento descuento = modelMapper.map(descuentoDto, Descuento.class);

        //Guardamos en la base de datos
        descuentoService.save(descuento);

        return ResponseEntity.ok("registrado");
    }

    /**
     * Operacion API REST para obtener todos los Costos
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una lista de Costos
     */
    @GetMapping("/descuentoCurso/{idCurso}")
    public ResponseEntity<List<DescuentoDto>> obtenerDescuento(@PathVariable("idCurso")Long idCurso) {
        List<Descuento> listaDescuento = descuentoService.listaDescuentoCurso(idCurso);
        List<DescuentoDto> listaDescuentoDto = listaDescuento.stream().map(descuento -> {
            DescuentoDto descuentoDto = modelMapper.map(descuento, DescuentoDto.class);
            return descuentoDto;
        }).toList();

        return ResponseEntity.ok(listaDescuentoDto);
    }
}
