package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Matricula;

public interface IMatriculaDao extends JpaRepository<Matricula, Long> {

	@Query("select m from Matricula m left join fetch m.curso cu where cu.idCurso=?1 and m.estado != 'ELIMINADO'")
	public List<Matricula> getMatriculaCurso(Long idCurso);

	@Query("select m from Matricula m left join fetch m.estudiante e where e.idEstudiante=?1")
	public List<Matricula> getMatriculaEstudiante(Long idEstudiante);

	@Query("select m from Matricula m left join fetch m.estudiante e left join fetch m.curso cu where e.idEstudiante=?1 and cu.idCurso=?2 and m.estado != 'ELIMINADO'")
	public Matricula getMatriculaEstudianteCurso(Long idEstudiante, Long id_curso);

	@Query("SELECT m FROM Matricula m LEFT JOIN FETCH m.estudiante e LEFT JOIN FETCH e.persona p LEFT JOIN FETCH m.curso c WHERE p.ci = ?1 AND c.idCurso = ?2 and m.estado != 'ELIMINADO'")
	public Matricula getMatriculaCiAndCurso(String ci, Long idCurso);

}
