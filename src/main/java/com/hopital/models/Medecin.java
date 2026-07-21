package com.hopital.models;

public class Medecin {
    private int id;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private String email;
    private String motDePasse;
    private boolean disponible;

    public Medecin(int id, String nom, String prenom, String specialite, String telephone, String email, String motDePasse, boolean disponible) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.telephone = telephone;
        this.email = email;
        this.motDePasse = motDePasse;
        this.disponible = disponible;
    }

    // Getters (nécessaires pour l'affichage dans le tableau JavaFX)
    public int getIdMedecin() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getSpecialite() { return specialite; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public boolean isDisponible() { return disponible; }
    public String getMotDePasse() {return motDePasse;}
}