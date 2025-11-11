package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uap.cpeyfp.model.entity.Tutor;

public interface ITutorDao extends JpaRepository<Tutor, Long> {

    @Query(value = "SELECT t FROM Tutor t WHERE t.persona.idPersona = :personaId AND t.estado != 'ELIMINADO' ORDER BY t.idTutor DESC LIMIT 1")
    Tutor buscarUltimoTutorByPersonaId(@Param("personaId") Long personaId);

    @Query(value = "SELECT t FROM Tutor t WHERE t.persona.ci = ?2 AND t.curso.idCurso = ?1 AND t.estado != 'ELIMINADO' ORDER BY t.idTutor")
    Tutor buscarTutorByIdCursoAndCi(Long idCurso, String ci);

    @Query(value = "SELECT t FROM Tutor t WHERE t.curso.idCurso = ?1 AND t.estado != 'ELIMINADO' ORDER BY t.idTutor")
    List<Tutor> listaTutoresByIdCurso(Long idCurso);
}
