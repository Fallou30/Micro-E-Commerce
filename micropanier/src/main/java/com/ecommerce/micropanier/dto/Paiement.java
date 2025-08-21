package com.ecommerce.micropanier.dto;

public class Paiement {

    private Long id;              // Identifiant unique du paiement
    private Long commandeId;      // Identifiant de la commande associée au paiement
    private Double montant;       // Montant du paiement
    private String moyen;         // Moyen de paiement (exemple : "carte", "paypal")
    private String statut;        // Statut du paiement (exemple : "en attente", "payé", "échoué")

    // Constructeurs
    public Paiement() {}

    public Paiement(Long id, Long commandeId, Double montant, String moyen, String statut) {
        this.id = id;
        this.commandeId = commandeId;
        this.montant = montant;
        this.moyen = moyen;
        this.statut = statut;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(Long commandeId) {
        this.commandeId = commandeId;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public String getMoyen() {
        return moyen;
    }

    public void setMoyen(String moyen) {
        this.moyen = moyen;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "Paiement{" +
                "id=" + id +
                ", commandeId=" + commandeId +
                ", montant=" + montant +
                ", moyen='" + moyen + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}
