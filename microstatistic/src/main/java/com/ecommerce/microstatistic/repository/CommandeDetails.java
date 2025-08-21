package com.ecommerce.microstatistic.repository;


public class CommandeDetails {
    private Long iddetailscommande;
    private Long produitId;
    private int quantite;
    private double prix;


    // Getters et setters
    public Long getIddetailscommande() {
        return iddetailscommande;
    }

    public void setIddetailscommande(Long iddetailscommande) {
        this.iddetailscommande = iddetailscommande;
    }

    public Long getProduitId() {
        return produitId;
    }

    public void setProduitId(Long produitId) {
        this.produitId = produitId;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}
