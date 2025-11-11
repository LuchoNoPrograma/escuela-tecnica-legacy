package com.uap.cpeyfp.config.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;

@Log4j2
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(TokenJwtConfig.HEADER_STRING);
        String token = null;
        String nombreUsuario = null;
        if (authHeader != null && authHeader.startsWith(TokenJwtConfig.TOKEN_PREFIX)) {
            token = authHeader.substring(7); //El token comienza desde el string 7: "Bearer mitokensupersecretoenelheader.payloadmejorconocidocomodata.firma"
            nombreUsuario = jwtService.extractUsername(token);
        }

        if (nombreUsuario != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(nombreUsuario);

            log.info("USUARIO: " + nombreUsuario + " || PETICION: [" + request.getMethod() + "]: " + request.getRequestURI());

            Object authoritiesClaims = jwtService.extractAllClaims(token).get("authorities");

            ObjectMapper objectMapperAuthorities = new ObjectMapper().addMixIn(SimpleGrantedAuthority.class, SimpleGrantedAuthorityJsonCreator.class);
            Collection<? extends GrantedAuthority> authorities = Arrays.asList(objectMapperAuthorities.readValue(authoritiesClaims.toString(), SimpleGrantedAuthority[].class));

            if (jwtService.validarToken(token, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, authorities);
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
