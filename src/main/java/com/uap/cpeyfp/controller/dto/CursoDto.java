package com.uap.cpeyfp.controller.dto;

import java.time.LocalDate;
import java.util.List;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Turno;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@GenerarTypescript
public class CursoDto {
    private Long idCurso;
    private String nombreCurso;
    private LocalDate fechaInicio;
    private String fechaInicioText;
    private LocalDate fechaFin;
    private String fechaFinText;
    private LocalDate fechaLimitePreinscripcion;
    private String fechaLimitePreinscripcionText;
    private Estado estado;
    private String afiche;
    private String plantilla;
    private String expositor;
    private String cargaHoraria;
    private String plCredencial;
    private String fichaTecnica;
    private Integer nroInscritosTutores;
    private Integer nroInscritosMatriculas;
    
    private String nroPragrama;
    private Integer periodo;
    private Integer gestion;

    private UnidadDto unidad;
    private NivelDto nivel;
    private CategoriaDto categoria;
    private ModalidadDto modalidad;
    private List<ArancelDto> costos;
    private List<TurnoDto> listaTurnos;
}