package com.uap.cpeyfp.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uap.cpeyfp.model.entity.Firma;

public interface IFirmaDao extends JpaRepository<Firma, Long>{
    
}
