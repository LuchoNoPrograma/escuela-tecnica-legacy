package com.uap.cpeyfp.model.entity;

import java.util.List;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "nivel_academico")
public class NivelAcademico extends AuditoriaRevision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNivelAcademico;

    private String nivel;

    private String sigla;

    @OneToMany(mappedBy = "nivelAcademico", fetch = FetchType.LAZY)
    private List<Arancel> listaCosto;

    @OneToMany(mappedBy = "nivelAcademico", fetch = FetchType.LAZY)
    private List<Tutor> listaTutor;

    @OneToMany(mappedBy = "nivelAcademico", fetch = FetchType.LAZY)
    private List<Estudiante> listaEstudiante;

    @OneToMany(mappedBy = "nivelAcademico", fetch = FetchType.LAZY)
    private List<Matricula> listaMatriculas;
}
