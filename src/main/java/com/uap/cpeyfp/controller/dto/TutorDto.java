package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
@Builder
public class TutorDto {
	private Long idTutor;
	private String cv;
	private String certificado;
	private String digital;
	private String plantilla;
	private Estado estado;
	private PersonaSimpleDto personaDto;
	private NivelAcademicoDto nivelAcademicoDto;
	private CursoDto cursoDto;
}
