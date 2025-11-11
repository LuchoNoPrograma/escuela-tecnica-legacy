package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import org.springframework.security.core.Authentication;

import com.uap.cpeyfp.model.entity.Matricula;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IMatriculaService extends ICrudServiceGenerico<Matricula, Long> {

    List<Matricula> listarMatriculasPorIdCurso(Long id_curso);

    List<Matricula> getMatriculaEstudiante(Long id_estudiante);

    Matricula getMatriculaEstudianteCurso(Long id_estudiante, Long id_curso);

    Matricula getMatriculaCiAndCurso(String ci, Long id_curso);

    byte[] reporteMatriculadosPorCurso(Long idCurso, Authentication authentication);

    byte[] comprobanteMatriculacion(Long idMatricula, Authentication authentication);
}