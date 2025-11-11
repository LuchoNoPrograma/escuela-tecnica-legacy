package com.uap.cpeyfp.model.dao;

import com.uap.cpeyfp.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IUsuarioDao extends JpaRepository<Usuario, Long> {
    @Query(value = "select * from usuario u where u.nombre_usuario = ?1", nativeQuery = true)
    Usuario buscarPorNombreUsuario(String nombreUsuario);
}