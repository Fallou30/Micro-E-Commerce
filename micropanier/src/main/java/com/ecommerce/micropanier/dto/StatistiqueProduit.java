package com.ecommerce.micropanier.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;


public class StatistiqueProduit {

    private Long id;

    private Long produitId;
    private int quantiteVendue;
    private Date dateStatistique;
    private String nomProduit;

    public StatistiqueProduit(String nomProduit, int quantiteVendue) {
        this.nomProduit = nomProduit;
        this.quantiteVendue = quantiteVendue;
    }

    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProduitId() {
        return produitId;
    }

    public void setProduitId(Long produitId) {
        this.produitId = produitId;
    }

    public int getQuantiteVendue() {
        return quantiteVendue;
    }

    public void setQuantiteVendue(int quantiteVendue) {
        this.quantiteVendue = quantiteVendue;
    }

    public Date getDateStatistique() {
        return dateStatistique;
    }

    public void setDateStatistique(Date dateStatistique) {
        this.dateStatistique = dateStatistique;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }
}
