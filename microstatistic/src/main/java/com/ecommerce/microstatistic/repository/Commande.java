package com.ecommerce.microstatistic.repository;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Commande {

    private Long idcommande;


    private Client client;

    private Date dateCommande;
    private String etat;
    private List <CommandeDetails> detailscommandes;
    public Commande() {
        // Si nécessaire, vous pouvez initialiser la liste ici aussi
        this.detailscommandes = new ArrayList<> ();
    }
    // Getters et setters...


    public Long getIdcommande() {
        return idcommande;
    }

    public void setIdcommande(Long idcommande) {
        this.idcommande = idcommande;
    }



    public String getEtat() {
        return etat;
    }


    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public Date getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(Date dateCommande) {
        this.dateCommande = dateCommande;
    }

    public List<CommandeDetails> getDetailscommandes() {
        return detailscommandes;
    }

    public void setDetailscommandes(List<CommandeDetails> detailscommandes) {
        this.detailscommandes = detailscommandes;
    }
}

