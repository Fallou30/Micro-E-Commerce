package com.ecommerce.micropanier.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "statistic-service", url = "http://localhost:9292")
public interface Statistique {
    @GetMapping("api/statistiques/ventes")
    StatistiqueVente obtenirMontantTotalVentes();
    @GetMapping("api/statistiques/produits")
    List<StatistiqueProduit> obtenirProduitsLesPlusVendus();
    @GetMapping("api/statistiques/clients")
    List<StatistiqueClient> obtenirMeilleursClients();
    @GetMapping("api/statistiques/commandes/payees")
    List<Commande> obtenirCommandesPayees();
    @GetMapping("api/statistiques/commandes/en-attente")
    List<Commande> obtenirCommandesEnAttente();
}
