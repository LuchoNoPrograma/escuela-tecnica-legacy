package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
@Builder
public class MatriculaDto {
    private Long idMatricula;

    private String certificado;

    private String digital;

    private String plantilla;

    private String credencial;

    private Estado estado;

    private LocalDate fechaMatriculacion;

    private LocalTime horaMatriculacion;

    private String matriculaComprobante;

    private String certificadoComprobante;

    private PersonaSimpleDto personaDto;

    private NivelAcademicoDto nivelAcademicoDto;
}
