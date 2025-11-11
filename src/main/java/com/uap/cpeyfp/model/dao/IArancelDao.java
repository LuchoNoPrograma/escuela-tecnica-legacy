package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Arancel;

public interface IArancelDao extends JpaRepository<Arancel, Long>{
    @Query(value = "SELECT c FROM Arancel c WHERE c.curso.idCurso = ?1 AND c.estado='ACTIVO'")
    public List<Arancel> listaCostoCurso(Long idCurso);
}
