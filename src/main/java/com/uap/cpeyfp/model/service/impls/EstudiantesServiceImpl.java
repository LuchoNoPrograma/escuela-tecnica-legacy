package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.IEstudianteDao;
import com.uap.cpeyfp.model.entity.Estudiante;
import com.uap.cpeyfp.model.service.interfaces.IEstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EstudiantesServiceImpl implements IEstudianteService {
    private final IEstudianteDao estudianteDao;

    @Override
    public List<Estudiante> findAll() {
        return estudianteDao.findAll();
    }

    @Override
    public Estudiante save(Estudiante estudiante) {
        return estudianteDao.save(estudiante);
    }

    @Override
    public Estudiante findById(Long id) {
        return estudianteDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        estudianteDao.deleteById(id);
    }

    @Override
    public Estudiante getEstudiante(Long idPersona) {
       return estudianteDao.getEstudiante(idPersona);
    }


}
