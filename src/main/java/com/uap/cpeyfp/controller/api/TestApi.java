package com.uap.cpeyfp.controller.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.uap.cpeyfp.config.security.JwtService;
import com.uap.cpeyfp.controller.dto.UsuarioDto;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.StringToClassMapItem;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TestApi {
    private final ModelMapper modelMapper;
    private final IUsuarioService usuarioService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;



    @GetMapping("/prueba")
    public String prueba() {
        return "Hola, deberia ser publico";
    }

    @PostMapping("/usuario")
    public ResponseEntity<UsuarioDto> registrarNuevoUsuario(@RequestBody UsuarioDto dto) {
        Usuario entidad = modelMapper.map(dto, Usuario.class);

        UsuarioDto usuarioDtoRespuesta = modelMapper.map(usuarioService.save(entidad), UsuarioDto.class);
        return ResponseEntity.status(HttpStatus.OK)
                .header("Accept", "application/json")
                .body(usuarioDtoRespuesta);
    }

    @GetMapping("/api/usuario/{nombreUsuario}")
    public ResponseEntity<UsuarioDto> perfil(@PathVariable String nombreUsuario) {
        Usuario entidad = usuarioService.buscarPorNombreUsuario(nombreUsuario);
        UsuarioDto usuarioDtoRespuesta = UsuarioDto.builder()
                .nombreUsuario(entidad.getNombreUsuario())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(usuarioDtoRespuesta);
    }

    @PostMapping("/generar-token")
    public ResponseEntity<UsuarioDto> authenticateAndGetToken(@RequestBody UsuarioDto peticionIniciarSesion) throws JsonProcessingException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(peticionIniciarSesion.getNombreUsuario(), peticionIniciarSesion.getContrasena())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        UsuarioDto usuarioRespuestaDto = UsuarioDto.builder()
                .nombreUsuario(peticionIniciarSesion.getNombreUsuario())
                .token(jwtService.generarToken(userDetails))
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(usuarioRespuestaDto);
    }
}
