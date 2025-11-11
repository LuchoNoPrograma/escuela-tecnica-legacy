package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Tutor;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface ITutorService extends ICrudServiceGenerico<Tutor, Long> {

    Tutor buscarUltimoTutorByPersonaId(Long idPersona);

    Tutor buscarTutorByIdCursoAndCi(Long idCurso, String ci);

    List<Tutor> listaTutoresByIdCurso(Long idCurso);

}