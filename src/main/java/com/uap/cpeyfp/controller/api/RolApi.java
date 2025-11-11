package com.uap.cpeyfp.controller.api;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uap.cpeyfp.controller.dto.RolDto;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Rol;
import com.uap.cpeyfp.model.service.interfaces.IRolService;

import lombok.RequiredArgsConstructor;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/rol") //Anotacion para definir la ruta base de la API
public class RolApi {

    private final IRolService rolService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa

    /**
     * Operacion API REST para obtener todos los Roles
     *
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene una lista de Roles
     */
    @GetMapping
    public ResponseEntity<List<RolDto>> obtenerRol() {
        List<Rol> listaRol = rolService.findAll().stream().filter(rol -> !rol.getEstado().equals(Estado.ELIMINADO)).toList(); //Obtenemos de la base de datos una lista de rol entidad

        //Transformamos la lista de rol entidad a una lista de rol DTO
        List<RolDto> listaRolDto = listaRol.stream().map(rol -> modelMapper.map(rol, RolDto.class)).toList();

        return ResponseEntity.ok(listaRolDto);
    }

    /**
     * Operacion API REST para obtener un Rol por su id
     *
     * @param idRol el identificador del Rol
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene el Rol
     */
    @GetMapping("/{idRol}")
    public ResponseEntity<RolDto> buscarRolPorIdRol(@PathVariable Long idRol) {
        Rol rol = rolService.findById(idRol);

        RolDto rolDto = modelMapper.map(rol, RolDto.class);
        return ResponseEntity.ok(rolDto);
    }

    /**
     * Operacion API REST para actualizar el Rol existente
     *
     * @param rolDto el DTO que contiene la información del Costo
     * @return un ResponseEntity con un estado de OK(200) si el costo se actualizó correctamente
     */
    @PutMapping("/{idRol}")
    public ResponseEntity<RolDto> actualizarRol(@PathVariable Long idRol, @RequestBody RolDto rolDto) {
        //Transformamos el DTO de la petición a una Entidad
        Rol rol = modelMapper.map(rolDto, Rol.class);

        //Guardamos en la base de datos
        rol.setIdRol(idRol);
        rolService.save(rol);

        return ResponseEntity.ok(rolDto);
    }

    /**
     * Operacion API REST para crear un nuevo rol
     *
     * @param rolDto el DTO que contiene la información del costo
     * @return un ResponseEntity con un estado de CREATED(201) si el costo se creó correctamente
     */
    @PostMapping
    public ResponseEntity<RolDto> crearRol(@RequestBody RolDto rolDto) {
        //Transformamos el DTO de la petición a una Entidad
        Rol rol = modelMapper.map(rolDto, Rol.class);
        //Guardamos en la base de datos
        rolService.save(rol);
        return ResponseEntity.status(200).body(rolDto);
    }

    /**
     * @param idRol
     * @return ResponseEntity con un estado de NO_CONTENT(204) y su cuerpo vacio
     */
    @DeleteMapping("/{idRol}")
    public ResponseEntity<Void> deshabilitarRol(@PathVariable Long idRol) {
        //Solo deshabilito el estado del rol
        rolService.deleteById(idRol);
        return ResponseEntity.status(200).build();
    }
}
