package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.ICategoriaDao;
import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.service.interfaces.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements ICategoriaService {
    private final ICategoriaDao dao;

    @Override
    public List<Categoria> findAll() {
        return dao.findAll();
    }

    @Override
    public Categoria findById(Long idEntidad) {
        return dao.findById(idEntidad).orElse(null);
    }

    @Override
    public Categoria save(Categoria categoria) {
        dao.save(categoria);
        return categoria;
    }

    @Override
    public void deleteById(Long idEntidad) {
        Categoria categoria = dao.findById(idEntidad).orElse(null);
        categoria.setEstado(Estado.ELIMINADO);
        dao.save(categoria);
    }

    @Override
    public List<Categoria> listaCategoria() {
        return dao.listaCategoria();
    }
}
