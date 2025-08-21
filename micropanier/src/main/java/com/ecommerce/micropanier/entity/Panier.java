package com.ecommerce.micropanier.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Panier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpanier;

    private Long utilisateurId;

    @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<CartItem> items;

    private Double prixTotal;

    public Panier(Long utilisateurId) {
       utilisateurId= null;
    }

    public Panier() {
        this.utilisateurId = null;
    }

    // Getters et Setters

    public Long getIdpanier() {
        return idpanier;
    }

    public void setIdpanier(Long idpanier) {
        this.idpanier = idpanier;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public Double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(Double prixTotal) {
        this.prixTotal = prixTotal;
    }
    public void ajouterItem(CartItem item) {
        this.items.add(item);
        this.prixTotal += item.getPrix() * item.getQuantite(); // Met à jour le prix total
    }
}