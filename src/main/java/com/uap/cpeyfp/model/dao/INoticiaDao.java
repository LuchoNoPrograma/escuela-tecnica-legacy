package com.uap.cpeyfp.model.dao;

import com.uap.cpeyfp.model.entity.Noticia;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface INoticiaDao extends JpaRepository<Noticia, Long> {

    @Query(value = "SELECT * FROM noticia n WHERE n._estado != 'ELIMINADO'", nativeQuery = true)
    public List<Noticia> listarNoticias();
}
