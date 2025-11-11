package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.model.service.interfaces.IEstadisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class EstadisticaApi {
    private final IEstadisticaService estadisticaService;
    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/estadistica")
    public ResponseEntity<List<Map<String, Object>>> estadistica(@RequestParam(required = false) String sql) {
        if (sql == null) {
            sql = """
                        select count(m.id_matricula) as "nEstudiantes", m._estado as "estado" from matricula m
                        left join curso c on m.id_curso = c.id_curso
                        where m._estado in ('APROBADO', 'REPROBADO') and c.id_curso = 3
                        group by m._estado
                        order by m._estado;
                    """;
        }
        return ResponseEntity.ok(jdbcTemplate.queryForList(sql));
    }

    @GetMapping("/estadistica/matriculas-por-curso/{gestion}")
    public ResponseEntity<List<Map<String, Object>>> matriculasPorGrupo(@PathVariable Integer gestion) {
        return ResponseEntity.ok(estadisticaService.listarMatriculadosPorGestion(gestion));
    }

    @GetMapping("/estadistica/estudiantes/edades")
    public ResponseEntity<List<Integer>> edadesDeEstudiantes() {
        return ResponseEntity.ok(estadisticaService.listarEdadesPorGestion());
    }
}
