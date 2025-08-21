package com.ecommerce.microvente.service;


import com.ecommerce.microvente.entity.Client;
import com.ecommerce.microvente.entity.Commande;
import com.ecommerce.microvente.entity.DetailsCommande;
import com.ecommerce.microvente.entity.Produit;
import com.ecommerce.microvente.repository.ClientRepository;
import com.ecommerce.microvente.repository.CommandeRepository;
import com.ecommerce.microvente.repository.DetailsCommandeRepository;
import com.ecommerce.microvente.repository.ProduitClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {
    private final DetailsCommandeRepository detailsCommandeRepository;
    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;

    private final ProduitClient produitClient;

    public CommandeService(DetailsCommandeRepository detailsCommandeRepository, ProduitClient produitClient, ClientRepository clientRepository, CommandeRepository commandeRepository) {
        this.detailsCommandeRepository = detailsCommandeRepository;
        this.produitClient = produitClient;
        this.clientRepository = clientRepository;
        this.commandeRepository = commandeRepository;
    }


    // Autres méthodes...

    public Commande mettreAJourEtat(Long id, String etat) {
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
        commande.setEtat(etat);
        return commandeRepository.save(commande);
    }
    public Commande creerCommande(Long clientId, Date dateCommande, String etat) {
        // Récupérer le client à partir de la base de données pour éviter l'erreur
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        // Créer la nouvelle commande
        Commande commande = new Commande();
        commande.setClient(client);  // Lier le client récupéré
        commande.setDateCommande(dateCommande);
        commande.setEtat(etat);

        // Sauvegarder la commande
        return commandeRepository.save(commande);
    }

    public List<Commande> listerToutesLesCommandes() {
        return commandeRepository.findAll();
    }

    public Optional<Commande> recupererCommandeParId(Long id) {
        return commandeRepository.findById(id);
    }
    @Transactional
    public Commande creerCommandeAvecDetails(Long clientId, Date dateCommande, String etat, List<DetailsCommande> detailsCommandes) {
        // Récupérer le client
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        // Créer une nouvelle commande
        Commande commande = new Commande();
        commande.setClient(client);
        commande.setDateCommande(dateCommande);
        commande.setEtat(etat);

        // Liste pour les détails de commande associés
        List<DetailsCommande> detailsCommandeAssocies = new ArrayList<> ();

        // Créer et associer les détails de commande
        for (DetailsCommande detailsCommande : detailsCommandes) {
            DetailsCommande detailsAssocie = ajouterDetailsCommande(detailsCommande, commande);
            detailsCommandeAssocies.add(detailsAssocie);
        }

        System.out.println("Création de la commande pour le client : " + client.getNom());
        System.out.println("Détails de la commande : " + detailsCommandeAssocies.size() + " éléments");

        // Associer les détails à la commande avant de sauvegarder
        commande.setDetailsCommandeList(detailsCommandeAssocies);

        // Sauvegarder la commande avec les détails associés
        return commandeRepository.save(commande);
    }

    // Fonction pour ajouter les détails de commande
    private DetailsCommande ajouterDetailsCommande(DetailsCommande detailsCommande, Commande commande) {
        // Récupérer le produit associé à partir de l'ID du produit dans le détail de commande
        Produit produit = produitClient.getProduitById(detailsCommande.getProduitId());

        if (produit != null && produit.getQuantite() >= detailsCommande.getQuantite()) {
            // Définir le prix basé sur le produit récupéré
            detailsCommande.setPrix(produit.getPrix());

            // Associer le détail de commande à la commande
            detailsCommande.setCommande(commande);

            // Sauvegarder le détail de la commande
            return detailsCommandeRepository.save(detailsCommande);
        } else {
            throw new IllegalStateException("Le produit est indisponible ou la quantité demandée est insuffisante");
        }
    }


    public void  supprimerCommandeParId(Long id) {
        commandeRepository.deleteById (id);
    }

    public void supprimerCommandes() {
        commandeRepository.deleteAll ();
    }

    public Commande modifierCommande(Long id, Commande commandeupdate) {
        Commande commande =commandeRepository.findById (id).orElse(null);

        if (commande != null) {
                commande.setEtat (commandeupdate.getEtat());
            commande.setDateCommande (commandeupdate.getDateCommande ());
            return commandeRepository.save(commande);
        }

        return null;
    }


    public List<Commande> listerToutesLesCommandesParClient(Long id) {
        Client client=clientRepository.findById (id).orElse (null);
        return commandeRepository.findAllByClient(client);
    }
}

