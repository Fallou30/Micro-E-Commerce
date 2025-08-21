package com.ecommerce.microstatistic.service;

import com.ecommerce.microstatistic.entity.StatistiqueClient;
import com.ecommerce.microstatistic.entity.StatistiqueProduit;
import com.ecommerce.microstatistic.entity.StatistiqueVente;
import com.ecommerce.microstatistic.repository.*;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatistiqueService {

    private final ProduitClient produitClient;
    private final CommandeClient commandeClient;

    public StatistiqueService(ProduitClient produitClient, CommandeClient commandeClient) {
        this.produitClient = produitClient;
        this.commandeClient = commandeClient;
    }

    /**
     * Calcule le montant total des ventes à partir des commandes payées.
     */
    public StatistiqueVente calculerMontantTotalVentes() {
        List<Commande> commandes = obtenirCommandesPayees();

        // Calculer le montant total des ventes
        double montantTotal = commandes.stream()
                .flatMap(commande -> commandeClient.obtenirDetailsCommandes(commande.getIdcommande()).stream())
                .mapToDouble(details -> details.getPrix() * details.getQuantite())
                .sum();

        // Calculer le total des produits vendus
        long totalProduitsVendus = commandes.stream()
                .flatMap(commande -> commandeClient.obtenirDetailsCommandes(commande.getIdcommande()).stream())
                .mapToLong(CommandeDetails::getQuantite)
                .sum();

        // Retourner les statistiques de ventes
        StatistiqueVente statistiqueVente = new StatistiqueVente();
        statistiqueVente.setMontantTotalVentes(montantTotal);
        statistiqueVente.setProduitsVendusTotal((int) totalProduitsVendus);  // Mise à jour du total des produits vendus
        statistiqueVente.setDateStatistique(new Date());

        return statistiqueVente;
    }

    /**
     * Calcule les produits les plus vendus en fonction des quantités commandées.
     */
    public List<StatistiqueProduit> calculerProduitsLesPlusVendus() {
        List<Commande> commandes = commandeClient.obtenirListeCommandes();

        Map<Long, Integer> produitsQuantites = new HashMap<>();

        // Accumuler les quantités vendues par produit
        commandes.forEach(commande -> commandeClient.obtenirDetailsCommandes(commande.getIdcommande())
                .forEach(details -> produitsQuantites.merge(details.getProduitId(), details.getQuantite(), Integer::sum))
        );

        // Transformer en statistiques de produits
        return produitsQuantites.entrySet().stream()
                .map(entry -> {
                    StatistiqueProduit statistiqueProduit = new StatistiqueProduit();
                    statistiqueProduit.setProduitId(entry.getKey());
                    statistiqueProduit.setNomProduit(obtenirNomProduit(entry.getKey()));
                    statistiqueProduit.setQuantiteVendue(entry.getValue());
                    statistiqueProduit.setDateStatistique(new Date());
                    return statistiqueProduit;
                }).collect(Collectors.toList());
    }

    /**
     * Calcule les clients ayant dépensé le plus.
     */
    public List<StatistiqueClient> calculerMeilleursClients() {
        List<Commande> commandes = obtenirCommandesPayees(); // Obtenir toutes les commandes payées
        Map<Long, Client> clientsMap = new HashMap<>(); // Stocker les clients récupérés
        Map<Long, Double> depensesClients = new HashMap<>(); // Stocker les dépenses par client

        // Pour chaque commande payée
        commandes.forEach(commande -> {
            Client client = commande.getClient(); // On récupère le client directement depuis la commande, s'il existe

            // Si le client est null, on le récupère via l'ID de la commande
            if (client == null) {
                client = commandeClient.obtenirClientParId(commande.getIdcommande()); // Appel avec l'ID de commande
            }

            // Vérification si le client a bien été récupéré
            if (client != null && client.getEmail() != null) {
                clientsMap.put(client.getIdclient(), client); // On stocke le client

                // Récupérer les détails de commande via l'ID de commande
                List<CommandeDetails> detailsCommandes = commandeClient.obtenirDetailsCommandes(commande.getIdcommande());

                // Calculer le montant total de la commande
                if (detailsCommandes != null && !detailsCommandes.isEmpty()) {
                    double montantTotal = detailsCommandes.stream()
                            .mapToDouble(detail -> detail.getPrix() * detail.getQuantite())
                            .sum();
                    // Ajouter les dépenses du client
                    depensesClients.merge(client.getIdclient(), montantTotal, Double::sum);
                } else {
                    System.out.println("Pas de détails de commande pour la commande : " + commande.getIdcommande());
                }
            } else {
                System.out.println("Client non trouvé pour la commande : " + commande.getIdcommande());
            }
        });

        // Générer la liste des statistiques des clients
        return depensesClients.entrySet().stream()
                .map(entry -> {
                    StatistiqueClient statistiqueClient = new StatistiqueClient();
                    statistiqueClient.setIdclient (entry.getKey());

                    // Utiliser le client récupéré
                    Client client = clientsMap.get(entry.getKey());
                    if (client != null) {
                        statistiqueClient.setNomClient(client.getEmail());
                    } else {
                        statistiqueClient.setNomClient("Client inconnu");
                    }

                    statistiqueClient.setTotalDepenses(entry.getValue()); // Définir le montant total des dépenses
                    statistiqueClient.setDateStatistique(new Date()); // Définir la date
                    return statistiqueClient;
                }).collect(Collectors.toList());
    }


    /**
     * Méthode privée pour obtenir le nom d'un produit via le microservice des produits.
     */
    private String obtenirNomProduit(Long id) {
        try {
            return produitClient.obtenirProduitParId(id).getNom();
        } catch (Exception e) {
            // Gestion d'erreur en cas de problème avec l'appel au microservice
            return "Produit inconnu";
        }
    }

    /**
     * Méthode privée pour obtenir l'email d'un client via le microservice des commandes.
     */
//    private String obtenirNomClient(Long id) {
//        try {
//            return commandeClient.obtenirClientParSonId(id).getEmail ();
//        } catch (Exception e) {
//            // Gestion d'erreur en cas de problème avec l'appel au microservice
//            return "Client inconnu";
//        }
//    }

    /**
     * Récupère toutes les commandes payées.
     */
    public List<Commande> obtenirCommandesPayees() {
        return commandeClient.obtenirListeCommandes().stream()
                .filter(commande -> "PAYÉ".equals(commande.getEtat()))
                .toList();
    }

    /**
     * Récupère toutes les commandes en attente.
     */
    public List<Commande> obtenirCommandesEnAttente() {
        return commandeClient.obtenirListeCommandes().stream()
                .filter(commande -> "EN ATTENTE".equals(commande.getEtat()))
                .toList();
    }
}
