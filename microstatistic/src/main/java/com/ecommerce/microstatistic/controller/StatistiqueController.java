package com.ecommerce.microstatistic.controller;

import com.ecommerce.microstatistic.entity.StatistiqueClient;
import com.ecommerce.microstatistic.entity.StatistiqueProduit;
import com.ecommerce.microstatistic.entity.StatistiqueVente;
import com.ecommerce.microstatistic.repository.Commande;
import com.ecommerce.microstatistic.service.StatistiqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/statistiques")
public class StatistiqueController {

    private final StatistiqueService statistiquesService;

    public StatistiqueController(StatistiqueService statistiquesService) {
        this.statistiquesService = statistiquesService;
    }

    @GetMapping("/ventes")
    public ResponseEntity<StatistiqueVente> obtenirMontantTotalVentes() {
        StatistiqueVente statistiqueVente = statistiquesService.calculerMontantTotalVentes();
        return ResponseEntity.ok(statistiqueVente);
    }

    @GetMapping("/produits")
    public ResponseEntity<List<StatistiqueProduit>> obtenirProduitsLesPlusVendus() {
        List<StatistiqueProduit> statistiquesProduits = statistiquesService.calculerProduitsLesPlusVendus();
        return ResponseEntity.ok(statistiquesProduits);
    }

    @GetMapping("/clients")
    public ResponseEntity<List<StatistiqueClient>> obtenirMeilleursClients() {
        List<StatistiqueClient> statistiquesClients = statistiquesService.calculerMeilleursClients();
        return ResponseEntity.ok(statistiquesClients);
    }
    // Endpoint pour obtenir les commandes payées
    @GetMapping("/commandes/payees")
    public ResponseEntity<List<Commande>> obtenirCommandesPayees() {
        List<Commande> commandesPayees = statistiquesService.obtenirCommandesPayees();
        return ResponseEntity.ok(commandesPayees);
    }

    // Endpoint pour obtenir les commandes en attente
    @GetMapping("/commandes/en-attente")
    public ResponseEntity<List<Commande>> obtenirCommandesEnAttente() {
        List<Commande> commandesEnAttente = statistiquesService.obtenirCommandesEnAttente();
        return ResponseEntity.ok(commandesEnAttente);
    }

}
