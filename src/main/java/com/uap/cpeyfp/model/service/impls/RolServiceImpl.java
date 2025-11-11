package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.IRolDao;
import com.uap.cpeyfp.model.entity.Rol;
import com.uap.cpeyfp.model.service.interfaces.IRolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RolServiceImpl implements IRolService {
    private final IRolDao rolDao;

    @Override
    public List<Rol> findAll() {
        return rolDao.findAll();
    }

    @Override
    public Rol save(Rol rol) {
        return rolDao.save(rol);
    }

    @Override
    public Rol findById(Long id) {
        return rolDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        Rol rol = rolDao.findById(id).orElse(null);
        rol.setEstado(Estado.ELIMINADO);
        rolDao.save(rol);
    }

    @Override
    public Rol findByNombre(String nombre) {
        return rolDao.findByNombre(nombre);
    }
}
