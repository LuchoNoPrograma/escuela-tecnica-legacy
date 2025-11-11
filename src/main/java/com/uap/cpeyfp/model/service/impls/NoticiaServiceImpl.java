package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.INoticiaDao;
import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.entity.Noticia;
import com.uap.cpeyfp.model.service.interfaces.INoticiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class NoticiaServiceImpl implements INoticiaService {
    private final INoticiaDao noticiaDao;
    @Override
    public List<Noticia> findAll() {
        return noticiaDao.findAll();
    }

    @Override
    public Noticia findById(Long idEntidad) {
        return noticiaDao.findById(idEntidad).orElse(null);
    }

    @Override
    public Noticia save(Noticia entidad) {
        return noticiaDao.save(entidad);
    }

    @Override
    public void deleteById(Long idEntidad) {
        Noticia noticia = noticiaDao.findById(idEntidad).orElse(null);
        noticia.setEstado(Estado.ELIMINADO);
        noticiaDao.save(noticia);
    }

    @Override
    public List<Noticia> listarNoticias() {
        return noticiaDao.listarNoticias();
    }

}
