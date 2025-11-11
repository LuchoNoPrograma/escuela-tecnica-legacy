package com.uap.cpeyfp.model.entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tutor")
public class Tutor extends AuditoriaRevision {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTutor;

	private String cv;

	private String certificado;

	private String digital;

	private String plantilla;

	@Column
    @Temporal(TemporalType.TIME)
    @JsonFormat(pattern = "dd-MM-yy")
	private Date fecha_certificado;

	@Column
    @Temporal(TemporalType.TIME)
    @JsonFormat(pattern = "HH:mm:ss")
	private Date hora_certificado;

	@Column
    @Temporal(TemporalType.DATE)
    @JsonFormat(pattern = "dd-MM-yy")
    private Date fechaRegistro;

    @Column
    @Temporal(TemporalType.TIME)
    @JsonFormat(pattern = "HH:mm:ss")
    private Date horaRegistro;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_curso")
	private Curso curso;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_nivel_academico")
	private NivelAcademico nivelAcademico;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_persona")
	private Persona persona;
}
