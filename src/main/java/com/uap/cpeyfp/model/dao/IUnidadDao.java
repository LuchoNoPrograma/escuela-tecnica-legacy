package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Unidad;

public interface IUnidadDao extends JpaRepository<Unidad ,Long>{
    @Query(value = "select u from Unidad u where u.unidadPadre.idUnidad = ?1 and u.estado != 'ELIMINADO'")
    List<Unidad> listarSubUnidadesByIdUnidadPadre(Long idUnidad);
}
