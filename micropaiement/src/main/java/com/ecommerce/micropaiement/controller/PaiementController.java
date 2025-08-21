package com.ecommerce.micropaiement.controller;

import com.ecommerce.micropaiement.entity.Paiement;
import com.ecommerce.micropaiement.repository.CommandeClient;
import com.ecommerce.micropaiement.repository.PaiementRepository;
import com.ecommerce.micropaiement.service.PaiementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final PaiementService paiementService;
    private final CommandeClient commandeClient;
    public PaiementController(PaiementService paiementService, CommandeClient commandeClient) {
        this.paiementService = paiementService;
        this.commandeClient = commandeClient; // Injecter CommandeClient
    }


    // Créer un paiement pour une commande
    @PostMapping("/creer")
    public ResponseEntity<Paiement> creerPaiement(@RequestBody PaiementRequest paiementRequest) {
        System.out.println("Requête de paiement reçue : " + paiementRequest);
        if (paiementRequest.getCommandeId() == null) {
            return ResponseEntity.badRequest().body(null);
        }
        Paiement paiement = paiementService.creerPaiement(
                paiementRequest.getCommandeId(),
                paiementRequest.getMoyen()
        );
        return ResponseEntity.ok(paiement);
    }

    public static class PaiementRequest {

        private Long commandeId;
        private String moyen;

        // Getters et Setters
        public Long getCommandeId() {
            return commandeId;
        }

        public void setCommandeId(Long commandeId) {
            this.commandeId = commandeId;
        }
        public String getMoyen() {
            return moyen;
        }

        public void setMoyen(String moyen) {
            this.moyen = moyen;
        }
    }


    // Mettre à jour l'état de la commande après le paiement
    @PostMapping("/etat")
    public ResponseEntity<String> mettreAJourEtatCommande(@RequestBody EtatCommandeRequest etatCommandeRequest) {
        commandeClient.mettreAJourEtatCommande(
                etatCommandeRequest.getCommandeId(),
                etatCommandeRequest.getEtat()
        );
        return ResponseEntity.ok("État de la commande mis à jour avec succès.");
    }

    public static class EtatCommandeRequest {

        private Long commandeId;
        private String etat;

        // Getters et Setters
        public Long getCommandeId() {
            return commandeId;
        }

        public void setCommandeId(Long commandeId) {
            this.commandeId = commandeId;
        }

        public String getEtat() {
            return etat;
        }

        public void setEtat(String etat) {
            this.etat = etat;
        }
    }
    @GetMapping
    public ResponseEntity<List<Paiement>> listerTousLesPaiements() {
        List<Paiement> paiements = paiementService.listerTousLesPaiementts();
        return ResponseEntity.ok(paiements);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Paiement> PaiementsParCommande( @PathVariable Long id) {
        Paiement paiement = paiementService.paiementParIdCommande(id);
        return ResponseEntity.ok(paiement);
    }

}
