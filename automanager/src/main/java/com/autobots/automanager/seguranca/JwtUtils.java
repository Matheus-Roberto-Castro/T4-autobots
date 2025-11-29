package com.autobots.automanager.seguranca;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtUtils {

    @Value("${jwt.secret}")
    private String assinatura;

    @Value("${jwt.expiration}")
    private Long duracao;

    public String gerarToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();

        claims.put("roles", userDetails.getAuthorities());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + duracao))
                .signWith(SignatureAlgorithm.HS512, assinatura.getBytes())
                .compact();
    }

    private Claims obterClaims(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(assinatura.getBytes())
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            return null;
        }
    }

    public String obterNomeUsuario(String token) {
        Claims claims = obterClaims(token);
        return claims != null ? claims.getSubject() : null;
    }

    public boolean validarToken(String token) {
        Claims claims = obterClaims(token);
        if (claims == null) {
            return false;
        }

        Date dataExpiracao = claims.getExpiration();
        Date agora = new Date(System.currentTimeMillis());

        return agora.before(dataExpiracao) && claims.getSubject() != null;
    }
}