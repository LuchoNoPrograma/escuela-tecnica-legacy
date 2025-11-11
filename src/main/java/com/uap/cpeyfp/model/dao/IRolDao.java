package com.uap.cpeyfp.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uap.cpeyfp.model.entity.Rol;
import org.springframework.data.jpa.repository.Query;

public interface IRolDao extends JpaRepository<Rol, Long>{
    @Query("SELECT r FROM Rol r WHERE r.nombre = ?1")
    Rol findByNombre(String nombre);
}
