package com.uap.cpeyfp.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.hibernate6.Hibernate6Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*Encapsula las configuraciones de JSON como ObjectMapper*/
@Configuration
public class JsonConfig {

    /*Bean que es para inyectar en cualquier lado de spring con esta configuracion de la instancia @Bean*/
    @Bean
    ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();

        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        //Configuración para poder serializar el paquete java.time.* a JSON <=> Java
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

        //Configuracion para evitar serializar campos nulos en JSON; si esta nulo un atributo, entonces el atributo no se serializa
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        //Configuracion para poder serializar sin que estas traigan las relaciones en JSON que estan marcadas con fetch=FetchType.LAZY
        Hibernate6Module hibernate6Module = new Hibernate6Module();
        hibernate6Module.disable(Hibernate6Module.Feature.USE_TRANSIENT_ANNOTATION);
        hibernate6Module.enable(Hibernate6Module.Feature.FORCE_LAZY_LOADING);

        objectMapper.registerModule(new Hibernate6Module());


        return objectMapper;
    }
}
