package
		com.uap.cpeyfp.model.entity;

import java.time.LocalDate;
import java.time.LocalTime;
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
@Table(name = "matricula")
public class Matricula extends AuditoriaRevision {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idMatricula;

	private String observacion;

	private Integer nroComprobante;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fechaDeposito;

    @JoinColumn(name = "ruta_foto_pago")
    private String rutaFotoPago;

	private String certificado;

	private String digital;

	private String plantilla;

	private String matriculaComprobante;

	private String certificadoComprobante;

	private String credencial;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_estudiante")
	private Estudiante estudiante;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_curso")
	private Curso curso;

	/*Se utilizará esta columna para indicar la gestion de la matrícula*/
	@Column
	@JsonFormat(pattern = "dd-MM-yy")
	private LocalDate fechaMatriculacion;

	@Column
	@JsonFormat(pattern = "HH:mm:ss")
	private LocalTime horaMatriculacion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_persona")
	private Persona persona;

	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nivel_academico")
    private NivelAcademico nivelAcademico;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_descuento")
	private Descuento descuento;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_turno")
	private Turno turno;
}
