package com.example.blogapp.security;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JwtServiceTests {

    JwtService jwtService = new JwtService();
    @Test
    void canCreateJwtFromUserId(){
        var jwt = jwtService.createJwt(100L);
        assertNotNull(jwt);

    }
}
