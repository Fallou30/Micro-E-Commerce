package com.ecommerce.microstatistic.repository;


public class Client {

    private Long idclient;

    private String nom;
    private String email;

    // Getters et setters
    public Long getIdclient() { return idclient; }
    public void setIdclient(Long idclient) { this.idclient = idclient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
