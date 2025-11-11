package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Estudiante;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IEstudianteService extends ICrudServiceGenerico<Estudiante, Long> {

    Estudiante getEstudiante(Long idPersona);
}
