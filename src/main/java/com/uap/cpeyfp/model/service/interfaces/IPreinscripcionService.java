package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import org.springframework.security.core.Authentication;

import com.uap.cpeyfp.model.entity.Preinscripcion;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IPreinscripcionService extends ICrudServiceGenerico<Preinscripcion, Long> {


    Preinscripcion preinscripcionByCursoEnRevision(String ci, Long idCurso);

    List<Preinscripcion> listarPreinscripcionesPorCurso(Long idCurso);

    byte[] reportePreinscripcionesPorCurso(Long idCurso, Authentication authentication);

    
}
