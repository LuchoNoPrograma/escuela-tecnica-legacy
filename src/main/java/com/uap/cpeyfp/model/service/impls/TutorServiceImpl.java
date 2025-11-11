package com.uap.cpeyfp.model.service.impls;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.ITutorDao;
import com.uap.cpeyfp.model.entity.Tutor;
import com.uap.cpeyfp.model.service.interfaces.ITutorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TutorServiceImpl implements ITutorService {
    private final ITutorDao tutorDao;

    @Override
    public List<Tutor> findAll() {
        return tutorDao.findAll();
    }

    @Override
    public Tutor save(Tutor tutor) {
        return tutorDao.save(tutor);
    }

    public Tutor findById(Long id) {
        return tutorDao.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        //tutorDao.deleteById(id);
        Tutor tutor = tutorDao.findById(id).orElse(null);
        tutor.setEstado(Estado.ELIMINADO);
        tutorDao.save(tutor);
    }

    @Override
    public Tutor buscarUltimoTutorByPersonaId(Long idPersona) {
        return tutorDao.buscarUltimoTutorByPersonaId(idPersona);
    }

    @Override
    public Tutor buscarTutorByIdCursoAndCi(Long idCurso, String ci) {
        return tutorDao.buscarTutorByIdCursoAndCi(idCurso, ci);
    }

    @Override
    public List<Tutor> listaTutoresByIdCurso(Long idCurso) {
        return tutorDao.listaTutoresByIdCurso(idCurso);
    }
}
