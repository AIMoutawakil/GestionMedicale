package com.hopital.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Patient {
    
    private int idPatient;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String sexe;
    private String groupeSanguin;
    private String telephone;
    private String adresse;
    private LocalDateTime dateInscription;
    private String email;
    private String motDePasse;

    public Patient() {
    }

    public Patient(int idPatient, String nom, String prenom, LocalDate dateNaissance, String sexe, 
                   String groupeSanguin, String telephone, String adresse, LocalDateTime dateInscription, String email, String motDePasse) {
        this.idPatient = idPatient;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.groupeSanguin = groupeSanguin;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateInscription = dateInscription;
        this.email = email;
        this.motDePasse = motDePasse;
    }
    
    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getSexe() { return sexe; }
    public void setSexe(String sexe) { this.sexe = sexe; }

    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) { this.groupeSanguin = groupeSanguin; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }
    
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    
    public String getMotDePasse() {return motDePasse;}

	@Override
    public String toString() {
        return nom + " " + prenom + " (ID: " + idPatient + ")";
    }
}