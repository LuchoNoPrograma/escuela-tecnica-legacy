package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Turno;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

import java.util.List;

public interface TurnoService extends ICrudServiceGenerico<Turno, Long> {
    public List<Turno> listarTurnosPorIdCurso(Long idCurso);
}
