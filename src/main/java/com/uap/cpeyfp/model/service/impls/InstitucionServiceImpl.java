package com.uap.cpeyfp.model.service.impls;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uap.cpeyfp.model.dao.InstitucionDao;
import com.uap.cpeyfp.model.entity.Institucion;
import com.uap.cpeyfp.model.service.interfaces.InstitucionService;

@Service
public class InstitucionServiceImpl implements InstitucionService{

    @Autowired
    private InstitucionDao dao;

    @Override
    public Institucion buscarPorId(Long id) {
        return dao.findById(id).orElse(null);
    }
    
}
