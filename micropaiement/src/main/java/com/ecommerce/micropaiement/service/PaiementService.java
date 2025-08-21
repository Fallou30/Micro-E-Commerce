package com.ecommerce.micropaiement.service;

import com.ecommerce.micropaiement.entity.Paiement;
import com.ecommerce.micropaiement.repository.CommandeClient;
import com.ecommerce.micropaiement.repository.PaiementRepository;
import com.ecommerce.micropaiement.repository.ProduitClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final CommandeClient commandeClient; // Un client REST pour interagir avec le microservice des commandes
    private final ProduitClient produitClient;
    public PaiementService(CommandeClient commandeClient, PaiementRepository paiementRepository, ProduitClient produitClient) {
        this.commandeClient = commandeClient;
        this.paiementRepository = paiementRepository;
        this.produitClient = produitClient;
    }

    public Paiement creerPaiement(Long idCommande, String moyenPaiement) {
        // Récupérer les détails de la commande à partir du microservice des commandes
        System.out.println("Récupération des détails pour la commande ID: " + idCommande);

        // Récupérer la liste des détails de la commande
        List<CommandeDetails> detailsCommandes = commandeClient.recupererDetailsCommande(idCommande);

        // Vérifiez que les détails de la commande ne sont pas nuls ou vides
        if (detailsCommandes == null || detailsCommandes.isEmpty()) {
            throw new IllegalArgumentException("Aucune commande trouvée avec l'ID " + idCommande);
        }

        // Calculer le montant total à partir des détails de la commande
        double montantTotal = 0.0;

        // Parcourir chaque détail de la commande
        for (CommandeDetails details : detailsCommandes) {
            Long produitId = details.getProduitId();
            int quantite = details.getQuantite();
            double prixUnitaire = details.getPrix();

            // Ajouter au montant total
            montantTotal += prixUnitaire * quantite;


            // Mise à jour du stock
            ResponseEntity<Void> response = produitClient.mettreAJourStock(produitId,-quantite);
            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new IllegalStateException("Échec de la mise à jour du stock pour le produit " + produitId);
            }
        }

        // Créer un paiement
        Paiement paiement = new Paiement();
        paiement.setMontant(montantTotal);
        paiement.setMoyenPaiement(moyenPaiement);
        paiement.setDatePaiement(new Date());
        paiement.setIdCommande(idCommande);
        paiement.setStatusPaiement("Réussi");

        // Enregistrer le paiement dans la base de données
        Paiement savedPaiement = paiementRepository.save(paiement);

        // Mettre à jour l'état de la commande via une requête REST
        commandeClient.mettreAJourEtatCommande(idCommande, "PAYÉ");

        return savedPaiement;
    }


    public List<Paiement> listerTousLesPaiementts() {
        return paiementRepository.findAll ();
    }

    public Paiement paiementParIdCommande(Long id) {
        return paiementRepository.findByIdCommande(id);
    }
}
