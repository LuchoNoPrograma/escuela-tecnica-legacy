package com.uap.cpeyfp.model.dao;

import java.util.List;

import jakarta.persistence.Tuple;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uap.cpeyfp.model.entity.Curso;

public interface ICursoDao extends JpaRepository<Curso, Long> {

    @Query(value = "SELECT * FROM curso c " +
            "WHERE LOWER(c.nombre_curso) LIKE LOWER(concat('%', :buscar, '%')) and c._estado != 'ELIMINADO'", nativeQuery = true)
    public List<Curso> findAllCursosByNombre(@Param("buscar") String buscar);

    @Query(value = "select c from Curso c where c.estado !='ELIMINADO' order by c.fechaInicio desc")
    public List<Curso> listarCursos();

    @Query(value = "SELECT * FROM curso c " +
            "INNER JOIN nivel n ON n.id_nivel = c.id_nivel " +
            "INNER JOIN modalidad m ON m.id_modalidad = c.id_modalidad " +
            "INNER JOIN categoria ca ON ca.id_categoria = c.id_curso " +
            "INNER JOIN unidad un ON un.id_unidad = c.id_unidad " +
            "WHERE LOWER(c.nombre_curso) LIKE LOWER(concat('%', :buscar, '%')) " +
            "and un.id_unidad= :idUnidad and c._estado != 'ELIMINADO'", nativeQuery = true)
    public List<Curso> findAllCursosByNombreAndUnidad(@Param("buscar") String buscar, @Param("idUnidad") Long idUnidad);

    @Query("select c from Curso c where c.unidad.idUnidad = ?1 and c.estado != 'ELIMINADO' order by c.fechaInicio desc")
    public List<Curso> getAllCursosUnidad(Long idUnidad);

    @Query("select c from Curso c where c.unidad.idUnidad = ?1 AND c.categoria.idCategoria = ?2 and c.estado !='ELIMINADO' order by c.fechaInicio desc")
    public List<Curso> getAllCursosUnidadAndCategoria(Long idUnidad, Long id_categoria);

    @Query("select c from Curso c WHERE c.categoria.idCategoria = ?1 and c.estado !='ELIMINADO' order by c.fechaInicio desc")
    public List<Curso> getAllCursosCategoria(Long idCategoria);

    @Query(value = "SELECT * FROM curso c WHERE c.id_curso = ?1 AND c.fecha_limit_preinscripcion >= CURRENT_DATE", nativeQuery = true)
    public Curso validFechaPreinscripcionCurso(Long idCurso);

    @Query(nativeQuery = true, value = """
            select c.*,
                   (select count(t.id_tutor) from tutor t where t.id_curso = c.id_curso) as nro_inscritos_tutores,
                   (select count(m.id_matricula) from matricula m where m.id_curso = c.id_curso) as nro_inscritos_matriculas
            from curso c order by id_curso
            """
    )
    List<Tuple> listarMatriculasConNInscritosTutoresYMatriculas();

    @Query(value = "SELECT * FROM curso c WHERE c._estado != 'ELIMINADO' AND c.fecha_limite_preinscripcion >= current_date", nativeQuery = true)
    public List<Curso>listarCursosConPreincripcionVigente();

    @Query(value = "SELECT * FROM curso c WHERE c._estado != 'ELIMINADO' and c.fecha_limite_preinscripcion < current_date", nativeQuery = true)
    public List<Curso>listarCursosConPreincripcionCerrada();
}