package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.IUniversidadDao;
import com.uap.cpeyfp.model.entity.Institucion;
import com.uap.cpeyfp.model.service.interfaces.IUniversidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversidadServiceImpl implements IUniversidadService {
    private final IUniversidadDao universidadDao;

    @Override
    public List<Institucion> findAll() {
        return universidadDao.findAll();
    }

    @Override
    public Institucion save(Institucion institucion) {
        return universidadDao.save(institucion);
    }

    @Override
    public Institucion findById(Long id) {
        return universidadDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        universidadDao.deleteById(id);
    }
}
