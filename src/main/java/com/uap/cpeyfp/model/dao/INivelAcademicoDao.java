package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.NivelAcademico;

public interface INivelAcademicoDao extends JpaRepository<NivelAcademico, Long>{
    @Query(value = "select n from Arancel a join a.nivelAcademico n where a.curso.idCurso = ?1")
public List<NivelAcademico> listarNivelesAcademicosPorIdCurso(Long idCurso);

}
