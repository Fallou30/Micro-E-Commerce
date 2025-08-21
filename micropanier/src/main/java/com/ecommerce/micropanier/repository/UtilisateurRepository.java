package com.ecommerce.micropanier.repository;


import com.ecommerce.micropanier.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email); // Méthode pour trouver un utilisateur par email

    boolean existsByEmail(String email);
}
