package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.model.service.interfaces.IEstadisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EstadisticaServiceImpl implements IEstadisticaService {
    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<Map<String, Object>> listarMatriculadosPorGestion(Integer gestion) {
        String sql = """
                SELECT
                    COUNT(m.id_matricula) AS "nroMatriculas",
                    c.nombre_curso AS "curso",
                    EXTRACT(YEAR FROM m.fecha_matriculacion) AS gestion
                FROM matricula m
                LEFT JOIN curso c ON m.id_curso = c.id_curso
                WHERE EXTRACT(YEAR FROM m.fecha_matriculacion) = ? AND m._estado NOT IN ('ELIMINADO', 'EN_REVISION')
                GROUP BY c.nombre_curso, EXTRACT(YEAR FROM m.fecha_matriculacion);
                """;
        //Arreglo de tuplas de [nroMatriculas, curso, gestion]
        return jdbcTemplate.queryForList(sql, gestion);
    }

    @Override
    public List<Integer> listarEdadesPorGestion() {
        String sql = """
                SELECT
                    DATE_PART('year', AGE(CURRENT_DATE, p.fecha_nacimiento)) as edad
                FROM estudiante e
                LEFT JOIN persona p ON e.id_persona = p.id_persona
                WHERE e._estado NOT IN ('ELIMINADO')
                ORDER BY edad;
                """;
        return jdbcTemplate.queryForList(sql, Integer.class);
    }
}
