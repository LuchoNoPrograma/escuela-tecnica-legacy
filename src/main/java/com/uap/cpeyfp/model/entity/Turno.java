package com.uap.cpeyfp.model.entity;

import java.util.List;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "turno")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Turno extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTurno;
    private String nombre;

    @ManyToMany(mappedBy = "listaTurnos", fetch = FetchType.LAZY)
    private List<Curso> listaCursos;
}
