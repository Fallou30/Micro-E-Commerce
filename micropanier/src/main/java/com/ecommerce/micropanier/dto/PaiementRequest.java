package com.ecommerce.micropanier.dto;

public class PaiementRequest {

    private Long commandeId;
    private String moyen; // Exemple : "carte", "paypal", etc.

    // Constructeurs
    public PaiementRequest() {}

    public PaiementRequest(Long commandeId, String moyen) {
        this.commandeId = commandeId;
        this.moyen = moyen;
    }

    // Getters et Setters
    public Long getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(Long commandeId) {
        this.commandeId = commandeId;
    }

    public String getMoyen() {
        return moyen;
    }

    public void setMoyen(String moyen) {
        this.moyen = moyen;
    }
}
