package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Descuento}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class DescuentoDto implements Serializable {
    private Long idDescuento;
    private String monto;
    private String descripcion;
    private CursoDto cursoDto;
}