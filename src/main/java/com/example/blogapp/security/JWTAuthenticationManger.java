package com.example.blogapp.security;

import com.example.blogapp.user.UsersService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;

public class JWTAuthenticationManger implements AuthenticationManager {
    private JwtService jwtService;
    private UsersService usersService;

    public JWTAuthenticationManger() {
        this.jwtService = jwtService;
    }

    public JWTAuthenticationManger(JwtService jwtService, UsersService usersService) {
        this.jwtService = jwtService;
        this.usersService = usersService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        if(authentication instanceof JWTAuthentication){
            var jwtAuthentication = (JWTAuthentication) authentication;
            var jwt = jwtAuthentication.getCredentials();
            var userId = jwtService.retrieveUserID(jwt);

            var userEntity = usersService.getUserById(userId);
            jwtAuthentication.userId = userEntity;
            jwtAuthentication.setAuthenticated(true);
            SecurityContextHolder.getContext().setAuthentication(jwtAuthentication);
            return jwtAuthentication;

        }
        return null;
    }
}
