package com.ecommerce.micropanier.dto;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "commande-service",url = "http://localhost:9191")
public interface CommandeClient {
    @GetMapping("/api/commandes/{id}/details")
    List<CommandeDetails> obtenirDetailsCommandes(@PathVariable Long id) ;
    @GetMapping("/api/commandes")
    List<Commande> obtenirListeCommandes() ;
    @GetMapping("/api/clients")
    List<Client> obtenirTousLesClients();
    @GetMapping("/api/clients/{id}/commande")
    Client obtenirClientParId(@PathVariable Long id);
    @GetMapping("/api/clients/{id}")
    Client obtenirClientParSonId(@PathVariable Long id);
    @PostMapping("/api/commandes")
    Commande creerCommande(@RequestBody CheckoutDto checkoutDto);
    @PostMapping("/api/clients")
    ResponseEntity<Client> ajouterClient(@RequestBody Client client);

    @PutMapping("/api/clients/{id}")
    Client modifierClient(@PathVariable Long id, @RequestBody Client client);
    @DeleteMapping("/api/clients/{id}")
    void supprimerClient(@PathVariable Long id);
    @PutMapping("/api/commandes/{id}")
    Commande modifierCommande(@PathVariable Long id,@RequestBody Commande commande);
    @DeleteMapping("/api/commandes/{id}")
    void supprimerCommande(@PathVariable Long id);
    @GetMapping("/api/clients/email")
    Client obtenirClientParEmail(@RequestParam String email);
    @GetMapping("/api/commandes/{id}/clients")
    List<Commande> obtenirCommandeParIdClient(@PathVariable Long id);
}
