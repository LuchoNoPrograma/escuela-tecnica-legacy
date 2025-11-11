package com.uap.cpeyfp.model.entity;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "detalle_pago")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetallePago extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetallePago;

    private Double debe;
    private Double habe;
    private String observacion;
    private String comprobanteArchivo;
    private String comprobanteCodigo;
    private String nombreDepositante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pago")
    private Pago pago;
}
