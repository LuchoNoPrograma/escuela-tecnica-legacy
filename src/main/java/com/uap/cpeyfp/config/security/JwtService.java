package com.uap.cpeyfp.config.security;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtService {
    @Value("${usic.entorno}")
    private String ENTORNO;

    private String createToken(Map<String, Object> claims, String userName) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + TokenJwtConfig.TOKEN_VALIDITY))
                .signWith(this.getSignKey()).compact();
    }


    public String generarToken(UserDetails userDetails) throws JsonProcessingException {
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", new ObjectMapper().writeValueAsString(userDetails.getAuthorities()));
        return this.createToken(claims, userDetails.getUsername());
    }

    private Key getSignKey() {
        if (ENTORNO.equals("produccion")) {
            return TokenJwtConfig.SECRET_KEY;
        }

        //Si no se pone nada se sobre-entiende que es desarrollo
        byte[] keyBytes = Decoders.BASE64.decode(TokenJwtConfig.TOKEN_SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUsername(String token) {
        return this.extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return this.extractClaim(token, Claims::getExpiration);
    }

    /*
     * Es solo una funcion de utilidad, le pasas el token y te retorna un valor
     *
     * Ni yo se como funciona, extraje de internet
     * */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = this.extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(this.getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return this.extractExpiration(token).before(new Date());
    }

    /**
     * @return true si el nombre usuario coincide y el token no ha expirado, caso contrario false
     * ya la autenticacion se hace en: (Ctrl+Click para ir al metodo)
     * @see com.uap.cpeyfp.config.security.JwtAuthenticationFilter#doFilterInternal(HttpServletRequest, HttpServletResponse, FilterChain)
     */

    public Boolean validarToken(String token, UserDetails userDetails) {
        final String nombreUsuario = this.extractUsername(token);
        return (nombreUsuario.equals(userDetails.getUsername()) && !this.isTokenExpired(token));
    }
}
