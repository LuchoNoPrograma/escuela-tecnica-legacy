package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;
import java.util.Map;

public interface IEstadisticaService {
    List<Map<String, Object>> listarMatriculadosPorGestion(Integer gestion);

    List<Integer> listarEdadesPorGestion();
}
