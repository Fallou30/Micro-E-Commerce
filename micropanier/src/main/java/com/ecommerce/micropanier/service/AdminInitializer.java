/*
package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AdminInitializer(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifie si l'administrateur existe déjà
        Optional<Utilisateur> adminOpt = utilisateurRepository.findByEmail("fallou@gmail.com");

        if (adminOpt.isEmpty()) {
            // Si l'admin n'existe pas, on le crée
            Utilisateur admin = new Utilisateur();
            admin.setNom("Admin");
            admin.setEmail("fallou@gmail.com");
            admin.setRole ("ADMIN");
            admin.setActif (true);
            admin.setMotDePasse(passwordEncoder.encode("admin")); // Mot de passe haché


            utilisateurRepository.save(admin);
            System.out.println("Administrateur créé avec succès.");
        } else {
            System.out.println("L'administrateur existe déjà.");
        }
    }
}
*/
