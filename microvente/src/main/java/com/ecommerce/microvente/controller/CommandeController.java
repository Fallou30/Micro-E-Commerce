package com.ecommerce.microvente.controller;
import com.ecommerce.microvente.entity.Client;
import com.ecommerce.microvente.entity.Commande;
import com.ecommerce.microvente.entity.DetailsCommande;
import com.ecommerce.microvente.service.CommandeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController( CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @PostMapping
    public ResponseEntity<Commande> creerCommande(@RequestBody CommandeRequest commandeRequest) {
        List<DetailsCommande> detailsCommandes = commandeRequest.getDetailsCommandes();
        Commande nouvelleCommande = commandeService.creerCommandeAvecDetails(
                commandeRequest.getClientId(),
                commandeRequest.getDateCommande(),
                commandeRequest.getEtat(),
                detailsCommandes
        );
        return ResponseEntity.ok(nouvelleCommande);
    }
    @PutMapping("/{id}/etat")
    public ResponseEntity<Commande> mettreAJourEtatCommande(@PathVariable Long id, @RequestParam String etat) {
        Commande commandeMiseAJour = commandeService.mettreAJourEtat(id, etat);
        return ResponseEntity.ok(commandeMiseAJour);
    }

    // Classe interne pour mapper la requête
    public static class CommandeRequest {
        private Long clientId;
        private Date dateCommande;
        private String etat;
        private List<DetailsCommande> detailsCommandes;

        // Getters et setters...

        public Long getClientId() {
            return clientId;
        }

        public void setClientId(Long clientId) {
            this.clientId = clientId;
        }

        public Date getDateCommande() {
            return dateCommande;
        }

        public void setDateCommande(Date dateCommande) {
            this.dateCommande = dateCommande;
        }

        public String getEtat() {
            return etat;
        }

        public void setEtat(String etat) {
            this.etat = etat;
        }

        public List<DetailsCommande> getDetailsCommandes() {
            return detailsCommandes;
        }

        public void setDetailsCommandes(List<DetailsCommande> detailsCommandes) {
            this.detailsCommandes = detailsCommandes;
        }
    }


    @GetMapping
    public ResponseEntity<List<Commande>> listerToutesLesCommandes() {
        List<Commande> commandes = commandeService.listerToutesLesCommandes();
        return ResponseEntity.ok(commandes);
    }
    @GetMapping("/{id}/clients")
    public ResponseEntity<List<Commande>> listerToutesLesCommandesParIdClent(@PathVariable Long id) {
        List<Commande> commandes = commandeService.listerToutesLesCommandesParClient(id);
        return ResponseEntity.ok(commandes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Commande> recupererCommandeParId(@PathVariable Long id) {
        Optional<Commande> commande = commandeService.recupererCommandeParId(id);
        return commande.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/{id}/details")
    public ResponseEntity<List<DetailsCommande>> recupererDetailsCommande(@PathVariable Long id) {
        Optional<Commande> commande = commandeService.recupererCommandeParId(id);

        if (commande.isPresent()) {
            // Récupérer la liste des détails de commande associés à cette commande
            List<DetailsCommande> detailsCommandes = commande.get().getDetailsCommandeList();

            return ResponseEntity.ok(detailsCommandes);
        } else {
            return ResponseEntity.notFound().build();
        }}


    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> supprimerCommandeParId(@PathVariable Long id) {
          commandeService.supprimerCommandeParId(id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping
    public ResponseEntity<Void> supprimerCommandes() {
        commandeService.supprimerCommandes();
        return ResponseEntity.noContent().build();
    }
    @PutMapping("{id}")
    public ResponseEntity<Commande> modifierClient(@PathVariable Long id, @RequestBody Commande commande)
    {
        Commande commandemodifie=commandeService.modifierCommande(id,commande);
        return ResponseEntity.ok(commandemodifie);
    }
}

