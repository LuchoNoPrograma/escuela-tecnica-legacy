package com.uap.cpeyfp.model.entity;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tipo_pago")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipoPago extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTipoPago;
    private String nombre;
}
