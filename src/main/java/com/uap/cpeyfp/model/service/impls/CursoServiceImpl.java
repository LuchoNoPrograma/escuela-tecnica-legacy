package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.ICursoDao;
import com.uap.cpeyfp.model.entity.Curso;
import com.uap.cpeyfp.model.service.interfaces.ICursoService;
import jakarta.persistence.Tuple;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.modelmapper.convention.NameTokenizers;
import org.modelmapper.spi.MatchingStrategy;
import org.modelmapper.spi.NameTokenizer;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements ICursoService {
    private final ICursoDao cursoDao;
    private final ModelMapper modelMapper;

    @Override
    public Curso save(Curso curso) {
        return cursoDao.save(curso);
    }

    @Override
    public void deleteById(Long idEntidad) {
        Curso curso = cursoDao.findById(idEntidad).orElse(null);
        curso.setEstado(Estado.ELIMINADO);
        cursoDao.save(curso);
    }

    @Override
    public Curso findById(Long id) {
        return cursoDao.findById(id).orElse(null);
    }

    @Override
    public List<Curso> findAll() {
        return cursoDao.findAll();
    }

    @Override
    public List<Curso> findAllCursosByNombre(String buscar) {
        return cursoDao.findAllCursosByNombre(buscar);
    }

    @Override
    public List<Curso> findAllCursosByNombreAndUnidad(String buscar, Long idUnidad) {
        return cursoDao.findAllCursosByNombreAndUnidad(buscar, idUnidad);


    }

    @Override
    public List<Curso> getAllCursosUnidad(Long idUnidad) {
        return cursoDao.getAllCursosUnidad(idUnidad);
    }

    @Override
    public List<Curso> getAllCursosUnidadAndCategoria(Long idUnidad, Long id_categoria) {
        return cursoDao.getAllCursosUnidadAndCategoria(idUnidad, id_categoria);
    }

    @Override
    public List<Curso> getAllCursosCategoria(Long idCategoria) {
        return cursoDao.getAllCursosCategoria(idCategoria);
    }

    @Override
    public Curso validFechaPreinscripcionCurso(Long idCurso) {
        return cursoDao.validFechaPreinscripcionCurso(idCurso);
    }

    @Override
    public List<Curso> listarMatriculasConNInscritosTutoresYMatriculas() {
        List<Tuple> listaTuplas = cursoDao.listarMatriculasConNInscritosTutoresYMatriculas();
        List<Curso> listaCurso = listaTuplas.stream().map(tupla -> {
            Curso curso = new Curso();
            curso.setIdCurso(tupla.get("id_curso", Long.class));
            curso.setNombreCurso(tupla.get("nombre_curso", String.class));
            curso.setFechaInicio(tupla.get("fecha_inicio", Date.class).toLocalDate());
            curso.setFechaFin(tupla.get("fecha_fin", Date.class).toLocalDate());
            curso.setFechaLimitePreinscripcion(tupla.get("fecha_limit_preinscripcion", Date.class).toLocalDate());
            curso.setEstado(Estado.valueOf(tupla.get("estado", String.class)));
            curso.setAfiche(tupla.get("afiche", String.class));
            curso.setPlantilla(tupla.get("plantilla", String.class));
            curso.setExpositor(tupla.get("expositor", String.class));
            curso.setCargaHoraria(tupla.get("carga_horaria", String.class));
            curso.setFichaTecnica(tupla.get("ficha_tecnica", String.class));
            curso.setNroInscritosMatriculas(tupla.get("nro_inscritos_matriculas", BigInteger.class).intValue());
            curso.setNroInscritosTutores(tupla.get("nro_inscritos_tutores", BigInteger.class).intValue());
            return curso;

        }).toList();

        listaCurso.forEach(curso -> System.out.println(curso.getNroInscritosMatriculas()));
        return listaCurso;
    }

    @Override
    public List<Curso> listarCursosConPreincripcionVigente() {
        return cursoDao.listarCursosConPreincripcionVigente();
    }

    @Override
    public List<Curso> listarCursosConPreincripcionCerrada() {
        return cursoDao.listarCursosConPreincripcionCerrada();
    }

    @Override
    public List<Curso> listarCursos() {
        return cursoDao.listarCursos();
    }
}
