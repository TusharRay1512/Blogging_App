package com.example.blogapp.security;

import com.example.blogapp.user.UserEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import javax.security.auth.Subject;
import java.util.Collection;
import java.util.List;

public class JWTAuthentication  implements Authentication {
    String jwt ;
    UserEntity userId;

    public JWTAuthentication(String jwtString) {
        this.jwt = jwtString;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getCredentials() {
        return jwt;
    }

    @Override
    public @Nullable Object getDetails() {
        return null;
    }

    @Override
    public @Nullable UserEntity getPrincipal() {
        return userId;
    }

    @Override
    public boolean isAuthenticated() {
        return (userId!=null);
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {

    }

    @Override
    public boolean equals(Object another) {
        return false;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public boolean implies(Subject subject) {
        return Authentication.super.implies(subject);
    }


}
