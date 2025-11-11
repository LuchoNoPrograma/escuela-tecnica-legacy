package com.uap.cpeyfp.model.entity;

import java.io.Serializable;
import java.util.List;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "nivel")
public class Nivel extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNivel;

    private String nombre;

    private String tipo;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "nivel", fetch = FetchType.LAZY)
    private List<Curso> cursos;
}
