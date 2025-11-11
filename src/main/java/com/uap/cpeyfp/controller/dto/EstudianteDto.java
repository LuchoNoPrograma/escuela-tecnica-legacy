package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;
import lombok.*;

import java.io.Serializable;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Estudiante}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@GenerarTypescript
public class EstudianteDto implements Serializable {
    private Estado estado;
    private Long idEstudiante;
    private PersonaSimpleDto persona;
}