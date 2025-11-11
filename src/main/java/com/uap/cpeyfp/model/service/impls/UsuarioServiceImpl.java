package com.uap.cpeyfp.model.service.impls;

import com.uap.cpeyfp.enums.Estado;
import com.uap.cpeyfp.model.dao.IUsuarioDao;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements IUsuarioService {
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final IUsuarioDao usuarioDao;

    @Override
    public Usuario save(Usuario usuario) {
        //Encriptacion
        usuario.setContrasena(bCryptPasswordEncoder.encode(usuario.getContrasena()));
        return usuarioDao.save(usuario);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioDao.findAll();
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioDao.findById(id).orElse(null);
    }

    @Override
    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return usuarioDao.buscarPorNombreUsuario(nombreUsuario);
    }

    @Override
    public void deleteById(Long id) {
        Usuario usuario = usuarioDao.findById(id).orElse(null);
        usuario.setEstado(Estado.ELIMINADO);
        usuarioDao.save(usuario);
    }
}
