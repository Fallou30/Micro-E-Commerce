package com.ecommerce.micropanier.dto;

public class EtatCommandeRequest {

    private Long commandeId;
    private String etat; // Exemple : "payé", "en attente", "expédié", etc.

    // Constructeurs
    public EtatCommandeRequest() {}

    public EtatCommandeRequest(Long commandeId, String etat) {
        this.commandeId = commandeId;
        this.etat = etat;
    }

    // Getters et Setters
    public Long getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(Long commandeId) {
        this.commandeId = commandeId;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }
}
