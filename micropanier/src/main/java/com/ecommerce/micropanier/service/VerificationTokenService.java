package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.entity.VerificationToken;
import com.ecommerce.micropanier.repository.UtilisateurRepository;
import com.ecommerce.micropanier.repository.VerificationTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class VerificationTokenService {

    private final VerificationTokenRepository tokenRepository;

    private final UtilisateurRepository utilisateurRepository;

    // Durée de validité du token, par exemple 24 heures
    private static final int EXPIRATION_TIME_MINUTES = 60 * 24;

    public VerificationTokenService(VerificationTokenRepository tokenRepository, UtilisateurRepository utilisateurRepository) {
        this.tokenRepository = tokenRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    // Générer et sauvegarder un token pour un utilisateur
    public String genererToken(Utilisateur utilisateur) {
        String token = UUID.randomUUID().toString();

        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setToken(token);
        verificationToken.setUtilisateur(utilisateur);
        verificationToken.setDateExpiration(LocalDateTime.now().plusMinutes(EXPIRATION_TIME_MINUTES));

        tokenRepository.save(verificationToken);

        return token;
    }

    // Vérifier si un token est valide
    public boolean verifierToken(String token) {
        VerificationToken verificationToken = tokenRepository.findByToken(token);
        if (verificationToken == null || verificationToken.getDateExpiration().isBefore(LocalDateTime.now())) {
            return false; // Token invalide ou expiré
        }
        // Si le token est valide, on peut activer l'utilisateur
        activerUtilisateur(verificationToken.getUtilisateur());
        return true;
    }

    // Activer l'utilisateur en le marquant comme vérifié
    public void activerUtilisateur(Utilisateur utilisateur) {
        utilisateur.setActif(true);
        utilisateurRepository.save(utilisateur);
    }
}
