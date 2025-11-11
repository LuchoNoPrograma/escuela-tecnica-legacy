package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Modalidad;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IModalidadService extends ICrudServiceGenerico<Modalidad, Long> {

    Modalidad findByNombre(String nombre);
} 
