package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.IUnidadDao;
import com.uap.cpeyfp.model.entity.Unidad;
import com.uap.cpeyfp.model.service.interfaces.IUnidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UnidadServiceImpl implements IUnidadService {
    private final IUnidadDao unidadDao;

    @Override
    public List<Unidad> findAll() {
        return unidadDao.findAll();
    }

    @Override
    public Unidad save(Unidad unidad) {
        return unidadDao.save(unidad);
    }

    @Override
    public Unidad findById(Long id) {
        return unidadDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        unidadDao.deleteById(id);
    }

    @Override
    public List<Unidad> listarSubUnidadesByIdUnidadPadre(Long idUnidad) {
        return unidadDao.listarSubUnidadesByIdUnidadPadre(idUnidad);
    }
}
