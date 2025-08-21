package com.ecommerce.microstatistic.repository;
public class Produit {
    private Long idproduit;
    private String nom;
    private double prix;
    private int quantite;

    // Getters et setters




    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix; }

    public Long getIdproduit() {
        return idproduit;
    }

    public void setIdproduit(Long idproduit) {
        this.idproduit = idproduit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public void setPrix(double prix) { this.prix = prix; }
}
