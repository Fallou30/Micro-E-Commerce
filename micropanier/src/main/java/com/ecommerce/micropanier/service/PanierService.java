package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.dto.*;
import com.ecommerce.micropanier.entity.CartItem;
import com.ecommerce.micropanier.entity.Panier;
import com.ecommerce.micropanier.repository.CartItemRepository;
import com.ecommerce.micropanier.repository.PanierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PanierService {

    private final PanierRepository panierRepository;
    private final ProduitFeign produitFeign;
    private final CommandeClient commandeClient;
    private final CartItemRepository cartItemRepository;

    @Autowired
    public PanierService(PanierRepository panierRepository, ProduitFeign produitFeign, CommandeClient commandeClient, CartItemRepository cartItemRepository, CartItemRepository cartItemRepository1) {
        this.panierRepository = panierRepository;
        this.produitFeign = produitFeign;
        this.commandeClient = commandeClient;
        this.cartItemRepository = cartItemRepository1;
    }

    // Méthode pour récupérer un utilisateur par son ID via le microservice des clients
    public Client findUtilisateurById(Long utilisateurId) {
        Client client = commandeClient.obtenirClientParId(utilisateurId);
        if (client == null) {
            throw new RuntimeException("Utilisateur non trouvé pour l'ID : " + utilisateurId);
        }
        return client;
    }

    // Ajouter un produit au panier
    public Panier ajouterProduit(CartItemDto cartItemDto) {
        // Récupérer l'utilisateur via le microservice des clients
        Client client = findUtilisateurById(cartItemDto.getUtilisateurId());
        if (client == null) {
            throw new RuntimeException("Client non trouvé");
        }

        // Récupérer ou créer un nouveau panier pour l'utilisateur
        Panier panier = panierRepository.findByUtilisateurId(cartItemDto.getUtilisateurId());


        // Récupérer les informations du produit depuis le microservice Produits
        Produit produit = produitFeign.obtenirProduitParId(cartItemDto.getProduitId());
        if (produit == null) {
            throw new RuntimeException("Produit non trouvé");
        }

        // Créer un nouvel item dans le panier
        CartItem item = new CartItem();
        item.setProduitId(produit.getIdproduit());
        item.setQuantite(cartItemDto.getQuantite());
        item.setPrix(produit.getPrix());

        panier.getItems().add(item);
        return panierRepository.save(panier);
    }

    // Mettre à jour la quantité d'un produit dans le panier
    public Panier mettreAJourProduit(CartItemDto cartItemDto) {
        Panier panier = panierRepository.findByUtilisateurId(cartItemDto.getUtilisateurId());

        // Chercher l'item dans le panier et mettre à jour la quantité
        CartItem item = panier.getItems().stream()
                .filter(i -> i.getProduitId().equals(cartItemDto.getProduitId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Produit non trouvé dans le panier"));

        item.setQuantite(cartItemDto.getQuantite());
        return panierRepository.save(panier);
    }

    public List<Panier> obtenirPaniersUtilisateur(Long utilisateurId) {
        // Logique pour récupérer les paniers d'un utilisateur donné
        return panierRepository.findAllByUtilisateurId(utilisateurId);
    }

    // Ajouter un produit au panier
    public void ajouterAuPanier(Panier panierDto) {
        // Récupérer le panier existant par l'utilisateur
        Panier panier = panierRepository.findByUtilisateurId(panierDto.getUtilisateurId());

        // Si le panier n'existe pas, le créer
        if (panier == null) {
            panier = new Panier(panierDto.getUtilisateurId());
        }

        // Créer et ajouter l'item au panier
        CartItem item = new CartItem();
        item.setProduitId(panierDto.getItems().get(0).getProduitId()); // Mettez ici la logique pour récupérer le bon produit
        item.setQuantite(1); // Définissez la quantité que vous souhaitez ajouter
        item.setPrix(panierDto.getItems().get(0).getPrix()); // Mettez ici la logique pour récupérer le prix correct
        item.setPanier(panier); // N'oubliez pas de lier l'item au panier

        panier.ajouterItem(item); // Ajouter l'item au panier
        panierRepository.save(panier); // Enregistrer le panier
    }
    public Panier ajouterAuPanier(Long utilisateurId, CartItem cartItem) {
        // Récupérer le panier existant de l'utilisateur
        Panier panier = panierRepository.findByUtilisateurId(utilisateurId);

        // Si le panier n'existe pas, le créer
        if (panier == null) {
            panier = new Panier(utilisateurId);
        }

        // Associer l'item au panier
        cartItem.setPanier(panier); // Lier l'item au panier
        panier.ajouterItem(cartItem); // Ajouter l'item au panier

        // Enregistrer le panier mis à jour
        panierRepository.save(panier);

        return panier; // Retourner le panier mis à jour
    }
    // Supprimer un produit du panier
    public void supprimerDuPanier(Long produitId) {
        // Logique pour supprimer un produit du panier

        Long item = cartItemRepository.findByProduitId(produitId);
        Panier panier = panierRepository.findById(item)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé"));

        panier.getItems().remove(item);
        panierRepository.save(panier);
    }
}
