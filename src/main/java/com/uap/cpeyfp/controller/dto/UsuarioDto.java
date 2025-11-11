package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import lombok.*;

import java.io.Serializable;

/**
 * DTO de la entidad {@link com.uap.cpeyfp.model.entity.Usuario}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@GenerarTypescript
public class UsuarioDto {
    private Long idUsuario;

    private String nombreUsuario;
    private String contrasena;
    private String fotoPerfil;

    /*Campo propio del DTO*/
    private String token;

    private PersonaSimpleDto personaSimpleDto;
}