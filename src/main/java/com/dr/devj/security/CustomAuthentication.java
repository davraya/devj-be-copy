package com.dr.devj.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;

public class CustomAuthentication extends AbstractAuthenticationToken {

    private final String principal; // Typically the user's identifier (e.g., username or email)
    private final String role;      // Role or authority assigned to the user

    public CustomAuthentication(String principal, String role) {
        super(Collections.singletonList(new SimpleGrantedAuthority(role))); // Set the role as authority
        this.principal = principal;
        this.role = role;
        this.setAuthenticated(true); // Mark this authentication as verified
    }

    @Override
    public Object getCredentials() {
        return null; // No password/credentials since we're using JWT
    }

    @Override
    public Object getPrincipal() {
        return principal; // Return the principal (e.g., username or email)
    }

    public String getRole() {
        return role; // Return the user's role
    }
}
