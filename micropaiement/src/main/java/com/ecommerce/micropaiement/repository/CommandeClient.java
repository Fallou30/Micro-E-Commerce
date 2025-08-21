package com.ecommerce.micropaiement.repository;

import com.ecommerce.micropaiement.service.CommandeDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "commande-service", url = "http://localhost:9191")
public interface CommandeClient {

    @PutMapping("/api/commandes/{id}/etat")
    void mettreAJourEtatCommande(@PathVariable("id") Long idCommande, @RequestParam String etat);
    @GetMapping("/api/commandes/{id}/details")
    List<CommandeDetails> recupererDetailsCommande( @PathVariable Long id);

}
