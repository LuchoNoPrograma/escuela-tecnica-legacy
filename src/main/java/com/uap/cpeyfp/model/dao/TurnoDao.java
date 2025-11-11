package com.uap.cpeyfp.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Turno;

import java.util.List;

public interface TurnoDao extends JpaRepository<Turno, Long> {

    @Query(value = """
        SELECT t.* 
        FROM turno t 
        LEFT JOIN turno_curso tc ON tc.id_turno = t.id_turno 
        LEFT JOIN curso cu ON cu.id_curso = tc.id_curso 
        WHERE cu.id_curso = ?1
        """, nativeQuery = true)
    public List<Turno> listarTurnosPorIdCurso(Long idCurso);
    

}
