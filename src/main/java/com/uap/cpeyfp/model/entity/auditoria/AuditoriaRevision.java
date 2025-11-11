package com.uap.cpeyfp.model.entity.auditoria;

import com.uap.cpeyfp.enums.Estado;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class) //Activa la auditoria para todas las clases que extiendan de esta clase
@SuperBuilder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public abstract class AuditoriaRevision implements Serializable {
    @Serial
    private static final long serialVersionUID = -2851287322656142733L;

    //Requerido anotar con updatable=false de lo contrario se sobreescribe en cada auditoria
    //Utilizar LocalDate para Fechas y LocalDateTime para fechas y horas
    @CreatedDate
    @Column(name = "_registro", updatable = false)
    private LocalDateTime fechaHoraRegistro;

    /**
     * Requerido anotar con updatable=false de lo contrario se sobreescribe en cada auditoria
     *
     * @see com.uap.cpeyfp.config.AuditoryConfig se configura el metodo auditarIdUsuario que retornara un AuditorAware<TipoDato>
     * y registra quien modifico la operacion por la anotacion @CreatedBy
     */
    @CreatedBy
    @Column(name = "_registro_id_usuario", updatable = false)
    private Long registradoPorIdUsuario;

    @LastModifiedDate //Anotacion para la auditoria de modificacion, esto sobreescribe en cada operacion
    @Column(name = "_modificacion")
    private LocalDateTime fechaHoraModificacion;

    @LastModifiedBy //Anotacion para la auditoria de modificacion, esto sobreescribe en cada operacion
    @Column(name = "_modificado_id_usuario")
    private Long modificadoPorIdUsuario;

    @Enumerated(EnumType.STRING)
    @Column(name = "_estado")
    private Estado estado;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    @Transient
    private Estado estadoAnterior;

    @PostLoad
    public void cargarEstadoAnterior() {
        this.estadoAnterior = this.estado;
    }

    @PrePersist
    public void persistirEstado() {
        if (this.estado == null) {
            this.estado = Estado.ACTIVO;
        }
    }

    @PreUpdate
    public void actualizarEstado() {
        if (this.estado == null) {
            this.estado = this.estadoAnterior;
        }
    }
}
