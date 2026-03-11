package com.forohub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.forohub.domain.usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

@Service
public class TokenService {

    @Value("${api.security.secret}")
    private String apiSecret;

    public String generarToken(Usuario usuario) {
        Algorithm algorithm = Algorithm.HMAC256(apiSecret);
        return JWT.create()
                .withIssuer("forohub")
                .withSubject(usuario.getLogin())
                .withExpiresAt(generarFechaExpiracion())
                .sign(algorithm);
    }

    public String getSubject(String tokenJWT) {
        Algorithm algorithm = Algorithm.HMAC256(apiSecret);
        return JWT.require(algorithm)
                .withIssuer("forohub")
                .build()
                .verify(tokenJWT)
                .getSubject();
    }

    private Instant generarFechaExpiracion() {
        return ZonedDateTime.now(ZoneOffset.of("-05:00")).plusHours(2).toInstant();
    }
}
