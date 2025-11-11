package com.uap.cpeyfp.model.service.impls;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uap.cpeyfp.model.dao.IArancelDao;
import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.service.interfaces.IArancelService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ArancelServiceImpl implements IArancelService {
    private final IArancelDao arancelDao;

    @Override
    public List<Arancel> findAll() {
        return arancelDao.findAll();
    }

    @Override
    public Arancel save(Arancel arancel) {
        return arancelDao.save(arancel);
    }

    @Override
    public Arancel findById(Long id) {
        return arancelDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        arancelDao.deleteById(id);
    }

    @Override
    public void saveAll(List<Arancel> aranceles) {
        arancelDao.saveAll(aranceles);
    }

    @Override
    public Arancel getCosto(Long idGrado, Long idCurso) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCosto'");
    }

    @Override
    public List<Arancel> listaCostoCurso(Long idCurso) {
        return arancelDao.listaCostoCurso(idCurso);
    }
}
