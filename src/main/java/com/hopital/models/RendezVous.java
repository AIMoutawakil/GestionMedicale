package com.hopital.models;

import java.time.LocalDateTime;

public class RendezVous {
    private int idRdv;
    private int idPatient;
    private int idMedecin;
    private LocalDateTime dateHeure;
    private String motif;
    private String statut;
    
    private String nomCompletPatient;
    private String nomCompletMedecin;
    private String equipeInfirmiere; // <-- NOUVEAU !

    public RendezVous(int idRdv, int idPatient, int idMedecin, LocalDateTime dateHeure, 
                      String motif, String statut, String nomCompletPatient, String nomCompletMedecin, String equipeInfirmiere) {
        this.idRdv = idRdv;
        this.idPatient = idPatient;
        this.idMedecin = idMedecin;
        this.dateHeure = dateHeure;
        this.motif = motif;
        this.statut = statut;
        this.nomCompletPatient = nomCompletPatient;
        this.nomCompletMedecin = nomCompletMedecin;
        this.equipeInfirmiere = equipeInfirmiere; // <-- NOUVEAU !
    }

    public int getIdRdv() { return idRdv; }
    public int getIdPatient() { return idPatient; }
    public int getIdMedecin() { return idMedecin; }
    public LocalDateTime getDateHeure() { return dateHeure; }
    public String getMotif() { return motif; }
    public String getStatut() { return statut; }
    public String getNomCompletPatient() { return nomCompletPatient; }
    public String getNomCompletMedecin() { return nomCompletMedecin; }
    public String getEquipeInfirmiere() { return equipeInfirmiere; } // <-- NOUVEAU !
    
    public void setStatut(String statut) { this.statut = statut; }
}