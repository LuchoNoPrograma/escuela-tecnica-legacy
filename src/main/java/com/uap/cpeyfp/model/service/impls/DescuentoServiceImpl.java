package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.IDescuentoDao;
import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.entity.Descuento;
import com.uap.cpeyfp.model.service.interfaces.IDescuentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DescuentoServiceImpl implements IDescuentoService {
    private final IDescuentoDao descuentoDao;

    @Override
    public List<Descuento> findAll() {
        return descuentoDao.findAll();
    }

    @Override
    public Descuento findById(Long id) {
        return descuentoDao.findById(id).orElse(null);
    }

    @Override
    public Descuento save(Descuento descuento) {
        return descuentoDao.save(descuento);
    }

    @Override
    public void deleteById(Long id) {
        Descuento descuento = descuentoDao.findById(id).orElse(null);
        descuento.setEstado(Estado.ELIMINADO);
        descuentoDao.save(descuento);
    }

    @Override
    public List<Descuento> listaDescuentoCurso(Long idCurso) {
        return descuentoDao.listaDescuentoCurso(idCurso);
    }
}
