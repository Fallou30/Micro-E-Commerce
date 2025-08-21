package com.ecommerce.micropanier.dto;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class CustomerUserDetails implements UserDetails {
    private Long id;
    private String username; // Adresse e-mail
    private String nom; // Nom de l'utilisateur
    private String password;
    private Collection<? extends GrantedAuthority> authorities; // Les rôles (USER ou ADMIN)
    private boolean actif; // Pour gérer l'état de l'utilisateur

    public CustomerUserDetails(Long id, String username, String nom, String password,
                               Collection<? extends GrantedAuthority> authorities, boolean actif) {
        this.id = id;
        this.username = username; // Utilisé pour l'authentification (email)
        this.nom = nom; // Nom de l'utilisateur
        this.password = password;
        this.authorities = authorities;
        this.actif = actif;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username; // Utilisé pour l'authentification
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return actif; // Utilisateur actif ou non
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return actif; // Utilisateur activé ou non
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom; // Getter pour le nom
    }

    public void setNom(String nom) {
        this.nom = nom; // Setter pour le nom
    }

    public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
        this.authorities = authorities;
    }
}
