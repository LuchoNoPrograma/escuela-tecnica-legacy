package com.uap.cpeyfp.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfig {
    private SecurityScheme createAPIKeyScheme() {
        return new SecurityScheme().type(SecurityScheme.Type.HTTP)
                .bearerFormat("JWT")
                .scheme("bearer");
    }


    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new Components().addSecuritySchemes("Bearer Authentication", createAPIKeyScheme()))
                .info(new Info()
                        .version("v1")
                        .title("API REST de Centro de proyectos especiales y formacion permanente")
                        .description("""
                                Documentación de la API del Centro de proyectos especiales y formación permanente.
                                \n
                                Consideraciones:
                                                                
                                #1 Se requiere autenticación JWT para acceder aquellas rutas que empiecen con /api.
                                                                
                                #2 Para autenticarse y obtener un JWT, se requiere que ingrese un usuario y contrasena valido en la petición POST /jwt-auth/generar-token.
                                                                
                                #3 Debe copiar el JWT generado en la petición POST /jwt-auth/generar-token y pegar el JWT en el menu Authorize.
                                """));

    }


}
