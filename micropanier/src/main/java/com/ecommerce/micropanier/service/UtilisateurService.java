package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.dto.*;
import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final PaiementClient paiementClient;
     private final CommandeClient commandeClient;

    @Autowired
    public UtilisateurService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder, PaiementClient paiementClient, CommandeClient commandeClient) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.paiementClient = paiementClient;
        this.commandeClient = commandeClient;
    }

    // Méthode pour créer un nouvel utilisateur
    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse())); // Hachage du mot de passe
        return utilisateurRepository.save(utilisateur);
    }

    // Méthode pour authentifier un utilisateur
//    public boolean authentifierUtilisateur(String email, String motDePasse) {
//        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(email);
//        if (utilisateurOpt.isPresent()) {
//            Utilisateur utilisateur = utilisateurOpt.get();
//            return passwordEncoder.matches(motDePasse, utilisateur.getMotDePasse()); // Vérifier le mot de passe
//        }
//        return false; // Utilisateur non trouvé ou mot de passe incorrect
//    }

    // Méthode pour récupérer un utilisateur par email
    public Utilisateur recupererUtilisateurParEmail(String email) {
        return utilisateurRepository.findByEmail(email).orElse(null);
    }
    public boolean estUtilisateurAdministrateur(String email) {
        // On peut définir une condition ici. Exemple : vérifier si l'email est "admin@example.com"
        Utilisateur utilisateur = recupererUtilisateurParEmail(email);

        return utilisateur.getEmail().equalsIgnoreCase(email);
    }
    public void enregistrerClientsExistants() {
        // Récupérer tous les clients existants
        List<Client> clients = commandeClient.obtenirTousLesClients (); // Assure-toi d'avoir une méthode pour récupérer tous les clients

        for (Client client : clients) {
            // Vérifie si l'utilisateur existe déjà pour éviter les doublons
            if (!utilisateurRepository.existsByEmail(client.getEmail())) {
                // Créer un nouvel utilisateur à partir des informations du client
                Utilisateur utilisateur = new Utilisateur();
                utilisateur.setEmail(client.getEmail());
                utilisateur.setMotDePasse( passwordEncoder.encode("client")); // Assure-toi que le mot de passe est haché si nécessaire
                utilisateur.setNom(client.getNom()); // Utilise le nom du client ou une autre source d'information
                utilisateur.setRole("USER"); // Attribuer le rôle CLIENT

                // Enregistrer l'utilisateur dans la base de données
                utilisateurRepository.save(utilisateur);
            }
        }
    }
    public List<Paiement> listerTousLesPaiementsParClient(Long id) {
        List<Paiement> tousLesPaiements = new ArrayList<> (); // Liste pour accumuler tous les paiements
        List<Commande> commandes = commandeClient.obtenirCommandeParIdClient(id); // Obtenir les commandes pour le client

        for (Commande commande : commandes) {
            // Ajouter les paiements de chaque commande à la liste
            Paiement paiementPourCommande = paiementClient.paiementsParCommande(commande.getIdcommande());
            tousLesPaiements.add(paiementPourCommande); // Ajouter tous les paiements de cette commande
        }

        return tousLesPaiements; // Retourner la liste accumulée des paiements
    }

    public void enregistrerUtilisateur(Utilisateur utilisateur, String role) {
        utilisateur.setRole(role);
        // Assurez-vous que le champ 'role' existe dans la classe Utilisateur
        creerUtilisateur (utilisateur);
    }

}
