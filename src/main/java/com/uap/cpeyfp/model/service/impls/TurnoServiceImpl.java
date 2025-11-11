package com.uap.cpeyfp.model.service.impls;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.TurnoDao;
import com.uap.cpeyfp.model.entity.Turno;
import com.uap.cpeyfp.model.service.interfaces.TurnoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TurnoServiceImpl implements TurnoService{

    private final TurnoDao dao;

    @Override
    public List<Turno> findAll() {
        return dao.findAll();
    }

    @Override
    public Turno findById(Long idEntidad) {
        return dao.findById(idEntidad).orElse(null);
    }

    @Override
    public Turno save(Turno entidad) {
        return dao.save(entidad);
    }

    @Override
    public void deleteById(Long idEntidad) {
        Turno turno = dao.findById(idEntidad).orElse(null);
        turno.setEstado(Estado.ELIMINADO);
        dao.save(turno);
    }

    @Override
    public List<Turno> listarTurnosPorIdCurso(Long idCurso) {
        return dao.listarTurnosPorIdCurso(idCurso);
    }
    
}
