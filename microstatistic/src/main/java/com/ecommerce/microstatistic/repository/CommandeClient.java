package com.ecommerce.microstatistic.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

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
}
