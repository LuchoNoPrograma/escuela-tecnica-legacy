package com.uap.cpeyfp.model.entity;

import java.time.LocalDate;
import java.util.List;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import com.uap.cpeyfp.model.service.impls.CursoServiceImpl;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "curso")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Curso extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCurso;

    private String nombreCurso;

    private String nroPragrama;

    private Integer periodo;
    private Integer gestion;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private LocalDate fechaLimitePreinscripcion;

    private String afiche;

    private String plantilla;

    private String expositor;

    private String cargaHoraria;

    private String plCredencial;

    private String fichaTecnica;

    /**
     * campos auxiliares, esto se obtiene desde una consulta SQL, se usa en:
     * @see CursoServiceImpl#listarMatriculasConNInscritosTutoresYMatriculas()
     * */
    @Transient
    private Integer nroInscritosTutores;

    /**
     * campos auxiliares, esto se obtiene desde una consulta SQL, se usa en:
     * @see CursoServiceImpl#listarMatriculasConNInscritosTutoresYMatriculas()
     * */
    @Transient//campos auxiliares, esto se obtiene desde una consulta SQL, util para optimizar las consulta
    private Integer nroInscritosMatriculas;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Tutor> tutors;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Arancel> aranceles;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Matricula> matriculas;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Firma> firmas;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Preinscripcion> preinscripciones;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Descuento> descuentos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad")
    private Unidad unidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_modalidad")
    private Modalidad modalidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nivel")
    private Nivel nivel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

        @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "turno_curso",
            joinColumns = @JoinColumn(name = "id_curso"),
            inverseJoinColumns = @JoinColumn(name = "id_turno"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"id_curso", "id_turno"})
    )
    private List<Turno> listaTurnos;
}
