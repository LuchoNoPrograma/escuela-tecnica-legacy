package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * DTO de la entidad {@link com.uap.cpeyfp.model.entity.Usuario}
 */
@GenerarTypescript
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UsuarioIniciarSesionDto {
    @Schema(example = "admin")
    @NotNull
    @NotEmpty
    @NotBlank
    private String nombreUsuario;

    @Schema(example = "123")
    @NotNull
    @NotEmpty
    @NotBlank
    private String contrasena;
}