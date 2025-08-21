package com.ecommerce.microvente.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idcommande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idclient")
    private Client client;

    private Date dateCommande;
    private String etat;

    @JsonManagedReference
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DetailsCommande> detailsCommandeList;

    public Commande() {
        this.detailsCommandeList = new ArrayList<>();
    }

    // Getters et setters...

    public Long getIdcommande() {
        return idcommande;
    }

    public void setIdcommande(Long idcommande) {
        this.idcommande = idcommande;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getEtat() {
        return etat;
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

    public List<DetailsCommande> getDetailsCommandeList() {
        return detailsCommandeList;
    }

    public void setDetailsCommandeList(List<DetailsCommande> detailsCommandeList) {
        this.detailsCommandeList = detailsCommandeList;
    }

    public void addDetailsCommande(DetailsCommande detailsCommande) {
        detailsCommandeList.add(detailsCommande);
        detailsCommande.setCommande(this); // Associe le détail à la commande
    }

    public void removeDetailsCommande(DetailsCommande detailsCommande) {
        detailsCommandeList.remove(detailsCommande);
        detailsCommande.setCommande(null);
    }
}
