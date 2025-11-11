package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Persona;

public interface IPersonaDao extends JpaRepository<Persona, Long> {

    @Query(value = "SELECT * FROM persona p WHERE p._estado != 'ELIMINADO'", nativeQuery = true)
    public List<Persona> listaPersonas();

    @Query(value = "select * from persona p where p.ci = ?1 and p.correo = ?2", nativeQuery = true)
    Persona buscarPorCiYCorreo(String ci, String correo);

    @Query(value = "select p from Persona p where p.ci like %?1% and p.correo like %?2%")
    Persona buscarPorCiSimilarYCorreoSimilar(String ci, String correo);

    @Query(value = "select p from Persona p where p.ci = ?1 and p.estado != 'ELIMINADO'")
    Persona buscarPorCi(String ci);

    @Query(value = "SELECT * FROM persona AS p LEFT JOIN usuario AS u ON p.id_persona  = u.id_persona WHERE u.id_persona IS NULL", nativeQuery = true)
    public List<Persona> listaPersonasSinUsuarios();

    @Query(value = "select * from persona p left join estudiante e ON e.id_persona = p.id_persona " + //
            "left join matricula m ON m.id_estudiante = e.id_estudiante " + //
            "left join curso c ON c.id_curso = m.id_curso " + //
            "where p.ci = ?1 and c.id_curso=?2", nativeQuery = true)
    public Persona getPersonaCiCurso(String ci, Long id_curso);

    @Query(value = "SELECT DISTINCT p.* " +
            "FROM tutor AS t " +
            "INNER JOIN persona AS p ON p.id_persona = t.id_persona", nativeQuery = true)
    public List<Persona> listaPersonasTutores();

}