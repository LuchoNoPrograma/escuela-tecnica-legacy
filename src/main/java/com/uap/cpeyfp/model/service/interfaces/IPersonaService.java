package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IPersonaService extends ICrudServiceGenerico<Persona, Long> {

    List<Persona> listaPersonas();

    Persona buscarPorCi(String ci);

    Persona buscarPorCiSimilarYCorreoSimilar(String ci, String correo);

    List<Persona> listaPersonasSinUsuarios();

    Persona getPersonaCiCurso(String ci, Long id_curso);

    List<Persona> listaPersonasTutores();
}
