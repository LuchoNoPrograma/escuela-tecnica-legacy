package com.uap.cpeyfp.model.service.impls;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.IPersonaDao;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.service.interfaces.IPersonaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonaServiceImpl implements IPersonaService {
    private final IPersonaDao personaDao;

    @Override
    public Persona save(Persona persona) {
        return personaDao.save(persona);
    }

    @Override
    public void deleteById(Long idEntidad) {
        Persona persona = personaDao.findById(idEntidad).orElse(null);
        persona.setEstado(Estado.ELIMINADO);
        personaDao.save(persona);
    }

    @Override
    public Persona findById(Long id) {
        return personaDao.findById(id).orElse(null);
    }

    @Override
    public List<Persona> findAll() {
        return personaDao.findAll();
    }

    @Override
    public Persona buscarPorCi(String ci) {
        return personaDao.buscarPorCi(ci);
    }

    @Override
    public Persona buscarPorCiSimilarYCorreoSimilar(String ci, String correo) {
        return personaDao.buscarPorCiSimilarYCorreoSimilar(ci, correo);
    }

    @Override
    public List<Persona> listaPersonasSinUsuarios() {
        return personaDao.findAll();
    }

    @Override
    public Persona getPersonaCiCurso(String ci, Long id_curso) {
        return personaDao.getPersonaCiCurso(ci, id_curso);
    }

    @Override
    public List<Persona> listaPersonas() {
        return personaDao.listaPersonas();
    }

    @Override
    public List<Persona> listaPersonasTutores() {
        return personaDao.listaPersonasTutores();
    }

}
