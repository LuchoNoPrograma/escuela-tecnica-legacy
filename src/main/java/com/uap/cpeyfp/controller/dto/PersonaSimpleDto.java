package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;

import com.uap.cpeyfp.enums.Sexo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * DTO de la entidad {@link com.uap.cpeyfp.model.entity.Persona}
 *
 * Esta clase DTO es para retornar solo los datos que se necesitan de una
 * persona, no se agrega relaciones
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@GenerarTypescript
public class PersonaSimpleDto {
    private Long idPersona;
    private String nombre;
    private String paterno;
    private String materno;
    private String ci;
    private String correo;
    private String telefono;
    private String direccion;
    private LocalDate fechaNacimiento;
    private Sexo sexo;
    private String nombreCompleto;
    private TutorDto tutorPersona;
    private CursoDto cursoDto;
    private NivelAcademicoDto nivelAcademicoDto;
    private MatriculaDto matricula;
    private InstitucionDto institucionDto;
}