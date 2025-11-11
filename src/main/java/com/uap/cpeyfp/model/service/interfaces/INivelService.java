package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Nivel;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface INivelService extends ICrudServiceGenerico<Nivel, Long> {
    Nivel findByNombre(String nombre);
} 