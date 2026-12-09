package com.example.blogapp.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    // TODO: Move this to application.properties/application.yml
    private static final String JWT_KEY = "sdmsdjhdsfjsdghdfhhsdfhjsadhjsdfgbdshjfsgqwefgqweiyt";

    private final Algorithm algorithm = Algorithm.HMAC256(JWT_KEY);

    public String  createJwt(Long userId){
      return   JWT.create().withSubject(userId.toString()).withIssuedAt(new Date())//                .withExpiresAt(new Date());
                .sign(algorithm);
    }
    public Long retrieveUserID(String jwtString){
        try{
            var decodedJwt = JWT.decode(jwtString);
            decodedJwt.getSubject();
            return Long.valueOf(decodedJwt.getSubject());

        } catch (JWTDecodeException | NumberFormatException e) {
            throw new RuntimeException(e);
        }

    }

}

