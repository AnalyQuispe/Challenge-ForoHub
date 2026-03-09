package com.foroHub.Api.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String secret;

    public String generarToken(String username){

        try{

            Algorithm algoritmo = Algorithm.HMAC256(secret);
            System.out.println("Generando token para usuario: " + username);

            return JWT.create()
                    .withIssuer("foroHub")
                    .withSubject(username)
                    .withExpiresAt(fechaExpiracion())
                    .sign(algoritmo);

        }catch (Exception e){
            throw new RuntimeException("Error generando token JWT", e);
        }

    }

    private Instant fechaExpiracion(){
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-05:00"));
    }

    public String getSubject(String tokenJWT) {
        try {
                var algoritmo = Algorithm.HMAC256(secret);
                return JWT.require(algoritmo)
                    .withIssuer("foroHub")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (JWTVerificationException exception){
            throw new RuntimeException("Token JWT invalido o     expirado!");
        }
    }
}
