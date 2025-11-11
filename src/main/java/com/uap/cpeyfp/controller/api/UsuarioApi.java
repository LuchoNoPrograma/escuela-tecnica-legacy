package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.UsuarioDto;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Anotacion para Controlador de Servicios REST
@RequiredArgsConstructor //Anotacion para realizar la inyeccion/llamado a otros servicios
@RequestMapping("/api/usuario")
public class UsuarioApi {
    private final IUsuarioService usuarioService; //Inyeccion de dependencias, en lugar de @Autowired es private final
    private final ModelMapper modelMapper; //Inyeccion del transformador de DTO a Entidad y Viceversa

    @GetMapping
    public ResponseEntity<List<UsuarioDto>> obtenerusuarios() {
        List<Usuario> listaUser = usuarioService.findAll(); //Obtenemos de la base de datos una lista de usuarios entidad

        //Transformamos la lista de usuarios entidad a una lista de usuarios DTO
        List<UsuarioDto> listaDto = listaUser.stream().map(usuario -> modelMapper.map(usuario, UsuarioDto.class)).toList();

        return ResponseEntity.ok(listaDto);
    }

    /**
     * Operacion API REST para obtener una usuario por su id
     *
     * @param idUsuario el identificador de la usuario
     * @return un ResponseEntity con un estado OK(200) y en su cuerpo tiene la usuario
     */
    @GetMapping("/{idUsuario}")
    public ResponseEntity<UsuarioDto> buscarusuarioPorIdusuario(@PathVariable("idUsuario") Long idUsuario) {
        Usuario usuario = usuarioService.findById(idUsuario);

        UsuarioDto usuarioDto = modelMapper.map(usuario, UsuarioDto.class);
        return ResponseEntity.ok(usuarioDto);
    }

    /**
     * Operacion API REST para crear una nueva usuario
     *
     * @param usuarioDto el DTO que contiene la información de la usuario
     * @return un ResponseEntity con un estado de CREATED(201) si la usuario se creó correctamente
     */
    @PostMapping
    public ResponseEntity<UsuarioDto> crearusuario(@RequestBody UsuarioDto usuarioDto) {
        //Transformamos el DTO de la peticion a una Entidad
        Usuario usuario = modelMapper.map(usuarioDto, Usuario.class);

        //Guardamos en la base de datos
        usuarioService.save(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioDto);
    }

    /**
     * Operacion API REST para actualizar una usuario existente
     *
     * @param usuarioDto el DTO que contiene la información de la usuario
     * @return un ResponseEntity con un estado de OK(200) si la usuario se actualizo correctamente
     */
    @PutMapping("/{idUsuario}")
    public ResponseEntity<UsuarioDto> actualizarUsuario(@PathVariable("idUsuario") Long idUsuario, @RequestBody UsuarioDto usuarioDto) {
        //Transformamos el DTO de la peticion a una Entidad
        Usuario usuario = modelMapper.map(usuarioDto, Usuario.class);

        //Guardamos en la base de datos
        usuarioService.save(usuario);

        return ResponseEntity.ok(usuarioDto);
    }

    /**
     * Operacion API REST para borrar una usuario existente
     *
     * @param idUsuario el identificador de la usuario
     * @return un ResponseEntity con un estado de NO_CONTENT(204) si la usuario se elimino correctamente
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarusuario(@PathVariable Long idUsuario) {
        usuarioService.deleteById(idUsuario);
        return ResponseEntity.noContent().build();
    }
}
