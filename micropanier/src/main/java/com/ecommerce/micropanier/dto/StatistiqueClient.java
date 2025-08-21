package com.ecommerce.micropanier.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;


public class StatistiqueClient {

    private Long id;
    private String nomClient;
    private Long idclient;
    private double totalDepenses;
    private Date dateStatistique;

    public StatistiqueClient(String nomClient, int totalDepenses) {
        this.nomClient = nomClient;
        this.totalDepenses = totalDepenses;
    }

    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdclient() {
        return idclient;
    }

    public void setIdclient(Long idclient) {
        this.idclient = idclient;
    }

    public double getTotalDepenses() {
        return totalDepenses;
    }

    public void setTotalDepenses(double totalDepenses) {
        this.totalDepenses = totalDepenses;
    }

    public Date getDateStatistique() {
        return dateStatistique;
    }

    public void setDateStatistique(Date dateStatistique) {
        this.dateStatistique = dateStatistique;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }
}