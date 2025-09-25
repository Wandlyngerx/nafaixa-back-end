package com.app.nafaixa.infra.security;

import com.app.nafaixa.entities.User;
import com.app.nafaixa.exceptions.custom.InternalApiException;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class JwtService {
    private String secret = "secret";


    public String generateToken(User user){
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);

             String token = JWT.create()
                    .withIssuer("api-nafaixa")
                    .withSubject(user.getEmail())
                    .withExpiresAt(this.genareteExpirationToken())
                    .sign(algorithm);

             return token;
        }catch (JWTCreationException e){
            throw new InternalApiException("erro ao criar token");
        }
    }

    public String validateToken(String token){
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);

            return JWT.require(algorithm)
                    .withIssuer("api-nafaixa")
                    .build()
                    .verify(token)
                    .getSubject();

        }catch (JWTVerificationException e){
            return null;
        }
    }

    private Instant genareteExpirationToken(){
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}
