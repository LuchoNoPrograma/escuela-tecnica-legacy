package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
@Builder
public class DetallePagoDto {
    private Long idDetallePago;
    private Double debe;
    private Double habe;
    private String observacion;
    private String comprobanteArchivo;
    private String comprobanteCodigo;
    private String nombreDepositante;
    private PagoDto pagoDto;
}
