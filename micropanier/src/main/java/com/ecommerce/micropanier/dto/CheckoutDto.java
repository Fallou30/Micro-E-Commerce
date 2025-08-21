package com.ecommerce.micropanier.dto;

import java.util.List;

public class CheckoutDto {

    private Long utilisateurId;
    private List<CartItemDto> items;  // Liste des articles dans le panier
    private String adresseLivraison;
    private String modePaiement;

    // Constructeurs
    public CheckoutDto() {}

    public CheckoutDto(Long utilisateurId, List<CartItemDto> items, String adresseLivraison, String modePaiement) {
        this.utilisateurId = utilisateurId;
        this.items = items;
        this.adresseLivraison = adresseLivraison;
        this.modePaiement = modePaiement;
    }

    // Getters et Setters
    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }

    public String getAdresseLivraison() {
        return adresseLivraison;
    }

    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public void setModePaiement(String modePaiement) {
        this.modePaiement = modePaiement;
    }
}
