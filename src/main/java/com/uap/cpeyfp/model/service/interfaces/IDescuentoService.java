package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Descuento;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

import java.util.List;

public interface IDescuentoService extends ICrudServiceGenerico<Descuento, Long> {
    List<Descuento> listaDescuentoCurso(Long idCurso);
}
