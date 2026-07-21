package com.hopital.models;

public class Infirmier {
    private int id;
    private String nom;
    private String prenom;
    private String service; 
    private String telephone;
    private String email;
    private String motDePasse;

    public Infirmier(int id, String nom, String prenom, String service, String telephone, String email, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.service = service;
        this.telephone = telephone;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // --- Les Getters (Obligatoires pour le tableau !) ---
    public int getIdinf() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getService() { return service; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public String getMotDePasse() {return motDePasse;}
}