package com.uap.cpeyfp.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uap.cpeyfp.model.entity.Institucion;

public interface InstitucionDao extends JpaRepository<Institucion, Long> {
    
}
