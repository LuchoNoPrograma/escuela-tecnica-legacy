package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@GenerarTypescript
@Builder
public class FormCursoDto {
    private List<UnidadDto> listaUnidad;
    private List<CategoriaDto> listaCategoria;
    private List<ModalidadDto> listaModalidad;
    private List<NivelDto> listaNivel;
}
