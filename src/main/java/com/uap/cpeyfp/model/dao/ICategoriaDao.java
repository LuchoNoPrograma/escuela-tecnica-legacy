package com.uap.cpeyfp.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.uap.cpeyfp.model.entity.Categoria;

public interface ICategoriaDao extends JpaRepository<Categoria, Long> {

    @Query(value = "SELECT * FROM categoria c WHERE c._estado != 'ELIMINADO'", nativeQuery = true)
    public List<Categoria> listaCategoria();

}
