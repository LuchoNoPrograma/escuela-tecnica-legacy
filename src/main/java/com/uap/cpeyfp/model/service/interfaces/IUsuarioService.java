package com.uap.cpeyfp.model.service.interfaces;

import java.util.List;

import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.ICrudServiceGenerico;

public interface IUsuarioService extends ICrudServiceGenerico<Usuario, Long> {

    Usuario buscarPorNombreUsuario(String nombreUsuario);

}
