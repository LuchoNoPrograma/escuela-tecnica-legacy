package com.uap.cpeyfp.model.service;

import java.util.List;

/*
 *
 * Interface generica para los CRUD, tiene 2 parametros, T es la entidad, y K es el tipo de dato de la clave primaria de la entidad
 * */
public interface ICrudServiceGenerico<T, K> {

    List<T> findAll();

    T findById(K idEntidad);

    T save(T entidad);

    void deleteById(K idEntidad);
}
