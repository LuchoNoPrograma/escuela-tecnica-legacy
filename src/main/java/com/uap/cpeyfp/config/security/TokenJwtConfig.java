package com.uap.cpeyfp.config.security;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;

public class TokenJwtConfig {
    public final static String TOKEN_SECRET = "ZWwtdG9rZW4tc3VwZXItc2VjcmV0by1kZS1jZW50cm8tZGUtcHJveWVjdG9zLWVzcGVjaWFsZXMteS1mb3JtYWNpb24tcGVybWFuZW50ZQ==";//el-token-super-secreto-de-centro-de-proyectos-especiales-y-formacion-permanente
    public final static Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256); //El token se genera cada vez que se reinicia el proyecto
    public final static String TOKEN_PREFIX = "Bearer ";
    public final static String HEADER_STRING = "Authorization";
    public final static long TOKEN_VALIDITY = 10 * 60 * 60000; //60000 es un minuto * 60 es una hora * 24 es un dia
    /*public final static long TOKEN_VALIDITY = 30000;*///30 segundos para pruebas
}