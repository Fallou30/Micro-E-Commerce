package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.dto.CommandeClient;
import com.ecommerce.micropanier.dto.CustomerUserDetails;
import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.repository.UtilisateurRepository;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    public CustomerUserDetailsService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }
    @Transactional
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Recherche l'utilisateur par email
        Utilisateur utilisateur = utilisateurRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable : " + username));

        String role = "ROLE_" + utilisateur.getRole(); //  le rôle est bien formaté

        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role);

        // Créer et retourner un CustomerUserDetails
        return new CustomerUserDetails(
                utilisateur.getId(),
                utilisateur.getEmail (),
                utilisateur.getNom(),
                utilisateur.getMotDePasse(),
                Collections.singletonList(authority),
                utilisateur.isActif ()
        );
    }



}
