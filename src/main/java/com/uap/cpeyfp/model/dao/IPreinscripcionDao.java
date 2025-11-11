package com.uap.cpeyfp.model.dao;

import com.uap.cpeyfp.model.entity.Preinscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IPreinscripcionDao extends JpaRepository<Preinscripcion, Long> {

    @Query(value = "select p from Preinscripcion p where p.persona.ci = ?1 and p.curso.idCurso = ?2 and p.estado = 'EN_REVISION'")
    Preinscripcion preinscripcionByCursoEnRevision(String ci, Long idCurso);

    @Query(value = "select p from Preinscripcion p where p.curso.idCurso = ?1 and p.estado = 'EN_REVISION'")
    List<Preinscripcion> listarPreinscripcionesPorCurso(Long idCurso);
}