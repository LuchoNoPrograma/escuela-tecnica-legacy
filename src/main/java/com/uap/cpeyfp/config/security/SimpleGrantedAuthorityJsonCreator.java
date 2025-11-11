package com.uap.cpeyfp.config.security;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/*
* Esta es una clase de utilidad, permite generar JSON de una clase (Authority que es el Rol de SpringBoot) a otra clase (Rol de com.uap.cpeyfp.model.entity.Rol del negocio)
* */
public abstract class SimpleGrantedAuthorityJsonCreator {

    @JsonCreator
    public SimpleGrantedAuthorityJsonCreator(@JsonProperty("authority") String role) {
    }
}
