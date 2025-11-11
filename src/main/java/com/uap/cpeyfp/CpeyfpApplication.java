package com.uap.cpeyfp;

import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.entity.Rol;
import com.uap.cpeyfp.model.entity.Usuario;
import com.uap.cpeyfp.model.service.interfaces.IPersonaService;
import com.uap.cpeyfp.model.service.interfaces.IRolService;
import com.uap.cpeyfp.model.service.interfaces.IUsuarioService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class CpeyfpApplication {
    //private static final boolean yaInicio = false;

    public static void main(String[] args) {
        SpringApplication.run(CpeyfpApplication.class, args);
    }

    @Bean
    ApplicationRunner init(IUsuarioService usuarioService, IPersonaService personaService, IRolService rolService) {
        return args -> {
            System.out.println("Iniciando...");
            // Verificar y crear roles si no existen
            String[] roles = { "ROLE_ADMINISTRADOR", "ROLE_ENCARGADO_PREINSCRIPCION" };
            for (String roleName : roles) {
                Rol rol = rolService.findByNombre(roleName);
                if (rol == null) {
                    rol = new Rol();
                    rol.setNombre(roleName);
                    rolService.save(rol);
                }
            }

            Usuario usuario = usuarioService.buscarPorNombreUsuario("admin");

            if (usuario != null) {
                usuario.setContrasena("123");
                usuarioService.save(usuario);
                return;
            }

            Persona persona = new Persona();
            persona.setNombre("admin");
            persona.setPaterno("A");
            persona.setMaterno("B");
            persona.setCi("123");

            personaService.save(persona);
            Usuario usuario2 = new Usuario();
            usuario2.setNombreUsuario("admin");
            usuario2.setContrasena("123");
            usuario2.setPersona(persona);
            usuarioService.save(usuario2);
        };
    }
}