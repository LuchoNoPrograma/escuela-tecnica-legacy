package com.uap.cpeyfp.model.service.impls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.uap.cpeyfp.config.security.UserDetailsImpl;
import com.uap.cpeyfp.model.dao.IMatriculaDao;
import com.uap.cpeyfp.model.dao.IUsuarioDao;
import com.uap.cpeyfp.model.entity.Matricula;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IMatriculaService;
import com.uap.cpeyfp.util.JasperReportManager;

import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;

@Service
@RequiredArgsConstructor
public class MatriculaServiceImpl implements IMatriculaService {
    private final IMatriculaDao matriculaDao;
    private final IUsuarioDao usuarioDao;
    private final JasperReportManager jasperReportManager;
    private final DataSource dataSource;

    @Override
    public List<Matricula> findAll() {
        return matriculaDao.findAll();
    }

    @Override
    public Matricula save(Matricula matricula) {
        return matriculaDao.save(matricula);
    }

    @Override
    public Matricula findById(Long id) {
        return matriculaDao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        matriculaDao.deleteById(id);
    }

    @Override
    public List<Matricula> listarMatriculasPorIdCurso(Long idCurso) {
        return matriculaDao.getMatriculaCurso(idCurso);
    }

    @Override
    public List<Matricula> getMatriculaEstudiante(Long idEstudiante) {
        return matriculaDao.getMatriculaEstudiante(idEstudiante);
    }

    @Override
    public Matricula getMatriculaEstudianteCurso(Long idEstudiante, Long idCurso) {
        return matriculaDao.getMatriculaEstudianteCurso(idEstudiante, idCurso);
    }

    @Override
    public Matricula getMatriculaCiAndCurso(String ci, Long idCurso) {
        return matriculaDao.getMatriculaCiAndCurso(ci, idCurso);
    }

    @Override
    public byte[] reporteMatriculadosPorCurso(Long idCurso, Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            Usuario usuario = usuarioDao.findById(userDetails.getId()).orElse(null);
            assert usuario != null;

            Map<String, Object> params = new HashMap<>();
            params.put("id_curso", idCurso);
            params.put("impreso_por", usuario.getPersona().getNombreCompleto());

            ByteArrayOutputStream stream = jasperReportManager.compilarAndExportarReporte("matriculados_por_curso.jrxml", params, dataSource.getConnection());
            return stream.toByteArray();
        } catch (JRException | IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public byte[] comprobanteMatriculacion(Long idMatricula, Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            Usuario usuario = usuarioDao.findById(userDetails.getId()).orElseThrow(() -> new RuntimeException("No se encontro el usuario con id: "+userDetails.getId()));

            Map<String, Object> params = new HashMap<>();
            params.put("idMatriculado", idMatricula);
            params.put("impreso_por", usuario.getPersona().getNombreCompleto());

            ByteArrayOutputStream stream = jasperReportManager.compilarAndExportarReporte("comprobante_matriculacion.jrxml", params, dataSource.getConnection());
            return stream.toByteArray();
        } catch (JRException | IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
