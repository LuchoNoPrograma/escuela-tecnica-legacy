package com.uap.cpeyfp.model.dao;

import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.entity.Descuento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IDescuentoDao extends JpaRepository<Descuento, Long> {
    @Query(value = "SELECT d FROM Descuento d WHERE d.curso.idCurso = ?1 AND d.estado='ACTIVO'")
    List<Descuento> listaDescuentoCurso(Long idCurso);
}
