package com.uap.cpeyfp.controller.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Curso}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class CursoPublicoDto implements Serializable {

    private Long idCurso;
    private String nombreCurso;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaLimitePreinscripcion;
    private String afiche;
    private String cargaHoraria;
    private String fichaTecnica;
    private List<CursoPublicoTutorDto> tutors;
    private List<CursoPublicoArancelDto> aranceles;
    private String unidadNombreUnidad;
    private String modalidadNombre;
    private String categoriaNombre;
    private List<TurnoDto> listaTurnos;

    /**
     * DTO for {@link com.uap.cpeyfp.model.entity.Tutor}
     */
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class CursoPublicoTutorDto implements Serializable {
        private String nivelAcademicoNivel;
        private String personaNombre;
        private String personaPaterno;
        private String personaMaterno;
        private Estado estado;
    }

    /**
     * DTO for {@link com.uap.cpeyfp.model.entity.Arancel}
     */
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class CursoPublicoArancelDto implements Serializable {
        private Double arancelCurso;
        private Double arancelCetificado;
        private String nivelAcademicoNivel;
    }
}