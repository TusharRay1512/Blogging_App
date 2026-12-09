package com.example.blogapp.security;

import org.springframework.security.web.authentication.AuthenticationFilter;



public class JwtAuthenticationFilter extends AuthenticationFilter {
    private JWTAuthenticationManger jwtAuthenticationManger;

    public JwtAuthenticationFilter(JWTAuthenticationManger jwtAuthenticationManger){

        super(jwtAuthenticationManger,new JWTAuthenticationConverter());
    }

}
