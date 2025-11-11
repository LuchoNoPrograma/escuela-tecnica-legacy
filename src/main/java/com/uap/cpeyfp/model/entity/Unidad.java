package com.uap.cpeyfp.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "unidad")
public class Unidad extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUnidad;
    @Column
    private String nombreUnidad;

    @Column
    private String sigla;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "unidad", fetch = FetchType.LAZY)
    private List<Curso> listaCurso;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "unidad", fetch = FetchType.LAZY)
    private List<Usuario> listaUsuario;

    /*
     * RELACION RECURSIVA
     * */
    @ManyToOne
    @JoinColumn(name = "unidad_padre_id")
    @JsonBackReference // Marca esta parte de la relación como "referenciada"
    private Unidad unidadPadre;

    @OneToMany(mappedBy = "unidadPadre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // Marca esta parte de la relación como "gestionada"
    private List<Unidad> subUnidades;
}
