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
import com.uap.cpeyfp.model.dao.IPreinscripcionDao;
import com.uap.cpeyfp.model.dao.IUsuarioDao;
import com.uap.cpeyfp.model.entity.Preinscripcion;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IPreinscripcionService;
import com.uap.cpeyfp.util.JasperReportManager;

import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.JRException;

@Service
@RequiredArgsConstructor
public class PreinscripcionServiceImpl implements IPreinscripcionService {
    private final JasperReportManager jasperReportManager;
    private final DataSource dataSource;
    private final IPreinscripcionDao preinscripcionDao;
    private final IUsuarioDao usuarioDao;

    @Override
    public Preinscripcion save(Preinscripcion preinscripcion) {
        return preinscripcionDao.save(preinscripcion);
    }

    @Override
    public void deleteById(Long idEntidad) {
        preinscripcionDao.deleteById(idEntidad);
    }

    @Override
    public Preinscripcion findById(Long id) {
        return preinscripcionDao.findById(id).orElse(null);
    }

    @Override
    public List<Preinscripcion> findAll() {
        return preinscripcionDao.findAll();
    }

    @Override
    public Preinscripcion preinscripcionByCursoEnRevision(String ci, Long idCurso) {
        return preinscripcionDao.preinscripcionByCursoEnRevision(ci, idCurso);
    }

    @Override
    public List<Preinscripcion> listarPreinscripcionesPorCurso(Long idCurso) {
        return preinscripcionDao.listarPreinscripcionesPorCurso(idCurso);
    }

    @Override
    public byte[] reportePreinscripcionesPorCurso(Long idCurso, Authentication authentication) {
        try {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            Usuario usuario = usuarioDao.findById(userDetails.getId()).orElseThrow(() -> new RuntimeException("No se encontro el usuario con id: "+userDetails.getId()));

            Map<String, Object> params = new HashMap<>();
            params.put("id_curso", idCurso);
            params.put("impreso_por", usuario.getPersona().getNombreCompleto());

            ByteArrayOutputStream stream = jasperReportManager.compilarAndExportarReporte("preinscripciones_por_curso.jrxml", params, dataSource.getConnection());
            return stream.toByteArray();
        } catch (JRException | IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    
}
