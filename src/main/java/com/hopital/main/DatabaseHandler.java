package com.hopital.main;


import java.awt.TextField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement; 
import java.sql.SQLException; 
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import com.hopital.models.Medecin; 

public class DatabaseHandler {
    
    private static final String URL = System.getenv("DB_URL") != null ? 
            System.getenv("DB_URL") : "jdbc:postgresql://localhost:5432/Gestion_Hopital";

    private static final String USER = System.getenv("DB_USER") != null ? 
            System.getenv("DB_USER") : "postgres"; 

    private static final String PASSWORD = System.getenv("DB_PASSWORD") != null ? 
            System.getenv("DB_PASSWORD") : ""; 

    // ==========================================
    // MODULE : ADMINISTRATION / EMPLOYÉS GLOBAUX
    // ==========================================

    public static boolean verifierLoginAdmin(String email, String password) {
        String query = "SELECT * FROM administrateurs WHERE email = ? AND mot_de_passe = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace(); 
            return false;
        }
    }

    public static String recupererQuestion(String email) {
        String query = "SELECT question_secrete FROM employes WHERE LOWER(email) = LOWER(?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, email.trim()); 
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String question = rs.getString("question_secrete");
                if (question != null && !question.isEmpty()) {
                    return question;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; 
    }

    public static boolean reinitialiserMotDePasse(String email, String reponse, String nouveauMdp) {
        String query = "UPDATE employes SET mot_de_passe = ? WHERE LOWER(email) = LOWER(?) AND LOWER(reponse_secrete) = LOWER(?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, nouveauMdp);
            pstmt.setString(2, email.trim());
            pstmt.setString(3, reponse.trim()); 
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // ==========================================
    // MODULE : MÉDECINS SPÉCIFIQUES
    // ==========================================

    public static ObservableList<Medecin> getTousLesMedecins() {
        ObservableList<Medecin> liste = FXCollections.observableArrayList();
        String query = "SELECT * FROM medecins ORDER BY nom ASC";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
             
            while (rs.next()) {
            	liste.add(new Medecin(
            		    rs.getInt("id_medecin"), 
            		    rs.getString("nom"), 
            		    rs.getString("prenom"),
            		    rs.getString("specialite"), 
            		    rs.getString("telephone"),
            		    rs.getString("email"), 
            		    rs.getString("mot_de_passe"), 
            		    rs.getBoolean("disponibilite") 
            		));
            }
        } catch (SQLException e) { 
            System.err.println("Erreur SQL lors du chargement des médecins : " + e.getMessage());
            e.printStackTrace(); 
        }
        return liste;
    }

    public static boolean ajouterMedecin(String nom, String prenom, String spec, String tel, String email,String password) {
        String query = "INSERT INTO medecins (nom, prenom, specialite, telephone, email,mot_de_passe) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, spec);
            pstmt.setString(4, tel);
            pstmt.setString(5, email);
            pstmt.setString(6, password);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { 
            System.err.println("Erreur SQL lors de l'ajout d'un médecin : " + e.getMessage());
            e.printStackTrace(); 
            return false; 
        }
    }
    public static boolean modifierMedecin(int id, String nom, String prenom, String spec, String tel, String email, String password) {
        // On vérifie si l'admin a tapé un nouveau mot de passe (s'il n'est pas vide)
        boolean changerMotDePasse = (password != null && !password.trim().isEmpty());
        
        String query;
        if (changerMotDePasse) {
            // Requête AVEC changement de mot de passe
            query = "UPDATE medecins SET nom=?, prenom=?, specialite=?, telephone=?, email=?, mot_de_passe=? WHERE id_medecin=?";
        } else {
            // Requête SANS changement de mot de passe (on garde l'ancien)
            query = "UPDATE medecins SET nom=?, prenom=?, specialite=?, telephone=?, email=? WHERE id_medecin=?";
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            // Les 5 premiers paramètres sont toujours les mêmes
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, spec);
            pstmt.setString(4, tel);
            pstmt.setString(5, email);
            
            // On s'adapte selon la requête choisie
            if (changerMotDePasse) {
                pstmt.setString(6, password);
                pstmt.setInt(7, id);
            } else {
                pstmt.setInt(6, id); // L'ID devient le 6ème paramètre si on n'a pas de mot de passe
            }
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la modification : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    public static boolean supprimerMedecin(int idMedecin) {
        String query = "DELETE FROM medecins WHERE id_medecin = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idMedecin);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

 // ==========================================
    // SECTION : GESTION DES INFIRMIERS
    // ==========================================

    public static javafx.collections.ObservableList<com.hopital.models.Infirmier> getTousLesInfirmiers() {
        javafx.collections.ObservableList<com.hopital.models.Infirmier> liste = javafx.collections.FXCollections.observableArrayList();
        String query = "SELECT * FROM infirmiers";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                liste.add(new com.hopital.models.Infirmier(
                        rs.getInt("id_infirmier"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("service"),
                        rs.getString("telephone"),
                        rs.getString("email"),
                        rs.getString("mot_de_passe") 
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public static boolean ajouterInfirmier(String nom, String prenom, String service, String telephone, String email,String password) {
        String query = "INSERT INTO infirmiers (nom, prenom, service, telephone, email, mot_de_passe) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, service);
            pstmt.setString(4, telephone);
            pstmt.setString(5, email);
            pstmt.setString(6, password);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean supprimerInfirmier(int id) {
        String query = "DELETE FROM infirmiers WHERE id_infirmier = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean modifierInfirmier(int id, String nom, String prenom, String service, String telephone, String email, String password) {
        // On vérifie si un nouveau mot de passe a été saisi
        boolean changerMotDePasse = (password != null && !password.trim().isEmpty());
        
        String query;
        if (changerMotDePasse) {
            // Requête AVEC changement de mot de passe
            query = "UPDATE infirmiers SET nom=?, prenom=?, service=?, telephone=?, email=?, mot_de_passe=? WHERE id_infirmier=?";
        } else {
            // Requête SANS changement de mot de passe
            query = "UPDATE infirmiers SET nom=?, prenom=?, service=?, telephone=?, email=? WHERE id_infirmier=?";
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, service);
            pstmt.setString(4, telephone);
            pstmt.setString(5, email); 
            
            if (changerMotDePasse) {
                pstmt.setString(6, password);
                pstmt.setInt(7, id);
            } else {
                pstmt.setInt(6, id); // L'ID devient le 6ème paramètre
            }
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la modification de l'infirmier : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
 // ==========================================
    // CONNEXION INFIRMIER
    // ==========================================
    public static com.hopital.models.Infirmier verifierLoginInfirmier(String email, String password) {
        String query = "SELECT * FROM infirmiers WHERE email = ? AND mot_de_passe = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new com.hopital.models.Infirmier(
                    rs.getInt("id_infirmier"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("service"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("mot_de_passe")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Si l'email ou le mot de passe est faux
    }
    
 // ==========================================
    // SECTION : GESTION DES PATIENTS
    // ==========================================

    public static javafx.collections.ObservableList<com.hopital.models.Patient> getTousLesPatients() {
        javafx.collections.ObservableList<com.hopital.models.Patient> liste = javafx.collections.FXCollections.observableArrayList();
        String query = "SELECT * FROM patients";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                // Conversion des dates SQL vers Java
                java.sql.Date sqlDate = rs.getDate("date_naissance");
                java.time.LocalDate dateNaissance = (sqlDate != null) ? sqlDate.toLocalDate() : null;
                
                java.sql.Timestamp sqlTimestamp = rs.getTimestamp("date_inscription");
                java.time.LocalDateTime dateInscription = (sqlTimestamp != null) ? sqlTimestamp.toLocalDateTime() : null;

                String email = rs.getString("email");

                liste.add(new com.hopital.models.Patient(
                        rs.getInt("id_patient"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        dateNaissance,
                        rs.getString("sexe"),
                        rs.getString("groupe_sanguin"),
                        rs.getString("telephone"),
                        rs.getString("adresse"),
                        dateInscription,
                        email ,
                        rs.getString("mot_de_passe")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public static boolean ajouterPatient(String nom, String prenom, java.time.LocalDate dateNaissance, String sexe, String groupeSanguin, String telephone, String adresse,String email,String password) {

        String query = "INSERT INTO patients (nom, prenom, date_naissance, sexe, groupe_sanguin, telephone, adresse, email,mot_de_passe) VALUES (?, ?, ?, ?, ?, ?, ?,?,?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setDate(3, dateNaissance != null ? java.sql.Date.valueOf(dateNaissance) : null);
            pstmt.setString(4, sexe);
            pstmt.setString(5, groupeSanguin);
            pstmt.setString(6, telephone);
            pstmt.setString(7, adresse);
            pstmt.setString(8, email);
            pstmt.setString(9, password);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

 // ==========================================
    // MISE À JOUR : MODIFIER UN PATIENT
    // ==========================================
    public static boolean modifierPatient(int id, String nom, String prenom, java.time.LocalDate dateNaissance, String sexe, String groupeSanguin, String telephone, String adresse, String email, String password) {

        String query = "UPDATE patients SET nom=?, prenom=?, date_naissance=?, sexe=?, groupe_sanguin=?, telephone=?, adresse=?, email=? ,mot_de_passe=? WHERE id_patient=?";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setDate(3, dateNaissance != null ? java.sql.Date.valueOf(dateNaissance) : null);
            pstmt.setString(4, sexe);
            pstmt.setString(5, groupeSanguin);
            pstmt.setString(6, telephone);
            pstmt.setString(7, adresse);
            pstmt.setString(8, email);
            pstmt.setString(9, password);
            pstmt.setInt(10, id);
            
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean supprimerPatient(int id) {
        String query = "DELETE FROM patients WHERE id_patient = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
 // ==========================================
    // MODULE RENDEZ-VOUS
    // ==========================================
    public static boolean ajouterRendezVous(int idPatient, int idMedecin, java.time.LocalDateTime dateHeure, String motif, java.util.List<com.hopital.models.Infirmier> infirmiers) {
        String queryRdv = "INSERT INTO rendez_vous (id_patient, id_medecin, date_heure, motif) VALUES (?, ?, ?, ?)";
        String queryInfirmiers = "INSERT INTO rdv_infirmiers (id_rdv, id_infirmier) VALUES (?, ?)";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            
            try (PreparedStatement pstmtRdv = conn.prepareStatement(queryRdv, new String[] {"id_rdv"})) {
                pstmtRdv.setInt(1, idPatient);
                pstmtRdv.setInt(2, idMedecin);
                pstmtRdv.setTimestamp(3, java.sql.Timestamp.valueOf(dateHeure));
                pstmtRdv.setString(4, motif);
                pstmtRdv.executeUpdate();
                
                ResultSet rs = pstmtRdv.getGeneratedKeys();
                if (rs.next()) {
                    int idNouveauRdv = rs.getInt(1);
                    
                    try (PreparedStatement pstmtInf = conn.prepareStatement(queryInfirmiers)) {
                        for (com.hopital.models.Infirmier inf : infirmiers) {
                            pstmtInf.setInt(1, idNouveauRdv);
                            pstmtInf.setInt(2, inf.getIdinf()); 
                            pstmtInf.executeUpdate();
                        }
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public static javafx.collections.ObservableList<com.hopital.models.RendezVous> getTousLesRendezVous() {
        javafx.collections.ObservableList<com.hopital.models.RendezVous> liste = javafx.collections.FXCollections.observableArrayList();
        
        String query = "SELECT r.id_rdv, r.id_patient, r.id_medecin, r.date_heure, r.motif, r.statut, " +
                       "p.nom AS nom_patient, p.prenom AS prenom_patient, " +
                       "m.nom AS nom_medecin, m.prenom AS prenom_medecin, " +
                       "STRING_AGG(i.nom || ' ' || i.prenom, ', ') AS equipe_infirmiere " +
                       "FROM rendez_vous r " +
                       "JOIN patients p ON r.id_patient = p.id_patient " +
                       "JOIN medecins m ON r.id_medecin = m.id_medecin " +
                       "LEFT JOIN rdv_infirmiers ri ON r.id_rdv = ri.id_rdv " +
                       "LEFT JOIN infirmiers i ON ri.id_infirmier = i.id_infirmier " +
                       "GROUP BY r.id_rdv, p.id_patient, m.id_medecin " +
                       "ORDER BY r.date_heure DESC";

        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(query)) {
             
            while (rs.next()) {
                String nomPatient = rs.getString("nom_patient") + " " + rs.getString("prenom_patient");
                String nomMedecin = "Dr. " + rs.getString("nom_medecin") + " " + rs.getString("prenom_medecin");
                
                String equipe = rs.getString("equipe_infirmiere");
                if (equipe == null) equipe = "Aucun infirmier"; 

                java.sql.Timestamp sqlTimestamp = rs.getTimestamp("date_heure");
                java.time.LocalDateTime dateHeure = (sqlTimestamp != null) ? sqlTimestamp.toLocalDateTime() : null;

                liste.add(new com.hopital.models.RendezVous(
                        rs.getInt("id_rdv"), rs.getInt("id_patient"), rs.getInt("id_medecin"),
                        dateHeure, rs.getString("motif"), rs.getString("statut"),
                        nomPatient, nomMedecin, equipe 
                ));
            }
        } catch (java.sql.SQLException e) { e.printStackTrace(); }
        return liste;
    }
    
    public static boolean supprimerRendezVous(int id) {
        String query = "DELETE FROM rendez_vous WHERE id_rdv = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
 // ==========================================
    // MODULE RENDEZ-VOUS : MODIFICATION
    // ==========================================
    
    public static java.util.List<Integer> getIdInfirmiersPourRdv(int idRdv) {
        java.util.List<Integer> ids = new java.util.ArrayList<>();
        String query = "SELECT id_infirmier FROM rdv_infirmiers WHERE id_rdv = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idRdv);
            java.sql.ResultSet rs = pstmt.executeQuery();
            while (rs.next()) ids.add(rs.getInt("id_infirmier"));
        } catch (java.sql.SQLException e) { e.printStackTrace(); }
        return ids;
    }

    public static boolean modifierRendezVous(int idRdv, int idPatient, int idMedecin, java.time.LocalDateTime dateHeure, String motif, java.util.List<com.hopital.models.Infirmier> infirmiers) {
        String updateRdv = "UPDATE rendez_vous SET id_patient=?, id_medecin=?, date_heure=?, motif=? WHERE id_rdv=?";
        String deleteInf = "DELETE FROM rdv_infirmiers WHERE id_rdv=?";
        String insertInf = "INSERT INTO rdv_infirmiers (id_rdv, id_infirmier) VALUES (?, ?)";

        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(updateRdv)) {
                pstmt.setInt(1, idPatient);
                pstmt.setInt(2, idMedecin);
                pstmt.setTimestamp(3, java.sql.Timestamp.valueOf(dateHeure));
                pstmt.setString(4, motif);
                pstmt.setInt(5, idRdv);
                pstmt.executeUpdate();
            }

            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(deleteInf)) {
                pstmt.setInt(1, idRdv);
                pstmt.executeUpdate();
            }
            
            try (java.sql.PreparedStatement pstmt = conn.prepareStatement(insertInf)) {
                for (com.hopital.models.Infirmier inf : infirmiers) {
                    pstmt.setInt(1, idRdv);
                    pstmt.setInt(2, inf.getIdinf()); 
                    pstmt.executeUpdate();
                }
            }
            return true;
        } catch (java.sql.SQLException e) { 
            e.printStackTrace(); 
            return false; 
        }
    }
    
    public static javafx.collections.ObservableList<com.hopital.models.Administrateur> getTousLesAdministrateurs() {
        javafx.collections.ObservableList<com.hopital.models.Administrateur> liste = javafx.collections.FXCollections.observableArrayList();
        String requete = "SELECT id_admin, nom, prenom, email FROM administrateurs";
        
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(requete)) {
            
            while (rs.next()) {
                liste.add(new com.hopital.models.Administrateur(
                    rs.getInt("id_admin"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email")
                ));
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur SQL lors de la récupération des administrateurs : " + e.getMessage());
        }
        return liste;
    }
    public static boolean ajouterAdministrateur(String nom, String prenom, String email, String motDePasse) {
        String requete = "INSERT INTO administrateurs (nom, prenom, email, mot_de_passe) VALUES (?, ?, ?, ?)";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(requete)) {
            
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, email);
            pstmt.setString(4, motDePasse); // Dans un vrai projet fini, on hacherait ce mot de passe ici (ex: SHA-256) !
            
            int lignesAffectees = pstmt.executeUpdate();
            return lignesAffectees > 0;
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur SQL (Ajout Admin) : " + e.getMessage());
            return false;
        }
    }
 // --- MODIFIER UN ADMIN ---
    public static boolean modifierAdministrateur(int id, String nom, String prenom, String email) {
        String requete = "UPDATE administrateurs SET nom = ?, prenom = ?, email = ? WHERE id_admin = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(requete)) {
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setString(3, email);
            pstmt.setInt(4, id);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur Modification Admin : " + e.getMessage());
            return false;
        }
    }

    // --- SUPPRIMER UN ADMIN ---
    public static boolean supprimerAdministrateur(int id) {
        String requete = "DELETE FROM administrateurs WHERE id_admin = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(requete)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur Suppression Admin : " + e.getMessage());
            return false;
        }
    }
 // --- MÉTHODES POUR LES STATISTIQUES DU TABLEAU DE BORD ---
    public static int compterPatients() {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM patients")) {
            if (rs.next()) return rs.getInt("total");
        } catch (java.sql.SQLException e) { System.out.println("Erreur comptage patients: " + e.getMessage()); }
        return 0;
    }

    public static int compterMedecins() {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM medecins")) {
            if (rs.next()) return rs.getInt("total");
        } catch (java.sql.SQLException e) { System.out.println("Erreur comptage medecins: " + e.getMessage()); }
        return 0;
    }

    public static int compterInfirmiers() {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM infirmiers")) {
            if (rs.next()) return rs.getInt("total");
        } catch (java.sql.SQLException e) { System.out.println("Erreur comptage infirmiers: " + e.getMessage()); }
        return 0;
    }

    public static int compterRendezVous() {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM rendez_vous")) {
            if (rs.next()) return rs.getInt("total");
        } catch (java.sql.SQLException e) { System.out.println("Erreur comptage rdv: " + e.getMessage()); }
        return 0;
    }
 // --- VÉRIFICATION DE LA CONNEXION MÉDECIN ---
    // Retourne l'ID du médecin si succès, ou -1 si échec
    public static int verifierLoginMedecin(String email, String password) {
        // On demande bien id_medecin !
        String sql = "SELECT id_medecin FROM medecins WHERE email = ? AND mot_de_passe = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_medecin"); // On renvoie bien id_medecin !
                }
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur de connexion médecin : " + e.getMessage());
        }
        return -1; 
    }
    
 // ==========================================
    // MODULE MÉDECIN : RÉCUPÉRER SES PROPRES PATIENTS
    // ==========================================
    public static ObservableList<com.hopital.models.RendezVous> getPatientsPlanifiesDuMedecin(int idMedecin) {
        ObservableList<com.hopital.models.RendezVous> liste = FXCollections.observableArrayList();
        
        String query = "SELECT r.id_rdv, r.id_patient, r.id_medecin, r.date_heure, r.motif, r.statut, " +
                       "p.nom AS nom_patient, p.prenom AS prenom_patient, " +
                       "STRING_AGG(i.nom || ' ' || i.prenom, ', ') AS equipe_infirmiere " +
                       "FROM rendez_vous r " +
                       "JOIN patients p ON r.id_patient = p.id_patient " +
                       "LEFT JOIN rdv_infirmiers ri ON r.id_rdv = ri.id_rdv " +
                       "LEFT JOIN infirmiers i ON ri.id_infirmier = i.id_infirmier " +
                       "WHERE r.id_medecin = ? AND (r.statut = 'Planifié' OR r.statut IS NULL) " +
                       "GROUP BY r.id_rdv, p.id_patient " +
                       "ORDER BY r.date_heure ASC";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idMedecin);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String nomComplet = rs.getString("nom_patient") + " " + rs.getString("prenom_patient");
                String equipe = rs.getString("equipe_infirmiere");
                if (equipe == null) equipe = "Aucun infirmier";

                liste.add(new com.hopital.models.RendezVous(
                    rs.getInt("id_rdv"), rs.getInt("id_patient"), rs.getInt("id_medecin"),
                    rs.getTimestamp("date_heure").toLocalDateTime(), 
                    rs.getString("motif"), rs.getString("statut"),
                    nomComplet, "", equipe
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }
   
    // 2. NOUVELLE MÉTHODE : Récupérer les dossiers "Terminés"
    public static javafx.collections.ObservableList<com.hopital.models.Patient> getDossiersTerminesDuMedecin(int idMedecin) {
        javafx.collections.ObservableList<com.hopital.models.Patient> liste = javafx.collections.FXCollections.observableArrayList();
        
     // On accepte 'Terminé' ou 'terminé'
        String query = "SELECT DISTINCT p.* FROM patients p " +
                       "JOIN rendez_vous r ON p.id_patient = r.id_patient " +
                       "WHERE r.id_medecin = ? AND LOWER(r.statut) = 'terminé' " +
                       "ORDER BY p.nom ASC";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idMedecin);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                java.sql.Date sqlDate = rs.getDate("date_naissance");
                java.sql.Timestamp sqlTimestamp = rs.getTimestamp("date_inscription");
                liste.add(new com.hopital.models.Patient(
                        rs.getInt("id_patient"), rs.getString("nom"), rs.getString("prenom"),
                        (sqlDate != null) ? sqlDate.toLocalDate() : null, rs.getString("sexe"), rs.getString("groupe_sanguin"),
                        rs.getString("telephone"), rs.getString("adresse"),
                        (sqlTimestamp != null) ? sqlTimestamp.toLocalDateTime() : null, rs.getString("email"), rs.getString("mot_de_passe")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 3. NOUVELLE MÉTHODE : Changer le statut du rendez-vous
    public static boolean validerDossierMedical(int idPatient, int idMedecin) {
        // CORRECTION ICI : On transforme 'Planifié' en 'Terminé'
        String query = "UPDATE rendez_vous SET statut = 'Terminé' WHERE id_patient = ? AND id_medecin = ? AND (statut IS NULL OR statut = 'Planifié')";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idPatient);
            pstmt.setInt(2, idMedecin);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public static com.hopital.models.Patient getPatientParId(int idPatientCherche) {
        // On cherche le patient qui correspond à cet ID
        for (com.hopital.models.Patient p : getTousLesPatients()) {
            if (p.getIdPatient() == idPatientCherche) {
                return p;
            }
        }
        return null;
    }
    public static boolean validerDossierMedical(int idPatient, int idMedecin, String obs, String diag, String pres) {
        String insertDossier = "INSERT INTO dossiers_medicaux (id_patient, id_medecin, observations, diagnostic, prescription) VALUES (?, ?, ?, ?, ?)";
        String updateRdv = "UPDATE rendez_vous SET statut = 'Terminé' WHERE id_patient = ? AND id_medecin = ? AND statut = 'Planifié'";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            
            // 1. On sauvegarde le texte écrit par le médecin
            try (PreparedStatement pstmt1 = conn.prepareStatement(insertDossier)) {
                pstmt1.setInt(1, idPatient);
                pstmt1.setInt(2, idMedecin);
                pstmt1.setString(3, obs);
                pstmt1.setString(4, diag);
                pstmt1.setString(5, pres);
                pstmt1.executeUpdate();
            }
            
            // 2. On clôture le rendez-vous (le patient quitte la file d'attente)
            try (PreparedStatement pstmt2 = conn.prepareStatement(updateRdv)) {
                pstmt2.setInt(1, idPatient);
                pstmt2.setInt(2, idMedecin);
                pstmt2.executeUpdate();
            }
            
            return true;
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la validation du dossier : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
 // ==========================================
    // RÉCUPÉRER UN DOSSIER MÉDICAL ARCHIVÉ
    // ==========================================
    public static String[] getDossierArchive(int idPatient, int idMedecin) {
        // On cherche le dernier dossier créé pour ce patient par ce médecin
        String query = "SELECT observations, diagnostic, prescription, date_creation " +
                       "FROM dossiers_medicaux " +
                       "WHERE id_patient = ? AND id_medecin = ? " +
                       "ORDER BY date_creation DESC LIMIT 1";
                       
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            pstmt.setInt(2, idMedecin);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                // On retourne un tableau contenant les 3 textes + la date
                return new String[] {
                    rs.getString("observations"),
                    rs.getString("diagnostic"),
                    rs.getString("prescription"),
                    rs.getTimestamp("date_creation").toString()
                };
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Aucun dossier trouvé
    }
 // ==========================================
    // STATISTIQUE : NOMBRE D'INFIRMIERS DU JOUR
    // ==========================================
    public static int compterInfirmiersPourMedecin(int idMedecin) {
        // On compte les infirmiers UNIQUES (DISTINCT) assignés aux rdv planifiés de ce médecin
        String query = "SELECT COUNT(DISTINCT ri.id_infirmier) AS total " +
                       "FROM rendez_vous r " +
                       "JOIN rdv_infirmiers ri ON r.id_rdv = ri.id_rdv " +
                       "WHERE r.id_medecin = ? AND (r.statut = 'Planifié' OR r.statut IS NULL)";
                       
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idMedecin);
            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Erreur comptage infirmiers équipe : " + e.getMessage());
        }
        return 0;
    }
    
 // ==========================================
    // HISTORIQUE COMPLET D'UN PATIENT
    // ==========================================
    public static java.util.List<String[]> getHistoriquePatient(int idPatient) {
        java.util.List<String[]> historique = new java.util.ArrayList<>();
        
        // On cherche tous les dossiers de CE patient, triés du plus récent au plus ancien
        String query = "SELECT observations, diagnostic, prescription, date_creation " +
                       "FROM dossiers_medicaux " +
                       "WHERE id_patient = ? " +
                       "ORDER BY date_creation DESC";
                       
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                historique.add(new String[] {
                    rs.getString("observations"),
                    rs.getString("diagnostic"),
                    rs.getString("prescription"),
                    rs.getTimestamp("date_creation").toString()
                });
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return historique;
    }
    
 // ==========================================
    // MODULE : DÉLÉGATION INFIRMIÈRE
    // ==========================================
    
    // 1. Récupérer les infirmiers assignés à un rendez-vous précis
    public static javafx.collections.ObservableList<com.hopital.models.Infirmier> getInfirmiersDuRdv(int idRdv) {
        javafx.collections.ObservableList<com.hopital.models.Infirmier> liste = javafx.collections.FXCollections.observableArrayList();
        String query = "SELECT i.* FROM infirmiers i " +
                       "JOIN rdv_infirmiers ri ON i.id_infirmier = ri.id_infirmier " +
                       "WHERE ri.id_rdv = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idRdv);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                liste.add(new com.hopital.models.Infirmier(
                    rs.getInt("id_infirmier"), rs.getString("nom"), rs.getString("prenom"),
                    rs.getString("service"), rs.getString("telephone"), rs.getString("email"), ""
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 2. Enregistrer une nouvelle tâche
    public static boolean ajouterTacheInfirmiere(int idRdv, int idInfirmier, String description) {
        String query = "INSERT INTO taches_infirmieres (id_rdv, id_infirmier, description) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idRdv);
            pstmt.setInt(2, idInfirmier);
            pstmt.setString(3, description);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
 // ==========================================
    // RÉCUPÉRER LES TÂCHES ARCHIVÉES
    // ==========================================
    public static java.util.List<String[]> getTachesDossierArchive(int idPatient, int idMedecin) {
        java.util.List<String[]> taches = new java.util.ArrayList<>();
        
        // On cherche les tâches liées aux rendez-vous de ce patient avec ce médecin
        String query = "SELECT t.description, t.statut, i.nom, i.prenom " +
                       "FROM taches_infirmieres t " +
                       "JOIN rendez_vous r ON t.id_rdv = r.id_rdv " +
                       "JOIN infirmiers i ON t.id_infirmier = i.id_infirmier " +
                       "WHERE r.id_patient = ? AND r.id_medecin = ? " +
                       "ORDER BY t.date_assignation DESC";
                       
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            pstmt.setInt(2, idMedecin);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                taches.add(new String[] {
                    rs.getString("description"),
                    rs.getString("statut"),
                    rs.getString("nom") + " " + rs.getString("prenom")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return taches;
    }
    
 // ==========================================
    // RÉCUPÉRER LES CONSTANTES VITALES
    // ==========================================
    public static String[] getConstantesVitales(int idRdv) {
        String query = "SELECT poids, temperature, tension, rythme_cardiaque FROM constantes_vitales WHERE id_rdv = ? ORDER BY date_mesure DESC LIMIT 1";
        
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idRdv);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new String[] {
                    rs.getString("poids"),
                    rs.getString("temperature"),
                    rs.getString("tension"),
                    rs.getString("rythme_cardiaque")
                };
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
 // ==========================================
    // ESPACE INFIRMIER : CONSTANTES VITALES
    // ==========================================

    // 1. Récupérer les rendez-vous d'un infirmier spécifique
 // 1. Récupérer TOUS les rendez-vous en attente pour la salle de triage
    public static javafx.collections.ObservableList<com.hopital.models.RendezVous> getRdvPourInfirmier(int idInfirmier) {
        javafx.collections.ObservableList<com.hopital.models.RendezVous> liste = javafx.collections.FXCollections.observableArrayList();
        
        // On a enlevé la restriction : on prend TOUS les patients qui sont 'Planifié'
        String query = "SELECT r.*, p.nom, p.prenom FROM rendez_vous r " +
                       "JOIN patients p ON r.id_patient = p.id_patient " +
                       "WHERE r.statut = 'Planifié' OR r.statut IS NULL " +
                       "ORDER BY r.date_heure ASC";

        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            // Plus besoin de pstmt.setInt(1, idInfirmier) car on affiche la file d'attente globale
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                String nomComplet = rs.getString("nom") + " " + rs.getString("prenom");
                liste.add(new com.hopital.models.RendezVous(
                    rs.getInt("id_rdv"), rs.getInt("id_patient"), rs.getInt("id_medecin"),
                    rs.getTimestamp("date_heure") != null ? rs.getTimestamp("date_heure").toLocalDateTime() : null, 
                    rs.getString("motif"), rs.getString("statut"),
                    nomComplet, "", "" 
                ));
            }
        } catch (java.sql.SQLException e) { 
            e.printStackTrace(); 
        }
        return liste;
    }
    // 2. Sauvegarder les constantes dans la base de données
    public static boolean enregistrerConstantes(int idRdv, String poids, String temp, String tension, String rythme) {
        // On va faire deux choses : insérer les constantes ET mettre à jour le statut du RDV
        String sqlConstantes = "INSERT INTO constantes_vitales (id_rdv, poids, temperature, tension, rythme_cardiaque) VALUES (?, ?, ?, ?, ?)";
        String sqlUpdateStatut = "UPDATE rendez_vous SET statut = 'Prêt' WHERE id_rdv = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            conn.setAutoCommit(false); // On commence une transaction

            try (PreparedStatement pstmt1 = conn.prepareStatement(sqlConstantes);
                 PreparedStatement pstmt2 = conn.prepareStatement(sqlUpdateStatut)) {
                
                // 1. Insertion des constantes
                pstmt1.setInt(1, idRdv);
                pstmt1.setString(2, poids);
                pstmt1.setString(3, temp);
                pstmt1.setString(4, tension);
                pstmt1.setString(5, rythme);
                pstmt1.executeUpdate();

                // 2. Mise à jour du statut
                pstmt2.setInt(1, idRdv);
                pstmt2.executeUpdate();

                conn.commit(); // On valide les deux changements
                return true;
            } catch (SQLException e) {
                conn.rollback(); // En cas d'erreur, on annule tout
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
 // ==========================================
    // ESPACE INFIRMIER : GESTION DES TÂCHES
    // ==========================================

    // 1. Récupérer la liste des tâches d'un infirmier (avec le nom du patient)
 // ==========================================
    // ESPACE INFIRMIER : GESTION DES TÂCHES ET HISTORIQUE
    // ==========================================

    // 1. Tâches À FAIRE (On exclut celles qui sont terminées et on récupère id_rdv)
    public static javafx.collections.ObservableList<String[]> getTachesPourInfirmier(int idInfirmier) {
        javafx.collections.ObservableList<String[]> liste = javafx.collections.FXCollections.observableArrayList();
        String query = "SELECT t.id_tache, t.id_rdv, t.description, t.statut, t.date_assignation, p.nom, p.prenom " +
                       "FROM taches_infirmieres t " +
                       "JOIN rendez_vous r ON t.id_rdv = r.id_rdv " +
                       "JOIN patients p ON r.id_patient = p.id_patient " +
                       "WHERE t.id_infirmier = ? AND t.statut != 'Terminé' " +
                       "ORDER BY t.date_assignation DESC";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idInfirmier);
            java.sql.ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                liste.add(new String[] {
                    String.valueOf(rs.getInt("id_tache")), // 0
                    rs.getString("nom") + " " + rs.getString("prenom"), // 1
                    rs.getString("description"), // 2
                    rs.getString("statut"), // 3
                    rs.getTimestamp("date_assignation").toString(), // 4
                    String.valueOf(rs.getInt("id_rdv")) // 5 : TRÈS IMPORTANT POUR RETROUVER LES CONSTANTES
                });
            }
        } catch (java.sql.SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 2. Historique des tâches (Uniquement les "Terminé")
    public static javafx.collections.ObservableList<String[]> getHistoriqueTachesInfirmier(int idInfirmier) {
        javafx.collections.ObservableList<String[]> liste = javafx.collections.FXCollections.observableArrayList();
        String query = "SELECT t.id_tache, t.id_rdv, t.description, t.statut, t.date_assignation, p.nom, p.prenom " +
                       "FROM taches_infirmieres t " +
                       "JOIN rendez_vous r ON t.id_rdv = r.id_rdv " +
                       "JOIN patients p ON r.id_patient = p.id_patient " +
                       "WHERE t.id_infirmier = ? AND t.statut = 'Terminé' " +
                       "ORDER BY t.date_assignation DESC";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idInfirmier);
            java.sql.ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                liste.add(new String[] {
                    String.valueOf(rs.getInt("id_tache")), rs.getString("nom") + " " + rs.getString("prenom"), 
                    rs.getString("description"), rs.getString("statut"), rs.getTimestamp("date_assignation").toString(), String.valueOf(rs.getInt("id_rdv"))
                });
            }
        } catch (java.sql.SQLException e) { e.printStackTrace(); }
        return liste;
    }

    // 3. Modifier les constantes
    public static boolean modifierConstantes(int idRdv, String poids, String temp, String tension, String rythme) {
        String query = "UPDATE constantes_vitales SET poids=?, temperature=?, tension=?, rythme_cardiaque=? WHERE id_rdv=?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, poids); pstmt.setString(2, temp); pstmt.setString(3, tension); pstmt.setString(4, rythme); pstmt.setInt(5, idRdv);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) { return false; }
    }

    // 4. Supprimer les constantes
    public static boolean supprimerConstantes(int idRdv) {
        String query = "DELETE FROM constantes_vitales WHERE id_rdv=?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idRdv);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) { return false; }
    }

    // 2. Marquer une tâche comme terminée
    public static boolean validerTache(int idTache) {
        String query = "UPDATE taches_infirmieres SET statut = 'Terminé' WHERE id_tache = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idTache);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
 // 5. Sauvegarder (Insérer ou Mettre à jour) les constantes
    public static boolean sauvegarderConstantes(int idRdv, String poids, String temp, String tension, String rythme) {
        boolean existe = false;
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement("SELECT COUNT(*) FROM constantes_vitales WHERE id_rdv = ?")) {
            pstmt.setInt(1, idRdv);
            java.sql.ResultSet rs = pstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) existe = true;
        } catch (java.sql.SQLException e) { e.printStackTrace(); }

        if (existe) {
            return modifierConstantes(idRdv, poids, temp, tension, rythme);
        } else {
            String insert = "INSERT INTO constantes_vitales (id_rdv, poids, temperature, tension, rythme_cardiaque) VALUES (?, ?, ?, ?, ?)";
            try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
                 java.sql.PreparedStatement pstmt = conn.prepareStatement(insert)) {
                pstmt.setInt(1, idRdv); pstmt.setString(2, poids); pstmt.setString(3, temp);
                pstmt.setString(4, tension); pstmt.setString(5, rythme);
                return pstmt.executeUpdate() > 0;
            } catch (java.sql.SQLException e) { e.printStackTrace(); return false; }
        }
    }

    // 6. Supprimer définitivement une tâche de la base
    public static boolean supprimerTache(int idTache) {
        String query = "DELETE FROM taches_infirmieres WHERE id_tache = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, idTache);
            return pstmt.executeUpdate() > 0;
        } catch (java.sql.SQLException e) { return false; }
    }
    
    // ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
 // ==========================================
    // CONNEXION : PATIENT
    // ==========================================
    public static com.hopital.models.Patient verifierLoginPatient(String email, String password) {
        String query = "SELECT * FROM patients WHERE email = ? AND mot_de_passe = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new com.hopital.models.Patient(
                    rs.getInt("id_patient"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null,
                    rs.getString("sexe"),
                    rs.getString("groupe_sanguin"),
                    rs.getString("telephone"),
                    rs.getString("adresse"),
                    rs.getTimestamp("date_inscription") != null ? rs.getTimestamp("date_inscription").toLocalDateTime() : null,
                    rs.getString("email"),
                    rs.getString("mot_de_passe")
                );
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null; // Retourne null si les identifiants sont faux
    }
    
 // ==========================================
    // RÉCUPÉRER LES RENDEZ-VOUS D'UN PATIENT
    // ==========================================
    public static javafx.collections.ObservableList<String[]> getHistoriqueRdvPatient(int idPatient) {
        javafx.collections.ObservableList<String[]> liste = javafx.collections.FXCollections.observableArrayList();
        // On récupère la date, le motif et le statut du RDV
        String query = "SELECT date_heure, motif, statut FROM rendez_vous WHERE id_patient = ? ORDER BY date_heure DESC";
        
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                String date = rs.getTimestamp("date_heure").toString();
                // On coupe les millisecondes de la date pour que ce soit plus joli (ex: 2026-05-14 10:00)
                if (date.endsWith(".0")) date = date.substring(0, date.length() - 5);
                
                String motif = rs.getString("motif");
                String statut = rs.getString("statut");
                
                liste.add(new String[]{date, motif, statut});
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    
 // ==========================================
    // RÉCUPÉRER LES DERNIÈRES CONSTANTES DU PATIENT
    // ==========================================
    public static String[] getDernieresConstantesPatient(int idPatient) {
        // On fait une jointure (JOIN) entre constantes et rendez_vous pour trouver les constantes de CE patient
        // On trie par date décroissante (DESC) et on prend juste la première (LIMIT 1)
        String query = "SELECT c.poids, c.temperature, c.tension, c.rythme_cardiaque " +
                       "FROM constantes_vitales c " +
                       "JOIN rendez_vous r ON c.id_rdv = r.id_rdv " +
                       "WHERE r.id_patient = ? " +
                       "ORDER BY r.date_heure DESC LIMIT 1";
        
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new String[]{
                    rs.getString("poids"), 
                    rs.getString("temperature"), 
                    rs.getString("tension"), 
                    rs.getString("rythme_cardiaque")
                };
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null; // Si le patient n'a encore aucune constante enregistrée
    }
    
 // ==========================================
    // RÉCUPÉRER UN PATIENT PAR SON ID
    // ==========================================
    public static com.hopital.models.Patient getPatientById(int idPatient) {
        String query = "SELECT * FROM patients WHERE id_patient = ?";
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, idPatient);
            java.sql.ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new com.hopital.models.Patient(
                    rs.getInt("id_patient"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null,
                    rs.getString("sexe"),
                    rs.getString("groupe_sanguin"),
                    rs.getString("telephone"),
                    rs.getString("adresse"),
                    null, // date_inscription (pas besoin ici)
                    rs.getString("email"),
                    ""
                );
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }    
}
