package com.uap.cpeyfp.model.entity;

import java.io.Serializable;
import java.util.Date;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "firma")
public class Firma extends AuditoriaRevision {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFirma;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_persona")
	private Persona persona;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_curso")
	private Curso curso;
}
