package com.uap.cpeyfp.controller.dto;

import java.io.Serializable;
import java.util.Date;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.model.entity.Turno;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Preinscripcion}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class PreinscripcionDto implements Serializable {
    private Long idPreinscripcion;
    private Date hora;
    private Date fecha;
    private CursoDto curso;
    private PersonaSimpleDto persona;
    private NivelAcademicoDto nivelAcademico;
    private InstitucionDto institucionDto;
    private Integer nroComprobante;
    private Date fechaDeposito;
    private TurnoDto turno;
    private String observacion;
}