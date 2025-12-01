package com.example.clinica.security;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.text.Normalizer;
import java.util.Date;


@Component
public class JwtUtil {

    private final String SECRET_KEY = "9jfEawRCYDZ3GTbLqmUm0NzpRjd3LkWJ";

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    public String generarToken(UserDetails userDetails, String rol) {
        String rolNormalizado = Normalizer.normalize(rol.toUpperCase(), Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "");

        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .claim("rol", rolNormalizado)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hora
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims extraerClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extraerUsuario(String token) {
        return extraerClaims(token).getSubject();
    }

    public boolean validarToken(String token, UserDetails userDetails) {
        try {
            String usuarioExtraido = extraerUsuario(token);
            return usuarioExtraido.equals(userDetails.getUsername());
        } catch (ExpiredJwtException e) {
            System.out.println("❌ Token expirado: " + e.getMessage());
        } catch (JwtException e) {
            System.out.println("❌ Token inválido: " + e.getMessage());
        }
        return false;
    }

    public Date getExpirationDate(String token) {
        return extraerClaims(token).getExpiration();
    }

}
