package com.uap.cpeyfp.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Estudiante;

public interface IEstudianteDao extends JpaRepository<Estudiante, Long>{

    @Query("select e from Estudiante e left join fetch e.persona p where p.idPersona=?1")
	 Estudiante getEstudiante(Long idPersona);
    
}
