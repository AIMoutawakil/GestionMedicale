package com.hopital.models;

public class Administrateur {
    private int idAdmin;
    private String nom;
    private String prenom;
    private String email;

    // Constructeur
    public Administrateur(int idAdmin, String nom, String prenom, String email) {
        this.idAdmin = idAdmin;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // Getters
    public int getIdAdmin() { return idAdmin; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
}