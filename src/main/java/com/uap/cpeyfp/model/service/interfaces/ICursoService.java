package com.uap.cpeyfp.model.service.interfaces;

import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;
import jakarta.persistence.Tuple;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ICursoService extends ICrudServiceGenerico<Curso, Long> {

    List<Curso> findAllCursosByNombre(@Param("buscar") String buscar);

    List<Curso> findAllCursosByNombreAndUnidad(@Param("buscar") String buscar, @Param("idUnidad") Long idUnidad);

    List<Curso> getAllCursosUnidad(Long idUnidad);

    List<Curso> getAllCursosUnidadAndCategoria(Long idUnidad, Long id_categoria);

    List<Curso> getAllCursosCategoria(Long idCategoria);

    Curso validFechaPreinscripcionCurso(Long idCurso);

    List<Curso> listarMatriculasConNInscritosTutoresYMatriculas();

    public List<Curso>listarCursosConPreincripcionVigente();

    public List<Curso>listarCursosConPreincripcionCerrada();

    List<Curso> listarCursos();
}
