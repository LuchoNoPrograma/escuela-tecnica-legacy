package com.uap.cpeyfp.controller.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.uap.cpeyfp.config.security.JwtService;
import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.controller.dto.UsuarioDto;
import com.uap.cpeyfp.controller.dto.UsuarioIniciarSesionDto;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@Log4j2
@RestController
@RequiredArgsConstructor
@RequestMapping("/jwt-auth/")
@Tag(name = "#jwt-api", description = "Metodos para autenticar usuarios por JWT.")
public class JwtAutenticacionApi {
    private final IUsuarioService usuarioService;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /*
     * Metodo de seguridad para autenticar un usuario y retornar el JWT generado
     * */
    @Operation(summary = "Autenticar usuario", description = "Metodo de libre acceso para realizar autenticacion y obtener un JWT")
    @PostMapping("/generar-token")
    public ResponseEntity<String> autenticarYGenerarToken(@RequestBody UsuarioIniciarSesionDto usuarioIniciarSesionDto) throws JsonProcessingException {
        //Realizamos una autenticacion por medio de SpringSecurity, que ya se encargara de realizar la autenticacion
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(usuarioIniciarSesionDto.getNombreUsuario(), usuarioIniciarSesionDto.getContrasena())
        );

        //Tranformamos de la autenticacion a una clase UserDetails que es el Usuario de Spring Security
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        return ResponseEntity.status(HttpStatus.OK).body(jwtService.generarToken(userDetails));
    }


    @Operation(summary = "Obtener usuario autenticado", description = "Metodo que requiere un JWT para obtener el usuario autenticado")
    @GetMapping("/obtener-usuario-autenticado")
    public ResponseEntity<UsuarioDto> obtenerUsuarioAutenticado(Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        Usuario usuarioEncontrado = usuarioService.buscarPorNombreUsuario(userDetails.getUsername());
        UsuarioDto usuarioDto = UsuarioDto.builder()
                .nombreUsuario(usuarioEncontrado.getNombreUsuario())
                .personaSimpleDto(modelMapper.map(usuarioEncontrado.getPersona(), PersonaSimpleDto.class))
                .build();
        System.out.println("nombre "+ usuarioDto.getPersonaSimpleDto().getNombre());
        return ResponseEntity.status(HttpStatus.OK).body(usuarioDto);
    }
}
