package com.ecommerce.microstatistic.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class StatistiqueVente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double montantTotalVentes;
    private int produitsVendusTotal;
    private Date dateStatistique;

    // Getters et setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getMontantTotalVentes() {
        return montantTotalVentes;
    }

    public void setMontantTotalVentes(double montantTotalVentes) {
        this.montantTotalVentes = montantTotalVentes;
    }

    public int getProduitsVendusTotal() {
        return produitsVendusTotal;
    }

    public void setProduitsVendusTotal(int produitsVendusTotal) {
        this.produitsVendusTotal = produitsVendusTotal;
    }

    public Date getDateStatistique() {
        return dateStatistique;
    }

    public void setDateStatistique(Date dateStatistique) {
        this.dateStatistique = dateStatistique;
    }
}