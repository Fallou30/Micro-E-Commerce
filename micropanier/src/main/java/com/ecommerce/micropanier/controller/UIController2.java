package com.ecommerce.micropanier.controller;
import com.ecommerce.micropanier.dto.Client;
import com.ecommerce.micropanier.dto.CommandeClient;
import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.repository.UtilisateurRepository;
import com.ecommerce.micropanier.service.EmailService;
import com.ecommerce.micropanier.service.UtilisateurService;
import com.ecommerce.micropanier.service.VerificationTokenService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
public class UIController2 {
    private final VerificationTokenService verificationTokenService;

    private final CommandeClient clientService; // Service pour les clients
 private final UtilisateurService utilisateurService;
    private final UtilisateurRepository utilisateurRepository;
    private final EmailService emailService;

    public UIController2(UtilisateurService utilisateurService, VerificationTokenService verificationTokenService, CommandeClient clientService, UtilisateurRepository utilisateurRepository, EmailService emailService) {
        this.verificationTokenService = verificationTokenService;
        // Service pour les utilisateurs (propriétaires)
        this.clientService = clientService;
        this.utilisateurService = utilisateurService;
        this.utilisateurRepository = utilisateurRepository;
        this.emailService = emailService;
    }


    @GetMapping("/verifier-email")
    public String verifierEmail(@RequestParam("token") String token, Model model) {
        boolean estValide = verificationTokenService.verifierToken(token);
        if (estValide) {
            model.addAttribute("message", "Votre compte a été bien activé! ");
            return "login";
        } else {
            model.addAttribute("message", "Lien de vérification invalide ou expiré.");
            return "inscription-client";
        }
    }




    // Méthode pour afficher la page de connexion
    @GetMapping("/error")
    public String afficherPageErreur() {
        return "error";  // Vue Thymeleaf pour la page de connexion
    }

    // Méthode pour inscrire un client

    @GetMapping("/inscription-client")
    public String inscriptionClients(Model model) {
        model.addAttribute ("client",new Client());

        return "/inscription-client";
    }
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute ("utilisateur", new Utilisateur ());
        return "login"; // Assurez-vous que cela correspond à votre vue de connexion
    }

  // Assurez-vous d'importer cette classe

/*
    @PostMapping("/login")
    public String redirectionPage(Model model,
                                  @RequestParam("username") String email,
                                  @RequestParam("motDePasse") String motDePasse) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

        if (utilisateur == null) {
            model.addAttribute("message", "Email ou mot de passe incorrect.");
            return "login"; // Renvoie à la vue de connexion
        }

        // Vérifier si l'utilisateur est actif et si le mot de passe est correct
        if (utilisateur.isActif() && passwordEncoder.matches(motDePasse, utilisateur.getMotDePasse())) {
            model.addAttribute("utilisateur", utilisateur);

            if (Objects.equals(utilisateur.getRole(), "ADMIN")) {
                return "redirect:/admin/dashboard"; // Correction du nom de la route
            } else {
                return "redirect:/produits";
            }
        } else {
            // Gérer les cas où l'utilisateur n'est pas actif ou le mot de passe est incorrect
            if (!utilisateur.isActif()) {
                emailService.envoyerEmailVerification(utilisateur);
                model.addAttribute("message", "Veuillez vérifier votre boîte de réception. Un email vous a été envoyé pour vérifier votre compte.");
            } else {
                model.addAttribute("message", "Email ou mot de passe incorrect.");
            }
            return "login"; // Renvoie à la vue de connexion
        }
    }
*/

    @PostMapping("/inscription-client")
    public String inscriptionClient(@Valid @RequestBody Client clientInscription, BindingResult result, Model model) {
        if (result.hasErrors()) {
            // Si l'email n'est pas valide ou d'autres erreurs
            model.addAttribute("errors", result.getAllErrors());
            return "inscription-client";
        }

        // Vérification si un utilisateur existe déjà avec cet email
        if (!utilisateurRepository.existsByEmail(clientInscription.getEmail())) {
            Utilisateur nouvelUtilisateur = new Utilisateur();
            nouvelUtilisateur.setEmail(clientInscription.getEmail());
            nouvelUtilisateur.setMotDePasse("client"); // Hachage du mot de passe
            nouvelUtilisateur.setNom(clientInscription.getNom());

            // Enregistrement de l'utilisateur avec un rôle par défaut
            utilisateurService.enregistrerUtilisateur(nouvelUtilisateur, "USER");
            clientService.ajouterClient(clientInscription);

            // Envoi de l'email de vérification
            emailService.envoyerEmailVerification (nouvelUtilisateur);

            return "redirect:/login";
        } else {
            model.addAttribute("message", "Un utilisateur existe déjà avec cet email");
            return "inscription-client";
        }
    }
    @GetMapping("/inscription-admin")
    public String afficherFormulaireInscriptionAdmin(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "/admin/inscription-admin";
    }

    @PostMapping("/inscription-admin")
    public String inscrireAdmin(@Valid @ModelAttribute("utilisateur") Utilisateur utilisateur, BindingResult result, Model model) {
        // Vérifier si le formulaire contient des erreurs de validation
        if (result.hasErrors()) {
            return "/admin/inscription-admin"; // Retourner la vue avec les erreurs
        }

        try {
            // Vérifier si un utilisateur avec cet email existe déjà
            if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
                model.addAttribute("messageErreur", "Un utilisateur existe déjà avec cet email.");
                return "/admin/inscription-admin";
            }

            utilisateur.setActif(false);  // Non actif tant que l'email n'est pas vérifié
            utilisateurService.enregistrerUtilisateur(utilisateur, "ADMIN");

            // Envoyer un email de vérification à l'administrateur
            emailService.envoyerEmailVerification(utilisateur);

            // Rediriger vers une page informant l'utilisateur de vérifier son email
            return "redirect:/email-verification-pending";
        } catch (IllegalArgumentException e) {
            model.addAttribute("messageErreur", e.getMessage());
            return "/admin/inscription-admin";
        }
    }


    // Redirection vers la page de connexion après l'inscription

}


    // Redirection après une connexion réussie


