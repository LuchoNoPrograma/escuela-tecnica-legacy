package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface INivelAcademicoService extends ICrudServiceGenerico<NivelAcademico, Long> {

    NivelAcademico getNivelAcademico(String nivel);
    public List<NivelAcademico> listarNivelesAcademicosPorIdCurso(Long idCurso);
}
