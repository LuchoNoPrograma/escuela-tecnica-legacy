package com.uap.cpeyfp.config;

import com.uap.cpeyfp.config.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * @author Luis Alberto Morales Villaca
 * CONSIDERACIONES:
 * 1.- la anotacion @EnableJpaAuditing permite detectar toda transaction de guardar o modificar
 * 2.- auditorAwareRef = "nombreDelBean", el cual es, el nombre del metodo que realiza la logica de la auditoria, en todas las entidades
 * que extiendan de la clase
 * @see com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision, debido a la anotacion @EntityListeners (AuditingEntityListener.class)
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditarIdUsuario")
@Log4j2
@RequiredArgsConstructor
public class AuditoryConfig {
    /**
     * AuditorAware<T> es Una interfaz que utiliza JPA para manejar QUIEN REALIZO UNA OPERACION en la BD
     * *
     * AuditorAware<TipoDato>, no es posible por el momento Auditar un Usuario,
     * entonces manejarlo con un IUsuarioService para obtener por Id el SecUsuario de quien realizo
     * una operacion en la BD
     * *
     * Se usa una expresion lambda return () -> {}; en lugar de:
     * return new AuditorAware<TipoDato>() {
     *
     * @Override public Optional<TipoDato> getCurrentAuditor(){};
     * *
     * En pocas palabras devuelve una nueva instancia de una clase anonima que implementa AuditorAware<TipoDato>
     * donde se sobreescribe el unico metodo:
     * *
     * public Optional<TipoDato> getCurrentAuditor();
     * *
     * y si este tiene un dato
     * Se registrara en la super clase AuditoriaRevision en las anotaciones:
     * @CreatedBy TipoDato tipoDato
     * @LastModifiedBy TipoDato tipoDato
     * <p>
     * De lo contrario se registrara null en la BD
     */


    @Bean
    AuditorAware<Long> auditarIdUsuario() {
        return () -> {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated()) {
                Object principal = authentication.getPrincipal();
                if (principal instanceof UserDetailsImpl userDetails) {
                    Long idUsuario = userDetails.getId();
                    return Optional.of(idUsuario);
                } else {
                    return Optional.empty();
                }
            } else {
                return Optional.empty();
            }
        };
    }
}