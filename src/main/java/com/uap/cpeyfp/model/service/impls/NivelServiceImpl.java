package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.INivelDao;
import com.uap.cpeyfp.model.entity.Nivel;
import com.uap.cpeyfp.model.service.interfaces.INivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class NivelServiceImpl implements INivelService {
    private final INivelDao nivelDao;

    @Override
    public List<Nivel> findAll() {
        return nivelDao.findAll();
    }

    @Override
    public Nivel save(Nivel nivel) {
        return nivelDao.save(nivel);
    }

    @Override
    public Nivel findById(Long id) {
        return nivelDao.findById(id).orElse(null);
    }

    // @Override
    // public void delete(Long id) {
    //     Nivel nivel = nivelDao.findById(id).orElse(null);
    //     nivel.setEstado("X");
    //     nivelDao.save(nivel);
    // }

    // @Override
    // public Nivel findByNombre(String nombre) {
    //     return nivelDao.findByNombre(nombre);
    // }
    @Override
    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Nivel findByNombre(String nombre) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByNombre'");
    }


}
