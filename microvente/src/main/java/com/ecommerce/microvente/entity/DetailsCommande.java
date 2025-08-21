package com.ecommerce.microvente.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class DetailsCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long iddetailscommande;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "idcommande")
    private Commande commande;

    // Utilisation d'un champ pour l'ID du produit
    @Column(name = "idproduit")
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


    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }

    public Long getProduitId() { return produitId; }
    public void setProduitId(Long produitId) { this.produitId = produitId; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
}
