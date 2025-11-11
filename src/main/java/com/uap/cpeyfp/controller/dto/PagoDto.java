package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class PagoDto {
    private Long idPago;

    private int nroCuotas;
    private Double habe;
    private TIpoPagoDto tipoPago;
}
