package com.ecommerce.micropanier.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "paiement-service", url = "http://localhost:9191")
public interface PaiementClient {
    @PostMapping("/api/paiements/creer")
    Paiement creerPaiement(@RequestBody PaiementRequest paiementRequest);

    @GetMapping("/api/paiements")
    List<Paiement> listerTousLesPaiements();

    @PostMapping("/api/paiements/etat")
    String mettreAJourEtatCommande(@RequestBody EtatCommandeRequest etatCommandeRequest);
    @GetMapping("/api/paiements/{id}")
    Paiement paiementsParCommande(@PathVariable Long id);
}
