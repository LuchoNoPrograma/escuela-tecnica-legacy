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
public class UnidadDto {
    
    private Long idUnidad;
    private String nombreUnidad;
    private String sigla;
    
}
