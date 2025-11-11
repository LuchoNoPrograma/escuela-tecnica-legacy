package com.uap.cpeyfp.controller.dto;

import java.io.Serializable;

import com.uap.cpeyfp.annotations.GenerarTypescript;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.NivelAcademico}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class NivelAcademicoDto implements Serializable {
    private Long idNivelAcademico;
    private String nivel;
    private String sigla;
}