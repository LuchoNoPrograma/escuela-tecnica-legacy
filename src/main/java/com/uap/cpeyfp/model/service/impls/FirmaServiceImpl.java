package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.dao.IFirmaDao;
import com.uap.cpeyfp.model.entity.Firma;
import com.uap.cpeyfp.model.service.interfaces.IFirmaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class FirmaServiceImpl implements IFirmaService {
    private final IFirmaDao firmaDao;

    @Override
    public List<Firma> findAll() {
        return firmaDao.findAll();
    }

    @Override
    public Firma save(Firma firma) {
        return firmaDao.save(firma);
    }

    @Override
    public Firma findById(Long id) {
        return firmaDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        firmaDao.deleteById(id);
    }
}
