package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Arancel;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IArancelService extends ICrudServiceGenerico<Arancel, Long> {

    Arancel getCosto(Long idGrado, Long idCurso);

    void saveAll(List<Arancel> costos);

    List<Arancel> listaCostoCurso(Long idCurso);
}
