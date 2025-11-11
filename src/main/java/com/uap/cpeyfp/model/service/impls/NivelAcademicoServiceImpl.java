package com.uap.cpeyfp.model.service.impls;

import java.util.List;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.entity.Persona;
import org.springframework.stereotype.Service;

import com.uap.cpeyfp.model.dao.INivelAcademicoDao;
import com.uap.cpeyfp.model.entity.NivelAcademico;
import com.uap.cpeyfp.model.service.interfaces.INivelAcademicoService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class NivelAcademicoServiceImpl implements INivelAcademicoService {
    private final INivelAcademicoDao nivelAcademicoDao;

    @Override
    public List<NivelAcademico> findAll() {
        return nivelAcademicoDao.findAll();
    }

    @Override
    public NivelAcademico save(NivelAcademico nivelAcademico) {
        return nivelAcademicoDao.save(nivelAcademico);
    }

    @Override
    public NivelAcademico findById(Long id) {
        return nivelAcademicoDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        NivelAcademico nivelAcademico = nivelAcademicoDao.findById(id).orElse(null);
        nivelAcademico.setEstado(Estado.ELIMINADO);
        nivelAcademicoDao.save(nivelAcademico);
    }

    @Override
    public NivelAcademico getNivelAcademico(String grado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getGrado'");
    }

    @Override
    public List<NivelAcademico> listarNivelesAcademicosPorIdCurso(Long idCurso) {
        return nivelAcademicoDao.listarNivelesAcademicosPorIdCurso(idCurso);
    }
}
