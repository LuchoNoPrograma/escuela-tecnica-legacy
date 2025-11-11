package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Unidad;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

import java.util.List;

public interface IUnidadService extends ICrudServiceGenerico<Unidad, Long> {
    List<Unidad> listarSubUnidadesByIdUnidadPadre(Long idUnidad);
} 
