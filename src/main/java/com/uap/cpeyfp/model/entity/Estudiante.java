package com.uap.cpeyfp.model.entity;

import java.util.List;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiante")
public class Estudiante extends AuditoriaRevision {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idEstudiante;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "estudiante", fetch = FetchType.LAZY)
	private List<Matricula> matriculas;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_nivel_academico")
	private NivelAcademico nivelAcademico;

	@OneToOne
	@JoinColumn(name = "id_persona")
	private Persona persona;
}
