package com.uap.cpeyfp.controller.api;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.service.interfaces.IPersonaService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/persona")
public class PersonaApi {

    private final IPersonaService personaService;
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa


    // @GetMapping("/{idPersona}")
    // public ResponseEntity<PersonaSimpleDto> buscarPorIdPersona(@PathVariable ("idPersona") Long idPersona)  {
    //     Persona persona = personaService.buscarPorId(idPersona);
    //     return ResponseEntity.ok().body(modelMapper.map(persona, PersonaSimpleDto.class));
    // }
    // @PostMapping("/agregar")
    // public String agregarPersona(HttpServletRequest request, @RequestBody HashMap<String, Object> datos) {
    //     String nombres = datos.get()

    //     return entity;
    // }


    @GetMapping("/{idPersona}")
    public ResponseEntity<PersonaSimpleDto> buscarPorIdPersona(@PathVariable("idPersona") Long idPersona) {
        Persona persona = personaService.findById(idPersona);
        return ResponseEntity.ok().body(modelMapper.map(persona, PersonaSimpleDto.class));
    }

    @GetMapping
    public ResponseEntity<List<PersonaSimpleDto>> listarPersonas() {
        List<PersonaSimpleDto> listaPersonaSimpleDto = personaService.listaPersonas().stream().map(persona -> modelMapper.map(persona, PersonaSimpleDto.class)).toList();
        return ResponseEntity.ok(listaPersonaSimpleDto);
    }

    @PutMapping("/{idPersona}")
    public ResponseEntity<PersonaSimpleDto> actualizarPersona(@PathVariable Long idPersona, @RequestBody PersonaSimpleDto personaSimpleDto) {
        //Transformamos el DTO de la petición a una Entidad
        Persona persona = modelMapper.map(personaSimpleDto, Persona.class);

        //Guardamos en la base de datos
        persona.setIdPersona(idPersona);
        personaService.save(persona);
        return ResponseEntity.ok(personaSimpleDto);
    }

    @PostMapping
    public ResponseEntity<String> crearPersona(@RequestBody PersonaSimpleDto personaSimpleDto) {
        if (personaService.buscarPorCi(personaSimpleDto.getCi()) == null) {
            Persona personaEntidad = modelMapper.map(personaSimpleDto, Persona.class);
        personaService.save(personaEntidad);    
        return ResponseEntity.ok("continua");
        } else {
            return ResponseEntity.ok("Ya existe un registro de persona con este C.I.");
        }
        
    }

    @PutMapping
    public ResponseEntity<Void> modificar(@RequestBody PersonaSimpleDto personaSimpleDto) {
        Persona personaEntidad = modelMapper.map(personaSimpleDto, Persona.class);
        Persona persona = personaService.findById(personaEntidad.getIdPersona());
        persona.setNombre(personaEntidad.getNombre());
        persona.setCi(personaEntidad.getCi());
        persona.setCorreo(personaEntidad.getCorreo());
        persona.setDireccion(personaEntidad.getDireccion());
        persona.setPaterno(personaEntidad.getPaterno());
        persona.setMaterno(personaEntidad.getMaterno());
        persona.setTelefono(personaEntidad.getTelefono());
        personaService.save(persona);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{idPersona}")
    public ResponseEntity<String> eliminarPersona(@PathVariable Long idPersona) {
        personaService.deleteById(idPersona);
        return ResponseEntity.ok("Eliminado");
    }
}
