package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uap.cpeyfp.model.entity.Nivel;

public interface INivelDao extends JpaRepository<Nivel, Long>{
    
}
