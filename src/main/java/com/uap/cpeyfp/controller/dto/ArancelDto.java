package com.uap.cpeyfp.controller.dto;

import java.io.Serializable;

import com.uap.cpeyfp.annotations.GenerarTypescript;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Arancel}
 */
@AllArgsConstructor
@NoArgsConstructor
@GenerarTypescript
@Getter
@Setter
public class ArancelDto implements Serializable {
    private Long idArancel;
    private Double arancelCurso;
    private Double arancelCetificado;
    private NivelAcademicoDto nivelAcademicoDto;
    private CursoDto cursoDto;
}