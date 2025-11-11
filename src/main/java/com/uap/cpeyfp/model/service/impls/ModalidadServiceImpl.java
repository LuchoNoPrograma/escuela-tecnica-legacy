package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.IModalidadDao;
import com.uap.cpeyfp.model.entity.Modalidad;
import com.uap.cpeyfp.model.service.interfaces.IModalidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ModalidadServiceImpl implements IModalidadService {
    private final IModalidadDao modalidadDao;

    @Override
    public List<Modalidad> findAll() {
        return modalidadDao.findAll();
    }

    @Override
    public Modalidad save(Modalidad modalidad) {
        return modalidadDao.save(modalidad);
    }

    @Override
    public void deleteById(Long idEntidad) {
        modalidadDao.deleteById(idEntidad);
    }

    public Modalidad findById(Long id) {
        return modalidadDao.findById(id).orElse(null);
    }

    // @Override
    // public void delete(Long id) {
    //     Modalidad modalidad = modalidadDao.findById(id).orElse(null);
    //     modalidad.setEstado("X");
    //     modalidadDao.save(modalidad);
    // }

    // @Override
    // public Modalidad findByNombre(String nombre) {
    //     return modalidadDao.findByNombre(nombre);
    // }

    @Override
    public Modalidad findByNombre(String nombre) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByNombre'");
    }


}
