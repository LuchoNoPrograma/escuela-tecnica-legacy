package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Noticia;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface INoticiaService extends ICrudServiceGenerico<Noticia, Long> {
    public List<Noticia> listarNoticias();
}
