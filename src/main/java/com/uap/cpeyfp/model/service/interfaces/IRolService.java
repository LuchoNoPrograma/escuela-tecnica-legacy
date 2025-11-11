package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Rol;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

import java.util.List;

public interface IRolService extends ICrudServiceGenerico<Rol, Long> {
    Rol findByNombre(String nombre);
}
