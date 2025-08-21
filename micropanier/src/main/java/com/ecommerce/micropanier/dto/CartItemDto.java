package com.ecommerce.micropanier.dto;

public class CartItemDto {

    private Long utilisateurId;
    private Long produitId;
    private Integer quantite;
    private Double prix;

    // Constructeurs
    public CartItemDto() {}

    public CartItemDto(Long utilisateurId, Long produitId, Integer quantite, Double prix) {
        this.utilisateurId = utilisateurId;
        this.produitId = produitId;
        this.quantite = quantite;
        this.prix = prix;
    }

    // Getters et Setters
    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getProduitId() {
        return produitId;
    }

    public void setProduitId(Long produitId) {
        this.produitId = produitId;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }
}
