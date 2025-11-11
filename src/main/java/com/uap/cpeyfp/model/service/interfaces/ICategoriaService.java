package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface ICategoriaService extends ICrudServiceGenerico<Categoria, Long> {
    public List<Categoria> listaCategoria();
}
