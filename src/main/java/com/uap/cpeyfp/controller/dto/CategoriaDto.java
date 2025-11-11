package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;
import lombok.*;

/**
 * DTO de la entidad {@link com.uap.cpeyfp.model.entity.Categoria}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
@Builder
public class CategoriaDto {
    private Estado estado;
    private Long idCategoria;
    private String nombre;
}