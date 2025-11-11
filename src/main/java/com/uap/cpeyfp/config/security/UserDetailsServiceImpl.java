package com.uap.cpeyfp.config.security;

import com.uap.cpeyfp.model.dao.IUsuarioDao;
import com.uap.cpeyfp.model.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private IUsuarioDao usuarioDao;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioDao.buscarPorNombreUsuario(username);
        if (usuario == null) throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        return new UserDetailsImpl(usuario);
    }
}
