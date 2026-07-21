package com.hopital.main;

import javafx.animation.ScaleTransition;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import javafx.geometry.Insets;

import java.time.LocalDateTime;

import com.hopital.models.Medecin;
import com.hopital.models.Patient;

import javafx.scene.control.TableView;

public class MainApp extends Application {

    private Scene sceneSplash;
    private Scene sceneRoles;
    private Scene sceneLoginAdmin;
    private Scene sceneDashboardAdmin;
    private Scene sceneLoginMedecin;
    private Scene sceneDashboardMedecin;
    private Scene sceneLoginInfirmier;
    private javafx.scene.layout.BorderPane rootDashboardMedecin;
    private int idMedecinConnecte = -1;
    private int idInfirmierConnecte = -1;
    private int idPatientConnecte = -1;
    private javafx.scene.Scene sceneLoginPatient;
    private javafx.scene.layout.BorderPane rootDashboardPatient;
    // --- LES VARIABLES GLOBALES SONT LÀ ---
    private javafx.scene.layout.BorderPane rootDashboard;
    private javafx.scene.layout.BorderPane rootDashboardInfirmier;
    private VBox contenuCentral; 

    @Override
    public void start(Stage primaryStage) {
        creerPageSplash(primaryStage);
        creerPageRoles(primaryStage);
        creerPageLoginAdmin(primaryStage);
        creerPageDashboardAdmin(primaryStage);

        primaryStage.setTitle("Hôpital Moutawakil");
        primaryStage.setScene(sceneSplash);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    // ==========================================
    // PAGE 1 : L'ACCUEIL (SPLASH SCREEN)
    // ==========================================
    private void creerPageSplash(Stage primaryStage) {
        Image imageFond = new Image(getClass().getResourceAsStream("/images/background_hopital.png"));
        ImageView bgView = new ImageView(imageFond);
        bgView.fitWidthProperty().bind(primaryStage.widthProperty());
        bgView.fitHeightProperty().bind(primaryStage.heightProperty());

        Image iconImage = new Image(getClass().getResourceAsStream("/images/healthcare.png"));
        ImageView iconView = new ImageView(iconImage);
        iconView.setFitWidth(25); iconView.setFitHeight(25);

        Button btnBienvenue = new Button("Bienvenue", iconView);
        btnBienvenue.getStyleClass().add("btn-premium"); 

        ScaleTransition scaleIn = new ScaleTransition(Duration.millis(200), btnBienvenue);
        scaleIn.setToX(1.05); scaleIn.setToY(1.05);
        ScaleTransition scaleOut = new ScaleTransition(Duration.millis(200), btnBienvenue);
        scaleOut.setToX(1.0); scaleOut.setToY(1.0);

        btnBienvenue.setOnMouseEntered(e -> scaleIn.playFromStart());
        btnBienvenue.setOnMouseExited(e -> scaleOut.playFromStart());

        btnBienvenue.setOnAction(e -> {
            primaryStage.setScene(sceneRoles);
        });

        StackPane root = new StackPane();
        root.getChildren().addAll(bgView, btnBienvenue);
        StackPane.setAlignment(btnBienvenue, Pos.BOTTOM_CENTER);
        StackPane.setMargin(btnBienvenue, new javafx.geometry.Insets(0, 0, 50, 0));

        sceneSplash = new Scene(root, 800, 600);
        sceneSplash.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm());
    }

    // ==========================================
    // PAGE 2 : LE CHOIX DU RÔLE
    // ==========================================
    private void creerPageRoles(Stage primaryStage) {
        Image imageFond = new Image(getClass().getResourceAsStream("/images/background_hopital2.png"));
        ImageView bgView = new ImageView(imageFond);
        bgView.fitWidthProperty().bind(primaryStage.widthProperty());
        bgView.fitHeightProperty().bind(primaryStage.heightProperty());
        bgView.setOpacity(0.3);

        ImageView logoView = new ImageView(new Image(getClass().getResourceAsStream("/images/logo_hopital.png")));
        logoView.setFitWidth(250); 
        logoView.setPreserveRatio(true);

        Label lblBienvenue = new Label("Bienvenue");
        lblBienvenue.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #12B1D1; -fx-font-style: italic;");

        Label lblEspace = new Label("Veuillez choisir votre espace.");
        lblEspace.setStyle("-fx-font-size: 30px; -fx-font-weight: 300; -fx-text-fill: #555555; -fx-font-style: italic;");

        javafx.scene.layout.Pane masquePane = new javafx.scene.layout.Pane(lblEspace);
        javafx.scene.shape.Rectangle masque = new javafx.scene.shape.Rectangle(0, 60); 
        masquePane.setClip(masque);

        HBox boxTitreAnimer = new HBox(10, lblBienvenue, masquePane);
        boxTitreAnimer.setAlignment(Pos.CENTER_LEFT);

        HBox boxHeader = new HBox(40); 
        boxHeader.setAlignment(Pos.CENTER);
        boxHeader.setPadding(new javafx.geometry.Insets(30, 0, 0, 0)); 
        boxHeader.getChildren().addAll(logoView, boxTitreAnimer);

        javafx.animation.Timeline timeline = new javafx.animation.Timeline();
        timeline.setCycleCount(javafx.animation.Timeline.INDEFINITE);
        javafx.util.Duration duree = javafx.util.Duration.seconds(7);

        timeline.getKeyFrames().addAll(
            new javafx.animation.KeyFrame(javafx.util.Duration.ZERO,
                new javafx.animation.KeyValue(lblBienvenue.opacityProperty(), 0),
                new javafx.animation.KeyValue(masque.widthProperty(), 0),
                new javafx.animation.KeyValue(lblEspace.translateXProperty(), -500),
                new javafx.animation.KeyValue(masquePane.opacityProperty(), 0)
            ),
            new javafx.animation.KeyFrame(duree.multiply(0.2),
                new javafx.animation.KeyValue(lblBienvenue.opacityProperty(), 1),
                new javafx.animation.KeyValue(masque.widthProperty(), 0),
                new javafx.animation.KeyValue(lblEspace.translateXProperty(), -500),
                new javafx.animation.KeyValue(masquePane.opacityProperty(), 1)
            ),
            new javafx.animation.KeyFrame(duree.multiply(0.3),
                new javafx.animation.KeyValue(masque.widthProperty(), 450)
            ),
            new javafx.animation.KeyFrame(duree.multiply(0.35),
                new javafx.animation.KeyValue(lblEspace.translateXProperty(), 0)
            ),
            new javafx.animation.KeyFrame(duree.multiply(0.8),
                new javafx.animation.KeyValue(lblBienvenue.opacityProperty(), 1),
                new javafx.animation.KeyValue(masquePane.opacityProperty(), 1)
            ),
            new javafx.animation.KeyFrame(duree,
                new javafx.animation.KeyValue(lblBienvenue.opacityProperty(), 0),
                new javafx.animation.KeyValue(masquePane.opacityProperty(), 0),
                new javafx.animation.KeyValue(masque.widthProperty(), 450),
                new javafx.animation.KeyValue(lblEspace.translateXProperty(), 0)
            )
        );
        timeline.play();

        int tailleIcone = 50;
        
        Button btnPatient = new Button("Espace Patient", new ImageView(new Image(getClass().getResourceAsStream("/images/patient.png"), tailleIcone, tailleIcone, true, true)));
        btnPatient.getStyleClass().add("carte-role");
        btnPatient.setPrefWidth(280);

        Button btnMedecin = new Button("Espace Médecin", new ImageView(new Image(getClass().getResourceAsStream("/images/medecin.png"), tailleIcone, tailleIcone, true, true)));
        btnMedecin.getStyleClass().add("carte-role");
        btnMedecin.setPrefWidth(280);

        Button btnInfirmier = new Button("Infirmier", new ImageView(new Image(getClass().getResourceAsStream("/images/infirmier.png"), tailleIcone, tailleIcone, true, true)));
        btnInfirmier.getStyleClass().add("carte-role");
        btnInfirmier.setPrefWidth(280);

        Button btnAdmin = new Button("Administrateur", new ImageView(new Image(getClass().getResourceAsStream("/images/homme-daffaire.png"), tailleIcone, tailleIcone, true, true)));
        btnAdmin.getStyleClass().add("carte-role");
        btnAdmin.setPrefWidth(280);

        HBox ligne1 = new HBox(30, btnPatient, btnMedecin);
        ligne1.setAlignment(Pos.CENTER);
        
        HBox ligne2 = new HBox(30, btnInfirmier, btnAdmin);
        ligne2.setAlignment(Pos.CENTER);

        VBox grilleBoutons = new VBox(30, ligne1, ligne2);
        grilleBoutons.setAlignment(Pos.CENTER);

        VBox contenuPrincipal = new VBox();
        contenuPrincipal.setSpacing(100); 
        contenuPrincipal.setAlignment(Pos.TOP_CENTER);
        contenuPrincipal.getChildren().addAll(boxHeader, grilleBoutons);
        
        btnAdmin.setOnAction(e -> {
            primaryStage.setScene(sceneLoginAdmin);
        });

        btnMedecin.setOnAction(e -> {
            creerPageLoginMedecin(primaryStage); 
            primaryStage.setScene(sceneLoginMedecin); 
        });
        
        btnInfirmier.setOnAction(e -> {
            creerPageLoginInfirmier(primaryStage); 
            primaryStage.setScene(sceneLoginInfirmier); 
        });
        
        btnPatient.setOnAction(e -> {
            creerPageLoginPatient(primaryStage); 
            primaryStage.setScene(sceneLoginPatient); 
        });
        StackPane rootRoles = new StackPane();
        rootRoles.getChildren().addAll(bgView, contenuPrincipal);

        sceneRoles = new Scene(rootRoles, 1000, 700); 
        sceneRoles.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm());
        primaryStage.setScene(sceneRoles);
    }

    // ==========================================
    // PAGE DE CONNEXION ADMIN 
    // ==========================================
    private void creerPageLoginAdmin(Stage primaryStage) {
        Image imageFond = new Image(getClass().getResourceAsStream("/images/background_hopital2.png"));
        ImageView bgView = new ImageView(imageFond);
        bgView.fitWidthProperty().bind(primaryStage.widthProperty());
        bgView.fitHeightProperty().bind(primaryStage.heightProperty());
        bgView.setOpacity(0.5);

        VBox form = new VBox(15); 
        form.setAlignment(Pos.CENTER);
        form.setMaxWidth(350); 
        form.setMaxHeight(javafx.scene.layout.Region.USE_PREF_SIZE);
        form.getStyleClass().add("login-container"); 

        Label lblHeading = new Label("Connexion");
        lblHeading.getStyleClass().add("login-heading");

        javafx.scene.control.TextField txtEmail = new javafx.scene.control.TextField();
        txtEmail.setPromptText("E-mail");
        txtEmail.setPrefHeight(45);
        txtEmail.getStyleClass().add("login-input");

        javafx.scene.control.PasswordField txtPass = new javafx.scene.control.PasswordField();
        txtPass.setPromptText("Mot de passe");
        txtPass.setPrefHeight(45);
        txtPass.getStyleClass().add("login-input");

        Label lblForgot = new Label("Mot de passe oublié ?");
        lblForgot.getStyleClass().add("login-forgot");
        HBox boxForgot = new HBox(lblForgot);
        boxForgot.setAlignment(Pos.CENTER_LEFT);
        boxForgot.setPadding(new javafx.geometry.Insets(0, 0, 0, 10)); 
        
        lblForgot.setOnMouseClicked(e -> {
            javafx.scene.control.TextInputDialog dialogEmail = new javafx.scene.control.TextInputDialog();
            dialogEmail.setTitle("Mot de passe oublié");
            dialogEmail.setHeaderText("Récupération de votre compte");
            dialogEmail.setContentText("Veuillez entrer votre adresse e-mail :");

            dialogEmail.showAndWait().ifPresent(emailTape -> {
                String question = DatabaseHandler.recupererQuestion(emailTape);
                
                if (question != null) {
                    javafx.scene.control.TextInputDialog dialogReponse = new javafx.scene.control.TextInputDialog();
                    dialogReponse.setTitle("Question de sécurité");
                    dialogReponse.setHeaderText("Veuillez répondre à votre question secrète :");
                    dialogReponse.setContentText(question); 

                    dialogReponse.showAndWait().ifPresent(reponseTapee -> {
                        javafx.scene.control.TextInputDialog dialogNouveauPass = new javafx.scene.control.TextInputDialog();
                        dialogNouveauPass.setTitle("Nouveau mot de passe");
                        dialogNouveauPass.setHeaderText("Réinitialisation autorisée !");
                        dialogNouveauPass.setContentText("Tapez votre nouveau mot de passe :");
                        
                        dialogNouveauPass.showAndWait().ifPresent(nouveauPass -> {
                            boolean succes = DatabaseHandler.reinitialiserMotDePasse(emailTape, reponseTapee, nouveauPass);
                            
                            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(succes ? javafx.scene.control.Alert.AlertType.INFORMATION : javafx.scene.control.Alert.AlertType.ERROR);
                            alert.setTitle("Résultat");
                            alert.setHeaderText(null);
                            alert.setContentText(succes ? "Mot de passe modifié avec succès !" : "Échec : La réponse secrète est incorrecte.");
                            alert.showAndWait();
                        });
                    });
                } else {
                    javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                    alert.setTitle("Erreur");
                    alert.setHeaderText(null);
                    alert.setContentText("Cet e-mail est introuvable dans notre système.");
                    alert.showAndWait();
                }
            });
        });

        Button btnConnecter = new Button("Se connecter");
        btnConnecter.getStyleClass().add("login-btn-submit");
        btnConnecter.setMaxWidth(Double.MAX_VALUE); 

        Label lblOr = new Label("Ou retour à l'accueil"); 
        lblOr.getStyleClass().add("login-or-text");

        Button btnRetour = new Button("← Retour");
        btnRetour.getStyleClass().add("login-btn-retour");

        btnConnecter.setOnAction(e -> {
            String emailSaisi = txtEmail.getText();
            String passSaisi = txtPass.getText();

            boolean estValide = DatabaseHandler.verifierLoginAdmin(emailSaisi, passSaisi);

            if (estValide) {
                System.out.println("Succès ! Connexion autorisée.");
                primaryStage.setScene(sceneDashboardAdmin);
            } else {
                System.out.println("Échec : Email ou mot de passe incorrect.");
                txtEmail.setStyle("-fx-border-color: red;");
                txtPass.setStyle("-fx-border-color: red;");
            }
        });

        btnRetour.setOnAction(e -> {
            primaryStage.setScene(sceneRoles); 
        });

        form.getChildren().addAll(lblHeading, txtEmail, txtPass, boxForgot, btnConnecter, lblOr, btnRetour);

        StackPane rootLogin = new StackPane();
        rootLogin.getChildren().addAll(bgView, form);

        sceneLoginAdmin = new Scene(rootLogin);
        sceneLoginAdmin.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm());
    }

    // ==========================================
    // PAGE 3 : LE TABLEAU DE BORD ADMINISTRATEUR
    // ==========================================
    private void creerPageDashboardAdmin(Stage primaryStage) {
        rootDashboard = new javafx.scene.layout.BorderPane();
        
        // ==========================================
        // 1. LE MENU LATÉRAL (SIDEBAR) & LOGO
        // ==========================================
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new javafx.geometry.Insets(20));
        sidebar.setPrefWidth(230);
        
        // Image de fond de la sidebar
        sidebar.setStyle(
            "-fx-background-image: url('/images/side_barre.png'); " +
            "-fx-background-size: cover; " +
            "-fx-background-position: center center;"
        );

        // Logo
        ImageView logoSidebar = new ImageView(new Image(getClass().getResourceAsStream("/images/logo_hopital.png")));
        logoSidebar.setFitWidth(180);
        logoSidebar.setPreserveRatio(true);

        HBox conteneurLogo = new HBox(logoSidebar);
        conteneurLogo.setAlignment(Pos.CENTER);
        conteneurLogo.setPadding(new javafx.geometry.Insets(10, 0, 20, 0)); 
        
        // ==========================================
        // 2. LES BOUTONS DE NAVIGATION
        // ==========================================
        Button btnMenuAccueil = new Button("📊 Tableau de bord");
        btnMenuAccueil.setMaxWidth(Double.MAX_VALUE);
        btnMenuAccueil.getStyleClass().setAll("btn-menu-orange");

        Button btnMenuMedecins = new Button("👨‍⚕️ Médecins");
        btnMenuMedecins.setMaxWidth(Double.MAX_VALUE);
        btnMenuMedecins.getStyleClass().setAll("btn-menu-bleu");

        Button btnMenuInfirmiers = new Button("💉 Infirmiers");
        btnMenuInfirmiers.setMaxWidth(Double.MAX_VALUE);
        btnMenuInfirmiers.getStyleClass().setAll("btn-menu-jaune");

        Button btnMenuPatients = new Button("🤒 Patients");
        btnMenuPatients.setMaxWidth(Double.MAX_VALUE);
        btnMenuPatients.getStyleClass().setAll("btn-menu-vert");

        Button btnMenuAdministration = new Button("📅 Rendez-vous"); 
        btnMenuAdministration.setMaxWidth(Double.MAX_VALUE);
        btnMenuAdministration.getStyleClass().setAll("btn-menu-gris");
        
        Button btnAdmin = new Button("⚙️ Admines"); 
        btnAdmin.setMaxWidth(Double.MAX_VALUE); 
        btnAdmin.getStyleClass().add("btn-menu-violet");

        // ==========================================
        // 3. BOUTON DÉCONNEXION & ANIMATIONS
        // ==========================================
        HBox btnMenuDeconnexion = new HBox();
        btnMenuDeconnexion.setPrefHeight(50);
        btnMenuDeconnexion.setMaxWidth(Double.MAX_VALUE);
        btnMenuDeconnexion.setStyle("-fx-background-color: #e62222; -fx-background-radius: 5px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 3, 0, 1, 1);");
        btnMenuDeconnexion.setAlignment(Pos.CENTER_LEFT);
        
        Label textDeco = new Label("Déconnexion");
        textDeco.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
        textDeco.setPadding(new javafx.geometry.Insets(0, 0, 0, 35)); 

        javafx.scene.layout.Region ressortDeco = new javafx.scene.layout.Region();
        HBox.setHgrow(ressortDeco, javafx.scene.layout.Priority.ALWAYS);

        StackPane iconBox = new StackPane();
        iconBox.setPrefWidth(50); 
        iconBox.setStyle("-fx-border-width: 0 0 0 1px; -fx-border-color: #c41b1b;"); 
        
        Label iconDeco = new Label("🚪"); 
        iconDeco.setStyle("-fx-font-size: 18px;");
        iconBox.getChildren().add(iconDeco);

        btnMenuDeconnexion.getChildren().addAll(textDeco, ressortDeco, iconBox);
        
        // Animations
        btnMenuDeconnexion.setOnMouseEntered(e -> {
            btnMenuDeconnexion.setStyle("-fx-background-color: #ff3636; -fx-background-radius: 5px; -fx-cursor: hand;");
            textDeco.setOpacity(0); 
            iconBox.setStyle("-fx-border-width: 0;"); 
            javafx.animation.TranslateTransition glissade = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(200), iconBox);
            glissade.setToX(-110); 
            glissade.play();
        });

        btnMenuDeconnexion.setOnMouseExited(e -> {
            btnMenuDeconnexion.setStyle("-fx-background-color: #e62222; -fx-background-radius: 5px; -fx-cursor: hand;");
            textDeco.setOpacity(1); 
            iconBox.setStyle("-fx-border-width: 0 0 0 1px; -fx-border-color: #c41b1b;"); 
            javafx.animation.TranslateTransition glissade = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(200), iconBox);
            glissade.setToX(0); 
            glissade.play();
        });

        // Espace vide pour pousser le bouton en bas
        javafx.scene.layout.Region espaceVide = new javafx.scene.layout.Region();
        VBox.setVgrow(espaceVide, javafx.scene.layout.Priority.ALWAYS);

        sidebar.getChildren().addAll(
            conteneurLogo, 
            btnMenuAccueil, btnMenuMedecins, btnMenuInfirmiers, btnMenuPatients, btnMenuAdministration, btnAdmin, 
            espaceVide, 
            btnMenuDeconnexion
        );
        
        // ==========================================
        // 4. ZONE CENTRALE (IMAGE DE FOND INITIALE)
        // ==========================================
        javafx.scene.layout.StackPane zoneInitiale = new javafx.scene.layout.StackPane();
        
        zoneInitiale.setStyle(
            "-fx-background-image: url('/images/background_hopital.png'); " +
            "-fx-background-size: 100% 100%; " + 
            "-fx-background-repeat: no-repeat;"
        );

        // ==========================================
        // 5. ACTIONS DU MENU (NAVIGATION)
        // ==========================================
        btnMenuAccueil.setOnAction(e -> rootDashboard.setCenter(creerVueAccueil()));
        btnMenuMedecins.setOnAction(e -> rootDashboard.setCenter(creerVueMedecins()));
        btnMenuInfirmiers.setOnAction(e -> rootDashboard.setCenter(creerVueInfirmiers()));
        btnMenuPatients.setOnAction(e -> rootDashboard.setCenter(creerVuePatients()));
        btnMenuAdministration.setOnAction(e -> rootDashboard.setCenter(creerVueRendezVous())); 
        btnAdmin.setOnAction(e -> rootDashboard.setCenter(creerVueAdministrateurs()));

        // Logique de déconnexion corrigée
        btnMenuDeconnexion.setOnMouseClicked(e -> {
            // On appelle directement la méthode pour changer de page
            creerPageRoles(primaryStage); 
        });

        // ==========================================
        // 6. ASSEMBLAGE FINAL DU BORDERPANE
        // ==========================================
        rootDashboard.setLeft(sidebar);
        rootDashboard.setCenter(zoneInitiale);

        sceneDashboardAdmin = new Scene(rootDashboard, 1000, 700);
        try {
            sceneDashboardAdmin.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm());
        } catch (Exception ex) {
            System.out.println("Erreur chargement CSS : " + ex.getMessage());
        }
    }
    
    private VBox creerVueMedecins() {
        VBox vue = new VBox(20);
        vue.setPadding(new javafx.geometry.Insets(40));
        vue.setStyle("-fx-background-image: url('/images/background_bleu.png'); -fx-background-size: cover;");
        Button btnRetour = creerBoutonRetour();
        Label lblTitre = new Label("Gestion des Médecins");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #12B1D1;");

        // ==========================================
        // 1. BARRE D'OUTILS ET BOUTONS
        // ==========================================
        HBox barreOutils = new HBox(15);
        barreOutils.setAlignment(Pos.CENTER_LEFT);

        TextField txtRecherche = new TextField();
        txtRecherche.setPromptText("🔍 Rechercher un médecin...");
        txtRecherche.setPrefWidth(250);
        txtRecherche.getStyleClass().add("search-input-neon");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn-action-custom", "btn-modifier-outline");

        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn-action-custom", "btn-supprimer-outline");

        Button btnAjouter = new Button("+ Ajouter");
        btnAjouter.getStyleClass().addAll("btn-action-custom", "btn-ajouter-outline");

        barreOutils.getChildren().addAll(btnRetour, txtRecherche, spacer, btnModifier, btnSupprimer, btnAjouter);

     // ==========================================
        // 2. CRÉATION DU TABLEAU ET DES COLONNES
        // ==========================================
        TableView<Medecin> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Medecin, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        TableColumn<Medecin, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        TableColumn<Medecin, String> colSpec = new TableColumn<>("Spécialité");
        colSpec.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("specialite"));

        TableColumn<Medecin, String> colTel = new TableColumn<>("Téléphone");
        colTel.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telephone"));

        TableColumn<Medecin, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        // Ta nouvelle colonne Mot de passe
        TableColumn<Medecin, String> colPassword = new TableColumn<>("Mot de Passe");
        colPassword.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motDePasse"));
        
        // On ajoute TOUTES les colonnes en une seule ligne dans "table" !
        table.getColumns().addAll(colNom, colPrenom, colSpec, colTel, colEmail, colPassword);

        // ==========================================
        // 3. CHARGEMENT DES DONNÉES ET RECHERCHE
        // ==========================================
        ObservableList<Medecin> listeMedecins = DatabaseHandler.getTousLesMedecins();
        
        // C'EST CETTE PARTIE QUI MANQUAIT ! On lie les données au tableau avec le filtre
        javafx.collections.transformation.FilteredList<Medecin> donneesFiltrees = new javafx.collections.transformation.FilteredList<>(listeMedecins, b -> true);

        txtRecherche.textProperty().addListener((observable, ancienneValeur, nouvelleValeur) -> {
            donneesFiltrees.setPredicate(medecin -> {
                if (nouvelleValeur == null || nouvelleValeur.isEmpty()) return true;
                String motCle = nouvelleValeur.toLowerCase();
                return medecin.getNom().toLowerCase().contains(motCle) ||
                       medecin.getPrenom().toLowerCase().contains(motCle) ||
                       medecin.getSpecialite().toLowerCase().contains(motCle);
            });
        });

        javafx.collections.transformation.SortedList<Medecin> donneesTriees = new javafx.collections.transformation.SortedList<>(donneesFiltrees);
        donneesTriees.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(donneesTriees); // LA LIGNE MAGIQUE QUI AFFICHE LES DONNÉES !

        // ==========================================
        // 4. ACTIONS DES BOUTONS
        // ==========================================
        btnAjouter.setOnAction(e -> afficherFormulaireMedecin());

        btnModifier.setOnAction(e -> {
            Medecin selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                afficherFormulaireModification(selection);
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez sélectionner un médecin à modifier.");
                alerte.show();
            }
        });

        btnSupprimer.setOnAction(e -> {
            Medecin selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                javafx.scene.control.Alert confirm = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                confirm.setTitle("Suppression");
                confirm.setHeaderText(null);
                confirm.setContentText("Supprimer définitivement le Dr. " + selection.getNom() + " ?");
                
                if (confirm.showAndWait().get() == javafx.scene.control.ButtonType.OK) {
                    if (DatabaseHandler.supprimerMedecin(selection.getIdMedecin())) {
                        listeMedecins.remove(selection); // Met à jour la liste en temps réel
                    }
                }
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez sélectionner un médecin à supprimer.");
                alerte.show();
            }
        });

        // ==========================================
        // 5. ASSEMBLAGE FINAL
        // ==========================================
        vue.getChildren().addAll(lblTitre, barreOutils, table);
        VBox.setVgrow(table, Priority.ALWAYS);

        return vue;
    }
 // Petite méthode utilitaire pour créer de beaux titres de catégories
    private Label creerCategorie(String texte) {
        Label l = new Label(texte);
        l.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 3, 0, 0, 0);");
        return l;
    }
 // ==========================================
    // POP-UP : FORMULAIRE D'AJOUT D'UN MÉDECIN
    // ==========================================
    private void afficherFormulaireMedecin() {
        System.out.println("🟢 Le bouton Ajouter a bien été cliqué !");
        Stage fenetreAjout = new Stage();
        fenetreAjout.setTitle("Ajouter un nouveau médecin");
        fenetreAjout.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND BLEU ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        // Ton fond PNG Bleu
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_bleu.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE (Icône + Titre Blanc) ---
        javafx.scene.layout.HBox boxTitre = new javafx.scene.layout.HBox(12); 
        boxTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        boxTitre.setPadding(new javafx.geometry.Insets(0, 0, 10, 0));

        try {
            java.io.InputStream imageStream = getClass().getResourceAsStream("/images/icon_medecin.png");
            if (imageStream != null) {
                javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(new javafx.scene.image.Image(imageStream));
                iconView.setFitWidth(35); 
                iconView.setPreserveRatio(true);
                boxTitre.getChildren().add(iconView);
            }
        } catch (Exception ex) { /* Icône ignorée si non trouvée */ }

        Label lblTitre = new Label("Nouveau Médecin");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 5, 0, 0, 0);");
        boxTitre.getChildren().add(lblTitre);

        // --- 3. CATÉGORIE : IDENTITÉ ---
        Label lblIdentite = creerCategorie("Identité");
        
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom de famille"); // Le texte à l'intérieur de la case
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldVal);
        });

        TextField txtPrenom = new TextField();
        txtPrenom.setPromptText("Prénom");
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldVal);
        });

        // --- 4. CATÉGORIE : INFORMATIONS PROFESSIONNELLES ---
        Label lblInfoPro = creerCategorie("Informations Professionnelles");
        
        ComboBox<String> cbSpec = new ComboBox<>();
        cbSpec.setPromptText("Sélectionnez une spécialité...");
        cbSpec.getStyleClass().add("form-input-clean");
        cbSpec.setMaxWidth(Double.MAX_VALUE);
        cbSpec.setItems(javafx.collections.FXCollections.observableArrayList(
            "Allergologie", "Anatomopathologie", "Anesthésiologie", "Biologie médicale",
            "Cardiologie", "Chirurgie cardiaque", "Chirurgie digestive", "Chirurgie générale",
            "Chirurgie orthopédique", "Chirurgie plastique", "Chirurgie vasculaire", "Dermatologie",
            "Endocrinologie", "Gastro-entérologie", "Gériatrie", "Gynécologie", "Hématologie",
            "Hépatologie", "Immunologie", "Infectiologie", "Médecine générale", "Médecine interne",
            "Médecine d'urgence", "Médecine du travail", "Médecine sportive", "Neurologie",
            "Oncologie", "Ophtalmologie", "Pédiatrie", "Psychiatrie", "Radiologie", "Autre"
        ));

        // --- 5. CATÉGORIE : CONTACT ---
        Label lblContact = creerCategorie("Contact");
        
        TextField txtTel = new TextField();
        txtTel.setPromptText("Numéro de téléphone");
        txtTel.getStyleClass().add("form-input-clean");
        txtTel.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) txtTel.setText(oldVal);
        });

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Adresse e-mail (@gmail.hopital)");
        txtEmail.getStyleClass().add("form-input-clean");
        
     // --- LE NOUVEAU CHAMP MOT DE PASSE ---
        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Définir un mot de passe");
        // On garde ton design "Pilule" arrondi
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");

        // N'oublie pas de l'ajouter à la VBox ou au GridPane de ton formulaire
        // formulaire.getChildren().add(txtPassword);

        // --- 6. LE GRAND BOUTON (Style Pilule Cyan) ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer le médecin");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #0097A7; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText(); // 👈 ON RÉCUPÈRE LE MOT DE PASSE

            // On vérifie que le mot de passe n'est pas vide
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || txtTel.getText().isEmpty() || email.isEmpty() || password.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setTitle("Champs manquants"); alerte.setHeaderText(null);
                alerte.setContentText("Veuillez remplir tous les champs (y compris le mot de passe) avant d'enregistrer.");
                alerte.showAndWait();
                return; 
            }

            if (!email.endsWith("@gmail.hopital")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Accès refusé : Seules les adresses @gmail.hopital sont autorisées pour le personnel.");
                alerte.show();
                return; 
            }

            String spec = cbSpec.getValue() != null ? cbSpec.getValue() : "Autre";
            
            // 👈 ON ENVOIE LE MOT DE PASSE À LA BASE DE DONNÉES !
            boolean succes = DatabaseHandler.ajouterMedecin(txtNom.getText(), txtPrenom.getText(), spec, txtTel.getText(), email, password);

            if (succes) {
                fenetreAjout.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueMedecins());
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Erreur : Cet e-mail existe peut-être déjà dans la base de données.");
                alerte.showAndWait();
            }
        });

        // --- ASSEMBLAGE FINAL ---
        layout.getChildren().addAll(
            boxTitre, 
            lblIdentite, txtNom, txtPrenom, 
            lblInfoPro, cbSpec, 
            lblContact, txtTel, txtEmail,txtPassword, 
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 450, 700); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        fenetreAjout.setScene(scene);
        fenetreAjout.show();
    }
    
 // ==========================================
    // POP-UP : FORMULAIRE DE MODIFICATION
    // ==========================================
    private void afficherFormulaireModification(com.hopital.models.Medecin medecinAModifier) {
        Stage fenetreModif = new Stage();
        fenetreModif.setTitle("Modifier un médecin");
        fenetreModif.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND BLEU ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_bleu.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE (Icône + Titre Blanc) ---
     // --- L'EN-TÊTE AVEC LOGO ET TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        // 1. L'icône
        try {
            // ⚠️ À MODIFIER ICI SELON LE FORMULAIRE (icon_medecin.png, icon_patient.png, etc.)
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_medecin.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        // 2. Le Titre
        // ⚠️ À MODIFIER ICI (ex: "Nouveau Patient", "Nouvel Infirmier")
        Label lblTitre = new Label("Modification Médecin");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 5, 0, 0, 0);");
        
        headerTitre.getChildren().add(lblTitre);
      
        // --- 3. CATÉGORIE : IDENTITÉ ---
        Label lblIdentite = creerCategorie("Identité");
        
        TextField txtNom = new TextField(medecinAModifier.getNom()); // PRÉ-REMPLI !
        txtNom.setPromptText("Nom de famille");
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldVal);
        });

        TextField txtPrenom = new TextField(medecinAModifier.getPrenom()); // PRÉ-REMPLI !
        txtPrenom.setPromptText("Prénom");
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldVal);
        });

        // --- 4. CATÉGORIE : INFORMATIONS PROFESSIONNELLES ---
        Label lblInfoPro = creerCategorie("Informations Professionnelles");
        
        ComboBox<String> cbSpec = new ComboBox<>();
        cbSpec.getStyleClass().add("form-input-clean");
        cbSpec.setMaxWidth(Double.MAX_VALUE);
        cbSpec.setItems(javafx.collections.FXCollections.observableArrayList(
            "Allergologie", "Anatomopathologie", "Anesthésiologie", "Biologie médicale",
            "Cardiologie", "Chirurgie cardiaque", "Chirurgie digestive", "Chirurgie générale",
            "Chirurgie orthopédique", "Chirurgie plastique", "Chirurgie vasculaire", "Dermatologie",
            "Endocrinologie", "Gastro-entérologie", "Gériatrie", "Gynécologie", "Hématologie",
            "Hépatologie", "Immunologie", "Infectiologie", "Médecine générale", "Médecine interne",
            "Médecine d'urgence", "Médecine du travail", "Médecine sportive", "Neurologie",
            "Oncologie", "Ophtalmologie", "Pédiatrie", "Psychiatrie", "Radiologie", "Autre"
        ));
        cbSpec.setValue(medecinAModifier.getSpecialite()); // PRÉ-REMPLI !

        // --- 5. CATÉGORIE : CONTACT ---
        Label lblContact = creerCategorie("Contact");
        
        TextField txtTel = new TextField(medecinAModifier.getTelephone()); // PRÉ-REMPLI !
        txtTel.setPromptText("Numéro de téléphone");
        txtTel.getStyleClass().add("form-input-clean");
        txtTel.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) txtTel.setText(oldVal);
        });

        TextField txtEmail = new TextField(medecinAModifier.getEmail()); // PRÉ-REMPLI !
        txtEmail.setPromptText("Adresse e-mail (@gmail.hopital)");
        txtEmail.getStyleClass().add("form-input-clean");

     // --- LE NOUVEAU CHAMP MOT DE PASSE ---
        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Définir un mot de passe");
        // On garde ton design "Pilule" arrondi
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");

        // N'oublie pas de l'ajouter à la VBox ou au GridPane de ton formulaire
        // formulaire.getChildren().add(txtPassword);
        
        // --- 6. LE GRAND BOUTON (Style Pilule Cyan) ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #0097A7; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #00BCD4; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText(); // 👈 ON RÉCUPÈRE LE NOUVEAU MOT DE PASSE (peut être vide)

            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || txtTel.getText().isEmpty() || email.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setTitle("Champs manquants"); alerte.setHeaderText(null);
                alerte.setContentText("Veuillez remplir tous les champs avant de modifier.");
                alerte.showAndWait();
                return;
            }
            if (!email.endsWith("@gmail.hopital")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Accès refusé : Seules les adresses @gmail.hopital acceptés.");
                alerte.show();
                return; 
            }
            
            String spec = cbSpec.getValue() != null ? cbSpec.getValue() : "Autre";
            
            // 👈 ON ENVOIE LE MOT DE PASSE ! (La méthode SQL devra s'adapter si le mdp est vide ou non)
            boolean succes = DatabaseHandler.modifierMedecin(medecinAModifier.getIdMedecin(), txtNom.getText(), txtPrenom.getText(), spec, txtTel.getText(), email, password);

            if (succes) {
                fenetreModif.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueMedecins());
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Erreur lors de la modification. Cet e-mail est peut-être déjà pris.");
                alerte.showAndWait();
            }
        });

        // --- ASSEMBLAGE FINAL ---
        layout.getChildren().addAll(
        		headerTitre, 
            lblIdentite, txtNom, txtPrenom, 
            lblInfoPro, cbSpec, 
            lblContact, txtTel, txtEmail,txtPassword, 
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 450, 700);
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        fenetreModif.setScene(scene);
        fenetreModif.show();
    }
    
 // ==========================================
    // PAGE : GESTION DES INFIRMIERS
    // ==========================================
    private javafx.scene.layout.VBox creerVueInfirmiers() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(20);
        vue.setPadding(new javafx.geometry.Insets(40));
        // On utilise ton fond jaune !
        vue.setStyle("-fx-background-image: url('/images/background_jaune.png'); -fx-background-size: cover;");
        Button btnRetour = creerBoutonRetour();
        Label lblTitre = new Label("Gestion des Infirmiers");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #d35400;"); // Un orange foncé élégant

        // --- BARRE D'OUTILS ---
        javafx.scene.layout.HBox barreOutils = new javafx.scene.layout.HBox(15);
        barreOutils.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        TextField txtRecherche = new TextField();
        txtRecherche.setPromptText("🔍 Rechercher un infirmier...");
        txtRecherche.setPrefWidth(250);
        txtRecherche.getStyleClass().add("search-input-neon");

        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn-action-custom", "btn-modifier-outline");

        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn-action-custom", "btn-supprimer-outline");

        Button btnAjouter = new Button("+ Ajouter");
        btnAjouter.getStyleClass().addAll("btn-action-custom", "btn-ajouter-outline");
        // Optionnel : tu pourrais créer une classe CSS "btn-ajouter-jaune" pour le bouton ajouter de cette page !

        barreOutils.getChildren().addAll(btnRetour, txtRecherche, spacer, btnModifier, btnSupprimer, btnAjouter);

        // --- TABLEAU ---
        TableView<com.hopital.models.Infirmier> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<com.hopital.models.Infirmier, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        TableColumn<com.hopital.models.Infirmier, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        TableColumn<com.hopital.models.Infirmier, String> colService = new TableColumn<>("Service");
        colService.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("service"));

        TableColumn<com.hopital.models.Infirmier, String> colTel = new TableColumn<>("Téléphone");
        colTel.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telephone"));
        
        TableColumn<com.hopital.models.Infirmier, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        TableColumn<com.hopital.models.Infirmier, String> colPassword = new TableColumn<>("Mot de Passe");
        colPassword.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motDePasse"));
        
        // On l'ajoute à la fin :
        table.getColumns().addAll(colNom, colPrenom, colService, colTel, colEmail,colPassword);

        // --- CHARGEMENT DES DONNÉES ET RECHERCHE ---
        javafx.collections.ObservableList<com.hopital.models.Infirmier> listeInfirmiers = DatabaseHandler.getTousLesInfirmiers();
        javafx.collections.transformation.FilteredList<com.hopital.models.Infirmier> donneesFiltrees = new javafx.collections.transformation.FilteredList<>(listeInfirmiers, b -> true);

        txtRecherche.textProperty().addListener((observable, ancienneValeur, nouvelleValeur) -> {
            donneesFiltrees.setPredicate(infirmier -> {
                if (nouvelleValeur == null || nouvelleValeur.isEmpty()) return true;
                String motCle = nouvelleValeur.toLowerCase();
                return infirmier.getNom().toLowerCase().contains(motCle) ||
                       infirmier.getPrenom().toLowerCase().contains(motCle) ||
                       infirmier.getService().toLowerCase().contains(motCle);
            });
        });

        javafx.collections.transformation.SortedList<com.hopital.models.Infirmier> donneesTriees = new javafx.collections.transformation.SortedList<>(donneesFiltrees);
        donneesTriees.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(donneesTriees); 

        // --- ACTIONS DES BOUTONS ---
        btnAjouter.setOnAction(e -> afficherFormulaireInfirmier());

        btnModifier.setOnAction(e -> {
            com.hopital.models.Infirmier selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                afficherFormulaireModificationInfirmier(selection);
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez sélectionner un infirmier à modifier.");
                alerte.show();
            }
        });

        btnSupprimer.setOnAction(e -> {
            com.hopital.models.Infirmier selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                javafx.scene.control.Alert confirm = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                confirm.setContentText("Supprimer définitivement " + selection.getPrenom() + " " + selection.getNom() + " ?");
                
                if (confirm.showAndWait().get() == javafx.scene.control.ButtonType.OK) {
                    if (DatabaseHandler.supprimerInfirmier(selection.getIdinf())) {
                        listeInfirmiers.remove(selection); 
                    }
                }
            }
        });

        vue.getChildren().addAll(lblTitre, barreOutils, table);
        javafx.scene.layout.VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);

        return vue;
    }

    // ==========================================
    // FORMULAIRE D'AJOUT D'UN INFIRMIER
    // ==========================================
    private void afficherFormulaireInfirmier() {
        Stage stage = new Stage();
        stage.setTitle("Ajouter un infirmier");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND JAUNE ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        // Ton fond PNG Jaune
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_jaune.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE (Icône + Titre Orange) ---
        javafx.scene.layout.HBox boxTitre = new javafx.scene.layout.HBox(12); 
        boxTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        boxTitre.setPadding(new javafx.geometry.Insets(0, 0, 10, 0));

        try {
            java.io.InputStream imageStream = getClass().getResourceAsStream("/images/icon_infirmier.png");
            if (imageStream != null) {
                javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(new javafx.scene.image.Image(imageStream));
                iconView.setFitWidth(35); 
                iconView.setPreserveRatio(true);
                boxTitre.getChildren().add(iconView);
            }
        } catch (Exception ex) { /* Icône ignorée si non trouvée */ }

        Label lblTitre = new Label("Nouvel Infirmier");
        // Titre en Orange vif avec une petite ombre blanche pour contraster
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #d35400; -fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.6), 5, 0, 0, 0);");
        boxTitre.getChildren().add(lblTitre);

        // --- 3. CATÉGORIE : IDENTITÉ (Texte marron foncé pour la lisibilité sur jaune) ---
        Label lblIdentite = new Label("Identité");
        lblIdentite.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom de famille");
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV);
        });

        TextField txtPrenom = new TextField();
        txtPrenom.setPromptText("Prénom");
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV);
        });

        // --- 4. CATÉGORIE : INFORMATIONS PROFESSIONNELLES ---
        Label lblInfoPro = new Label("Informations Professionnelles");
        lblInfoPro.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        ComboBox<String> cbService = new ComboBox<>();
        cbService.setPromptText("Sélectionnez le service...");
        cbService.getStyleClass().add("form-input-clean");
        cbService.setMaxWidth(Double.MAX_VALUE);
        cbService.setItems(javafx.collections.FXCollections.observableArrayList(
                "Infirmier généraliste", "Infirmier en soins d'urgence", "Infirmier en réanimation", 
                "Infirmier anesthésiste", "Infirmier en bloc opératoire", "Infirmier en pédiatrie", 
                "Infirmier en néonatologie", "Infirmier en gériatrie", "Infirmier en oncologie", 
                "Infirmier en cardiologie", "Infirmier en pneumologie", "Infirmier en neurologie", 
                "Infirmier en psychiatrie", "Infirmier en soins palliatifs", "Infirmier en infectiologie", 
                "Infirmier en dermatologie", "Infirmier en hémodialyse", "Infirmier en médecine interne", 
                "Infirmier à domicile", "Infirmier scolaire", "Infirmier du travail", 
                "Infirmier en santé communautaire", "Infirmier hygiéniste", "Infirmier coordinateur", 
                "Infirmier chef", "Autre"
        ));

        // --- 5. CATÉGORIE : CONTACT ---
        Label lblContact = new Label("Contact");
        lblContact.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtTel = new TextField();
        txtTel.setPromptText("Numéro de téléphone");
        txtTel.getStyleClass().add("form-input-clean");
        txtTel.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d*")) txtTel.setText(oldV);
        });

        TextField txtEmail = new TextField(); 
        txtEmail.setPromptText("E-mail (@gmail.hopital)"); 
        txtEmail.getStyleClass().add("form-input-clean");
        
        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Définir un mot de passe");
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");

        // --- 6. LE GRAND BOUTON (Style Pilule Orange) ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer l'infirmier");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        // Bouton Orange vif pour le thème jaune
        btnEnregistrer.setStyle("-fx-background-color: #d35400; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #d35400; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText();
            
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || txtTel.getText().isEmpty() || cbService.getValue() == null || email.isEmpty() || password.isEmpty()) {                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez remplir tous les champs.");
                alerte.show();
                return; 
            }

            if (!email.endsWith("@gmail.hopital")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Accès refusé : Seules les adresses @gmail.hopital acceptés.");
                alerte.show();
                return; 
            }
            
            if (DatabaseHandler.ajouterInfirmier(txtNom.getText(), txtPrenom.getText(), cbService.getValue(), txtTel.getText(), email, password)) {                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueInfirmiers()); 
            }
        });

        // --- ASSEMBLAGE FINAL ---
        layout.getChildren().addAll(
            boxTitre, 
            lblIdentite, txtNom, txtPrenom, 
            lblInfoPro, cbService, 
            lblContact, txtTel, txtEmail,txtPassword,
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 450, 700); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }
    // ==========================================
    // FORMULAIRE DE MODIFICATION INFIRMIER
    // ==========================================
    private void afficherFormulaireModificationInfirmier(com.hopital.models.Infirmier infirmier) {
        Stage stage = new Stage();
        stage.setTitle("Modifier l'infirmier");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND JAUNE ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        // Ton fond PNG Jaune
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_jaune.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE (Icône + Titre Orange) ---
        javafx.scene.layout.HBox boxTitre = new javafx.scene.layout.HBox(12); 
        boxTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        boxTitre.setPadding(new javafx.geometry.Insets(0, 0, 10, 0));

        try {
            java.io.InputStream imageStream = getClass().getResourceAsStream("/images/icon_infirmier.png");
            if (imageStream != null) {
                javafx.scene.image.ImageView iconView = new javafx.scene.image.ImageView(new javafx.scene.image.Image(imageStream));
                iconView.setFitWidth(35); 
                iconView.setPreserveRatio(true);
                boxTitre.getChildren().add(iconView);
            }
        } catch (Exception ex) { /* Icône ignorée si non trouvée */ }

     // --- L'EN-TÊTE AVEC LOGO ET TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        // 1. L'icône
        try {
            // ⚠️ À MODIFIER ICI SELON LE FORMULAIRE (icon_medecin.png, icon_patient.png, etc.)
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_infirmier.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        // 2. Le Titre
        // ⚠️ À MODIFIER ICI (ex: "Nouveau Patient", "Nouvel Infirmier")
        Label lblTitre = new Label("Modification Infirmier");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #d35400; -fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.6), 5, 0, 0, 0);");
        
        headerTitre.getChildren().add(lblTitre);
        // ------------------------------------
        // --- 3. CATÉGORIE : IDENTITÉ (Texte marron foncé) ---
        Label lblIdentite = new Label("Identité");
        lblIdentite.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtNom = new TextField(infirmier.getNom()); // PRÉ-REMPLI !
        txtNom.setPromptText("Nom de famille");
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV);
        });

        TextField txtPrenom = new TextField(infirmier.getPrenom()); // PRÉ-REMPLI !
        txtPrenom.setPromptText("Prénom");
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV);
        });

        // --- 4. CATÉGORIE : INFORMATIONS PROFESSIONNELLES ---
        Label lblInfoPro = new Label("Informations Professionnelles");
        lblInfoPro.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        ComboBox<String> cbService = new ComboBox<>();
        cbService.setPromptText("Sélectionnez le service...");
        cbService.getStyleClass().add("form-input-clean");
        cbService.setMaxWidth(Double.MAX_VALUE);
        // J'ai remis la liste complète pour que la modification soit complète
        cbService.setItems(javafx.collections.FXCollections.observableArrayList(
                "Infirmier généraliste", "Infirmier en soins d'urgence", "Infirmier en réanimation", 
                "Infirmier anesthésiste", "Infirmier en bloc opératoire", "Infirmier en pédiatrie", 
                "Infirmier en néonatologie", "Infirmier en gériatrie", "Infirmier en oncologie", 
                "Infirmier en cardiologie", "Infirmier en pneumologie", "Infirmier en neurologie", 
                "Infirmier en psychiatrie", "Infirmier en soins palliatifs", "Infirmier en infectiologie", 
                "Infirmier en dermatologie", "Infirmier en hémodialyse", "Infirmier en médecine interne", 
                "Infirmier à domicile", "Infirmier scolaire", "Infirmier du travail", 
                "Infirmier en santé communautaire", "Infirmier hygiéniste", "Infirmier coordinateur", 
                "Infirmier chef", "Autre"
        ));
        cbService.setValue(infirmier.getService()); // PRÉ-REMPLI !

        // --- 5. CATÉGORIE : CONTACT ---
        Label lblContact = new Label("Contact");
        lblContact.setStyle("-fx-text-fill: #4e342e; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtTel = new TextField(infirmier.getTelephone()); // PRÉ-REMPLI !
        txtTel.setPromptText("Numéro de téléphone");
        txtTel.getStyleClass().add("form-input-clean");
        txtTel.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d*")) txtTel.setText(oldV);
        });

        TextField txtEmail = new TextField(infirmier.getEmail()); // PRÉ-REMPLI !
        txtEmail.setPromptText("E-mail (@gmail.hopital)"); 
        txtEmail.getStyleClass().add("form-input-clean");

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Nouveau mot de passe (optionnel)");
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");

        
        // --- 6. LE GRAND BOUTON (Style Pilule Orange) ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        // Bouton Orange vif
        btnEnregistrer.setStyle("-fx-background-color: #d35400; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #d35400; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText(); 
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || txtTel.getText().isEmpty() || cbService.getValue() == null || email.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez remplir tous les champs avant de modifier.");
                alerte.show();
                return; 
            }

            if (!email.endsWith("@gmail.hopital")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Erreur : L'e-mail de l'infirmier doit se terminer par @gmail.hopital");
                alerte.show();
                return; 
            }
            
            // APPEL DE TA MÉTHODE DE MODIFICATION
            if (DatabaseHandler.modifierInfirmier(infirmier.getIdinf(), txtNom.getText(), txtPrenom.getText(), cbService.getValue(), txtTel.getText(), email, password)) {                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueInfirmiers()); 
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Erreur lors de la modification. Cet e-mail est peut-être déjà utilisé.");
                alerte.showAndWait();
            }
        });

        // --- ASSEMBLAGE FINAL ---
        layout.getChildren().addAll(
        		headerTitre, 
            lblIdentite, txtNom, txtPrenom, 
            lblInfoPro, cbService, 
            lblContact, txtTel, txtEmail,txtPassword, 
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 450, 700); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }
 // ==========================================
    // PAGE : GESTION DES PATIENTS
    // ==========================================
    private javafx.scene.layout.VBox creerVuePatients() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(20);
        vue.setPadding(new javafx.geometry.Insets(40));
        // On suppose que tu as un fond vert, sinon tu peux mettre une couleur de fond simple !
        vue.setStyle("-fx-background-image: url('/images/background_vert.png'); -fx-background-size: cover;");
        Button btnRetour = creerBoutonRetour();

        Label lblTitre = new Label("Dossiers des Patients");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #00A97F;"); 

        // --- BARRE D'OUTILS ---
        javafx.scene.layout.HBox barreOutils = new javafx.scene.layout.HBox(15);
        barreOutils.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        TextField txtRecherche = new TextField();
        txtRecherche.setPromptText("🔍 Rechercher un patient...");
        txtRecherche.setPrefWidth(250);
        txtRecherche.getStyleClass().add("search-input-neon");

        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn-action-custom", "btn-modifier-outline");
  
        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn-action-custom", "btn-supprimer-outline");

        Button btnAjouter = new Button("+ Ajouter"); 
        btnAjouter.getStyleClass().addAll("btn-action-custom", "btn-ajouter-outline"); 

        // On les ajoute à la barre d'outils avec un bon espacement (15 pixels)
        barreOutils.getChildren().addAll(btnRetour,txtRecherche, spacer, btnModifier, btnSupprimer, btnAjouter);

        // --- TABLEAU ---
        TableView<com.hopital.models.Patient> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<com.hopital.models.Patient, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        TableColumn<com.hopital.models.Patient, String> colPrenom = new TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        TableColumn<com.hopital.models.Patient, java.time.LocalDate> colDateNais = new TableColumn<>("Date de Naissance");
        colDateNais.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dateNaissance"));
        
        TableColumn<com.hopital.models.Patient, LocalDateTime> colDateInsc = new TableColumn<>("Inscrit le");
        colDateInsc.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dateInscription"));

        TableColumn<com.hopital.models.Patient, String> colSang = new TableColumn<>("Groupe Sanguin");
        colSang.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("groupeSanguin"));

        TableColumn<com.hopital.models.Patient, String> colTel = new TableColumn<>("Téléphone");
        colTel.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telephone"));
        
        TableColumn<com.hopital.models.Patient, String> colSexe = new TableColumn<>("Sexe");
        colSexe.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("sexe"));

        TableColumn<com.hopital.models.Patient, String> colAdresse = new TableColumn<>("Adresse");
        colAdresse.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("adresse"));
      
        TableColumn<com.hopital.models.Patient, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));
        
        TableColumn<com.hopital.models.Patient, String> colPassword = new TableColumn<>("Mot de Passe");
        colPassword.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motDePasse"));

        table.getColumns().addAll(colNom, colPrenom, colDateNais, colDateInsc, colSang, colTel, colSexe, colEmail, colAdresse,colPassword);
     // --- FORMATEUR POUR LA DATE D'INSCRIPTION ---
        java.time.format.DateTimeFormatter formateur = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        colDateInsc.setCellFactory(column -> {
            return new javafx.scene.control.TableCell<com.hopital.models.Patient, java.time.LocalDateTime>() {
                @Override
                protected void updateItem(java.time.LocalDateTime item, boolean empty) {
                    super.updateItem(item, empty);
                    if (item == null || empty) {
                        setText(null);
                    } else {
                        setText(formateur.format(item));
                    }
                }
            };
        });
        // --- CHARGEMENT DES DONNÉES ET RECHERCHE ---
        javafx.collections.ObservableList<com.hopital.models.Patient> listePatients = DatabaseHandler.getTousLesPatients();
        javafx.collections.transformation.FilteredList<com.hopital.models.Patient> donneesFiltrees = new javafx.collections.transformation.FilteredList<>(listePatients, b -> true);

        txtRecherche.textProperty().addListener((observable, ancienneValeur, nouvelleValeur) -> {
            donneesFiltrees.setPredicate(patient -> {
                if (nouvelleValeur == null || nouvelleValeur.isEmpty()) return true;
                String motCle = nouvelleValeur.toLowerCase();
             // Modifie ton return dans la recherche :
                return patient.getNom().toLowerCase().contains(motCle) ||
                       patient.getPrenom().toLowerCase().contains(motCle) ||
                       (patient.getTelephone() != null && patient.getTelephone().contains(motCle)) ||
                       (patient.getEmail() != null && patient.getEmail().toLowerCase().contains(motCle)); // Ajoute ça !
            });
        });

        javafx.collections.transformation.SortedList<com.hopital.models.Patient> donneesTriees = new javafx.collections.transformation.SortedList<>(donneesFiltrees);
        donneesTriees.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(donneesTriees); 

        // --- ACTIONS DES BOUTONS ---
        btnAjouter.setOnAction(e -> afficherFormulairePatient());

        btnModifier.setOnAction(e -> {
            com.hopital.models.Patient selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) afficherFormulaireModificationPatient(selection);
        });

        btnSupprimer.setOnAction(e -> {
            com.hopital.models.Patient selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                javafx.scene.control.Alert confirm = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                confirm.setContentText("Supprimer définitivement le dossier de " + selection.getPrenom() + " " + selection.getNom() + " ?");
                if (confirm.showAndWait().get() == javafx.scene.control.ButtonType.OK) {
                    if (DatabaseHandler.supprimerPatient(selection.getIdPatient())) {
                        listePatients.remove(selection); 
                    }
                }
            }
        });

        vue.getChildren().addAll(lblTitre, barreOutils, table);
        javafx.scene.layout.VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);

        return vue;
    }

    // ==========================================
    // FORMULAIRE D'AJOUT D'UN PATIENT
    // ==========================================
    private void afficherFormulairePatient() {
        Stage stage = new Stage();
        stage.setTitle("Nouveau Dossier Patient");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(12); // Un peu plus serré car il y a plus de champs
        layout.setPadding(new javafx.geometry.Insets(20, 40, 20, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_vert.png'); -fx-background-size: cover;");

     // --- L'EN-TÊTE AVEC LOGO ET TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        // 1. L'icône
        try {
            // ⚠️ À MODIFIER ICI SELON LE FORMULAIRE (icon_medecin.png, icon_patient.png, etc.)
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_patient.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        // 2. Le Titre
        // ⚠️ À MODIFIER ICI (ex: "Nouveau Patient", "Nouvel Infirmier")
        Label lblTitre = new Label("Création Dossier Patient");
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #00A97F;");
        
        headerTitre.getChildren().add(lblTitre);
        // ------------------------------------
        // Champs de texte
        TextField txtNom = new TextField(); txtNom.setPromptText("Nom"); txtNom.getStyleClass().add("form-input-clean");
        TextField txtPrenom = new TextField(); txtPrenom.setPromptText("Prénom"); txtPrenom.getStyleClass().add("form-input-clean");
        TextField txtTel = new TextField(); txtTel.setPromptText("Téléphone"); txtTel.getStyleClass().add("form-input-clean");
        TextField txtAdresse = new TextField(); txtAdresse.setPromptText("Adresse complète"); txtAdresse.getStyleClass().add("form-input-clean");

        // NOUVEAU : Le DatePicker pour le calendrier
        javafx.scene.control.DatePicker dpDateNaissance = new javafx.scene.control.DatePicker();
        dpDateNaissance.setPromptText("Date de Naissance");
        dpDateNaissance.getStyleClass().add("form-input-clean");
        dpDateNaissance.setMaxWidth(Double.MAX_VALUE);

        // NOUVEAU : Les ComboBox pour limiter les choix
        ComboBox<String> cbSexe = new ComboBox<>(javafx.collections.FXCollections.observableArrayList("Homme", "Femme"));
        cbSexe.setPromptText("Sexe");
        cbSexe.getStyleClass().add("form-input-clean");
        cbSexe.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> cbSang = new ComboBox<>(javafx.collections.FXCollections.observableArrayList("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"));
        cbSang.setPromptText("Groupe Sanguin");
        cbSang.getStyleClass().add("form-input-clean");
        cbSang.setMaxWidth(Double.MAX_VALUE);

        // Boucliers
        txtNom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV); });
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV); });
        txtTel.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("\\d*")) txtTel.setText(oldV); });
        
        TextField txtEmail = new TextField(); 
        txtEmail.setPromptText("Adresse e-mail (Optionnel)"); 
        txtEmail.getStyleClass().add("form-input-clean");
        
        javafx.scene.control.PasswordField txtPassword = new javafx.scene.control.PasswordField();
        txtPassword.setPromptText("Définir un mot de passe");
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");
        
        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setStyle("-fx-background-color: #00A97F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #00BF8F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #00A97F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            // 1. On récupère les valeurs
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String sexe = cbSexe.getValue();
            String sang = cbSang.getValue();
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText();
            // 2. LA SÉCURITÉ : On vérifie si les ComboBox sont vides (null)
            if (nom.isEmpty() || prenom.isEmpty() || sexe == null || sang == null || password.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setTitle("Champs obligatoires");
                alerte.setHeaderText(null);
                alerte.setContentText("Le nom, le prénom, le sexe et le groupe sanguin sont obligatoires !");
                alerte.showAndWait();
                return; // ON ARRÊTE TOUT ICI, on n'appelle pas la base de données
            }

            // ==========================================
            // ---> C'EST ICI QUE LE NOUVEAU CODE EST PLACÉ <---
            // ==========================================
            // 3. Si on arrive ici, on tente d'enregistrer dans la base de données
            boolean succes = DatabaseHandler.ajouterPatient(nom, prenom, dpDateNaissance.getValue(), sexe, sang, txtTel.getText(), txtAdresse.getText(), email, password);            
            if (succes) {
                stage.close();
                if (rootDashboard != null) {
                    rootDashboard.setCenter(creerVuePatients());
                }
            } else {
                // LE DÉTECTEUR D'ERREUR : Si ça échoue, on prévient l'utilisateur !
                javafx.scene.control.Alert erreur = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                erreur.setTitle("Erreur système");
                erreur.setHeaderText("Échec de l'enregistrement");
                erreur.setContentText("Impossible d'ajouter le patient dans la base de données. Regardez la console d'Eclipse (le texte en rouge) pour voir la cause exacte.");
                erreur.showAndWait();
            }
        });

        // Pour faire plus joli, on met Sexe et Sang sur la même ligne
        javafx.scene.layout.HBox ligneChoix = new javafx.scene.layout.HBox(10, cbSexe, cbSang);
        cbSexe.prefWidthProperty().bind(ligneChoix.widthProperty().divide(2));
        cbSang.prefWidthProperty().bind(ligneChoix.widthProperty().divide(2));

        layout.getChildren().addAll(
        		headerTitre, 
        	    new Label("Identité"), txtNom, txtPrenom, dpDateNaissance,
        	    new Label("Informations Médicales"), ligneChoix,
        	    new Label("Contact"), 
        	    txtTel, 
        	    txtEmail, 
        	    txtPassword,
        	    txtAdresse, 
        	    new javafx.scene.layout.Region(), btnEnregistrer
        	);

        Scene scene = new Scene(layout, 420, 680);
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }

    // ==========================================
    // FORMULAIRE DE MODIFICATION PATIENT
    // ==========================================
    private void afficherFormulaireModificationPatient(com.hopital.models.Patient patient) {
        Stage stage = new Stage();
        stage.setTitle("Modifier Dossier Patient");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(12);
        // Correction de la parenthèse manquante ici :
        layout.setPadding(new javafx.geometry.Insets(20, 40, 20, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_vert.png'); -fx-background-size: cover;");

     // --- L'EN-TÊTE AVEC LOGO ET TITRE ---
     // --- L'EN-TÊTE AVEC LOGO ET TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        // 1. L'icône (On met bien l'icône du patient !)
        try {
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_patient.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo patient non trouvé."); }

        // 2. Le Titre (Vert foncé + ombre blanche pour une lisibilité parfaite)
        Label lblTitre = new Label("Modification Patient");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1b4332; -fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.8), 5, 0, 0, 0);");
        
        headerTitre.getChildren().add(lblTitre);
        // ------------------------------------

        // Champs de texte pré-remplis
        TextField txtNom = new TextField(patient.getNom()); txtNom.getStyleClass().add("form-input-clean");
        TextField txtPrenom = new TextField(patient.getPrenom()); txtPrenom.getStyleClass().add("form-input-clean");
        TextField txtTel = new TextField(patient.getTelephone()); txtTel.getStyleClass().add("form-input-clean");
        TextField txtAdresse = new TextField(patient.getAdresse()); txtAdresse.getStyleClass().add("form-input-clean");
        
        // --- NOUVEAU : Champ Email pré-rempli ---
        TextField txtEmail = new TextField(patient.getEmail()); 
        txtEmail.getStyleClass().add("form-input-clean");
        
        javafx.scene.control.PasswordField txtPassword = new javafx.scene.control.PasswordField();
        txtPassword.setPromptText("Nouveau mot de passe (laisser vide pour ne pas changer)");
        txtPassword.setStyle("-fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 20px; -fx-border-radius: 20px; -fx-border-color: #bdc3c7;");
        
        javafx.scene.control.DatePicker dpDateNaissance = new javafx.scene.control.DatePicker(patient.getDateNaissance());
        dpDateNaissance.getStyleClass().add("form-input-clean");
        dpDateNaissance.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> cbSexe = new ComboBox<>(javafx.collections.FXCollections.observableArrayList("Homme", "Femme"));
        cbSexe.setValue(patient.getSexe());
        cbSexe.getStyleClass().add("form-input-clean");

        ComboBox<String> cbSang = new ComboBox<>(javafx.collections.FXCollections.observableArrayList("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"));
        cbSang.setValue(patient.getGroupeSanguin());
        cbSang.getStyleClass().add("form-input-clean");


        // Boucliers
        txtNom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV); });
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV); });
        txtTel.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("\\d*")) txtTel.setText(oldV); });

        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        
        // 1. Style de base (Pilule Verte)
        btnEnregistrer.setStyle("-fx-background-color: #00A97F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #00BF8F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #00A97F; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            // 1. Récupération sécurisée
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String sexe = cbSexe.getValue();
            String sang = cbSang.getValue();
            String email = txtEmail.getText().trim();
            String password = txtPassword.getText();

            // 2. SÉCURITÉ : Champs obligatoires
            if (nom.isEmpty() || prenom.isEmpty() || sexe == null || sang == null || password.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setTitle("Champs obligatoires");
                alerte.setHeaderText(null);
                alerte.setContentText("Le nom, le prénom, le sexe et le groupe sanguin sont obligatoires !");
                alerte.showAndWait();
                return;
            }
            
            // 3. MISE À JOUR (Avec l'e-mail en 8ème paramètre)
            boolean succes = DatabaseHandler.modifierPatient(patient.getIdPatient(),nom, prenom, dpDateNaissance.getValue(), sexe, sang, txtTel.getText(), txtAdresse.getText(), email, password);
            
            // 4. DÉTECTEUR D'ERREUR
            if (succes) {
                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVuePatients());
            } else {
                javafx.scene.control.Alert erreur = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                erreur.setTitle("Erreur système");
                erreur.setHeaderText("Échec de la modification");
                erreur.setContentText("Impossible de modifier le patient dans la base de données. Regardez la console d'Eclipse.");
                erreur.showAndWait();
            }
        });

        javafx.scene.layout.HBox ligneChoix = new javafx.scene.layout.HBox(10, cbSexe, cbSang);
        cbSexe.prefWidthProperty().bind(ligneChoix.widthProperty().divide(2));
        cbSang.prefWidthProperty().bind(ligneChoix.widthProperty().divide(2));

        // --- NOUVEAU : On ajoute txtEmail dans l'affichage ---
        layout.getChildren().addAll(
        		headerTitre, 
            new Label("Identité"), txtNom, txtPrenom, dpDateNaissance,
            new Label("Informations Médicales"), ligneChoix,
            new Label("Contact"), txtTel, txtEmail,txtPassword, txtAdresse, // txtEmail est bien ici !
            new javafx.scene.layout.Region(), btnEnregistrer
        );

        Scene scene = new Scene(layout, 420, 680);
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }
    
 // ==========================================
    // FORMULAIRE D'AJOUT DE RENDEZ-VOUS
    // ==========================================
    private void afficherFormulaireRendezVous() {
        Stage stage = new Stage();
        stage.setTitle("Nouveau Rendez-vous");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND NOIR/GRIS ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(12);
        layout.setPadding(new javafx.geometry.Insets(20, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_noir.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE AVEC LE LOGO ET LE TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        try {
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_rdv.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        Label lblTitre = new Label("Programmer une visite");
        // Titre en Blanc brillant ou Cyan pour ressortir sur le fond sombre
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);");
        headerTitre.getChildren().add(lblTitre);

        // Style réutilisable pour les titres de sections (Blanc pur avec ombre noire)
        String styleLabel = "-fx-text-fill: #f8f9fa; -fx-font-weight: bold; -fx-font-size: 14px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);";

        // ==========================================
        // 1. PATIENT (Avec barre de recherche)
        // ==========================================
        Label lblPatient = new Label("Patient (Recherche)");
        lblPatient.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Patient> tousPatients = DatabaseHandler.getTousLesPatients();
        javafx.collections.transformation.FilteredList<com.hopital.models.Patient> patientsFiltres = new javafx.collections.transformation.FilteredList<>(tousPatients, p -> true);

        TextField txtRecherchePatient = new TextField();
        txtRecherchePatient.setPromptText("🔍 Taper un nom pour chercher...");
        txtRecherchePatient.getStyleClass().add("form-input-clean");

        ComboBox<com.hopital.models.Patient> cbPatients = new ComboBox<>(patientsFiltres);
        cbPatients.setPromptText("Résultat de la recherche...");
        cbPatients.setMaxWidth(Double.MAX_VALUE);
        cbPatients.getStyleClass().add("form-input-clean");

        txtRecherchePatient.textProperty().addListener((obs, oldVal, newVal) -> {
            cbPatients.getSelectionModel().clearSelection();
            patientsFiltres.setPredicate(p -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lowerCaseFilter = newVal.toLowerCase();
                return p.getNom().toLowerCase().contains(lowerCaseFilter) || p.getPrenom().toLowerCase().contains(lowerCaseFilter);
            });
            cbPatients.show(); 
        });

        cbPatients.setConverter(new javafx.util.StringConverter<com.hopital.models.Patient>() {
            @Override public String toString(com.hopital.models.Patient p) { return p == null ? "" : p.getNom() + " " + p.getPrenom() + " (" + p.getTelephone() + ")"; }
            @Override public com.hopital.models.Patient fromString(String string) { return null; }
        });

        // ==========================================
        // 2. MÉDECIN (Filtre par Spécialité)
        // ==========================================
        Label lblMedecin = new Label("Médecin (Filtré)");
        lblMedecin.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Medecin> tousMedecins = DatabaseHandler.getTousLesMedecins();
        java.util.List<String> listeSpecialites = tousMedecins.stream().map(com.hopital.models.Medecin::getSpecialite).distinct().collect(java.util.stream.Collectors.toList());
        
        ComboBox<String> cbSpecialites = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(listeSpecialites));
        cbSpecialites.setPromptText("1. Choisir une spécialité");
        cbSpecialites.setMaxWidth(Double.MAX_VALUE);
        cbSpecialites.getStyleClass().add("form-input-clean");

        ComboBox<com.hopital.models.Medecin> cbMedecins = new ComboBox<>();
        cbMedecins.setPromptText("2. Choisir le médecin");
        cbMedecins.setMaxWidth(Double.MAX_VALUE);
        cbMedecins.getStyleClass().add("form-input-clean");
        cbMedecins.setDisable(true); 

        cbSpecialites.setOnAction(e -> {
            String spe = cbSpecialites.getValue();
            cbMedecins.setItems(tousMedecins.filtered(m -> m.getSpecialite().equals(spe)));
            cbMedecins.setDisable(false);
            cbMedecins.getSelectionModel().clearSelection();
        });

        cbMedecins.setConverter(new javafx.util.StringConverter<com.hopital.models.Medecin>() {
            @Override public String toString(com.hopital.models.Medecin m) { return m == null ? "" : "Dr. " + m.getNom() + " " + m.getPrenom(); }
            @Override public com.hopital.models.Medecin fromString(String string) { return null; }
        });

        // ==========================================
        // 3. INFIRMIERS (Filtre par Service + ScrollPane)
        // ==========================================
        Label lblInfirmier = new Label("Équipe Infirmière");
        lblInfirmier.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Infirmier> tousInfirmiers = DatabaseHandler.getTousLesInfirmiers();
        java.util.List<String> listeServices = tousInfirmiers.stream().map(com.hopital.models.Infirmier::getService).distinct().collect(java.util.stream.Collectors.toList());
        
        ComboBox<String> cbServices = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(listeServices));
        cbServices.setPromptText("1. Choisir un service");
        cbServices.setMaxWidth(Double.MAX_VALUE);
        cbServices.getStyleClass().add("form-input-clean");

        javafx.scene.layout.VBox boxInfirmiers = new javafx.scene.layout.VBox(8);
        boxInfirmiers.setPadding(new javafx.geometry.Insets(10));
        boxInfirmiers.setStyle("-fx-background-color: #ffffff;");
        
        javafx.scene.control.ScrollPane scrollInfirmiers = new javafx.scene.control.ScrollPane(boxInfirmiers);
        scrollInfirmiers.setPrefHeight(100); 
        scrollInfirmiers.setFitToWidth(true); 
        scrollInfirmiers.setStyle("-fx-background-color: transparent; -fx-control-inner-background: #ffffff; -fx-border-color: transparent; -fx-background-radius: 8px;");

        java.util.Set<com.hopital.models.Infirmier> infirmiersSelectionnes = new java.util.HashSet<>();

        cbServices.setOnAction(e -> {
            boxInfirmiers.getChildren().clear(); 
            String service = cbServices.getValue();
            
            tousInfirmiers.filtered(i -> i.getService().equals(service)).forEach(inf -> {
                javafx.scene.control.CheckBox checkBox = new javafx.scene.control.CheckBox(inf.getNom() + " " + inf.getPrenom());
                checkBox.setStyle("-fx-font-size: 13px; -fx-cursor: hand; -fx-text-fill: #2c3e50;");
                checkBox.setSelected(infirmiersSelectionnes.contains(inf)); 
                
                checkBox.setOnAction(ev -> {
                    if (checkBox.isSelected()) infirmiersSelectionnes.add(inf);
                    else infirmiersSelectionnes.remove(inf);
                });
                boxInfirmiers.getChildren().add(checkBox);
            });
        });

        // ==========================================
        // 4. DATE, HEURE & MOTIF
        // ==========================================
        Label lblDateHeure = new Label("Date & Heure");
        lblDateHeure.setStyle(styleLabel);

        javafx.scene.control.DatePicker dpDate = new javafx.scene.control.DatePicker();
        dpDate.setPromptText("Date");
        dpDate.setMaxWidth(Double.MAX_VALUE);
        dpDate.getStyleClass().add("form-input-clean");

        ComboBox<String> cbHeures = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(
            "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
            "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30"
        ));
        cbHeures.setPromptText("Heure");
        cbHeures.setMaxWidth(Double.MAX_VALUE);
        cbHeures.getStyleClass().add("form-input-clean");

        javafx.scene.layout.HBox ligneDateHeure = new javafx.scene.layout.HBox(10, dpDate, cbHeures);
        dpDate.prefWidthProperty().bind(ligneDateHeure.widthProperty().multiply(0.6));
        cbHeures.prefWidthProperty().bind(ligneDateHeure.widthProperty().multiply(0.4));

        Label lblMotif = new Label("Motif de la visite");
        lblMotif.setStyle(styleLabel);
        
        TextField txtMotif = new TextField();
        txtMotif.setPromptText("Motif de la consultation...");
        txtMotif.getStyleClass().add("form-input-clean");

        // ==========================================
        // 5. ENREGISTREMENT (Bouton Gris Soft)
        // ==========================================
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("✓ Confirmer le rendez-vous");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        
        // Couleur Gris Soft (#7F8C8D) pour l'administration
        btnEnregistrer.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);");
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #95A5A6; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            com.hopital.models.Patient patientSelect = cbPatients.getValue();
            com.hopital.models.Medecin medecinSelect = cbMedecins.getValue();
            java.time.LocalDate date = dpDate.getValue();
            String heure = cbHeures.getValue();
            String motif = txtMotif.getText().trim();

            if (patientSelect == null || medecinSelect == null || date == null || heure == null) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setTitle("Erreur"); alerte.setHeaderText(null);
                alerte.setContentText("Veuillez sélectionner un patient, un médecin, une date et une heure.");
                alerte.showAndWait();
                return;
            }

            java.time.LocalDateTime dateHeureRdv = java.time.LocalDateTime.of(date, java.time.LocalTime.parse(heure));
            java.util.List<com.hopital.models.Infirmier> listeFinaleInfirmiers = new java.util.ArrayList<>(infirmiersSelectionnes);

            if (DatabaseHandler.ajouterRendezVous(patientSelect.getIdPatient(), medecinSelect.getIdMedecin(), dateHeureRdv, motif, listeFinaleInfirmiers)) {
                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueRendezVous());
            } else {
                System.out.println("Erreur SQL lors de l'ajout du RDV");
            }
        });

        // ==========================================
        // ASSEMBLAGE VISUEL DE LA FENÊTRE
        // ==========================================
        layout.getChildren().addAll(
            headerTitre,
            lblPatient, txtRecherchePatient, cbPatients, 
            lblMedecin, cbSpecialites, cbMedecins, 
            lblInfirmier, cbServices, scrollInfirmiers, 
            lblDateHeure, ligneDateHeure, 
            lblMotif, txtMotif, 
            spacer, btnEnregistrer
        );
        
        Scene scene = new Scene(layout, 480, 780); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }
    
    private javafx.scene.layout.VBox creerVueRendezVous() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(20);
        vue.setPadding(new javafx.geometry.Insets(40));
        vue.setStyle("-fx-background-image: url('/images/background_gris.png'); -fx-background-size: cover;");
        Button btnRetour = creerBoutonRetour();

        Label lblTitre = new Label("Agenda des Rendez-vous");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2980b9;");

        javafx.scene.layout.HBox barreOutils = new javafx.scene.layout.HBox(15);
        barreOutils.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        TextField txtRecherche = new TextField();
        txtRecherche.setPromptText("🔍 Chercher patient, médecin, infirmier.");
        txtRecherche.setPrefWidth(300);
        txtRecherche.getStyleClass().add("search-input-neon");

        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn-action-custom", "btn-modifier-outline");
        btnModifier.setMinWidth(130); 

        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn-action-custom", "btn-supprimer-outline");
        btnSupprimer.setMinWidth(135); 

        Button btnAjouter = new Button("+ RDV");
        btnAjouter.getStyleClass().addAll("btn-action-custom", "btn-ajouter-outline");
        btnAjouter.setMinWidth(100); 
        btnAjouter.setOnAction(e -> afficherFormulaireRendezVous());

        barreOutils.getChildren().addAll(btnRetour,txtRecherche, spacer, btnModifier, btnSupprimer, btnAjouter);
        // --- TABLEAU ---
        TableView<com.hopital.models.RendezVous> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<com.hopital.models.RendezVous, java.time.LocalDateTime> colDate = new TableColumn<>("Date & Heure");
        colDate.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dateHeure"));
        java.time.format.DateTimeFormatter formateur = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm");
        colDate.setCellFactory(column -> new javafx.scene.control.TableCell<com.hopital.models.RendezVous, java.time.LocalDateTime>() {
            @Override protected void updateItem(java.time.LocalDateTime item, boolean empty) {
                super.updateItem(item, empty);
                setText((empty || item == null) ? null : formateur.format(item));
            }
        });

        TableColumn<com.hopital.models.RendezVous, String> colPatient = new TableColumn<>("Patient");
        colPatient.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nomCompletPatient"));

        TableColumn<com.hopital.models.RendezVous, String> colMedecin = new TableColumn<>("Médecin");
        colMedecin.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nomCompletMedecin"));

        // NOUVELLE COLONNE : ÉQUIPE INFIRMIÈRE
        TableColumn<com.hopital.models.RendezVous, String> colInfirmiers = new TableColumn<>("Équipe Infirmière");
        colInfirmiers.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("equipeInfirmiere"));

        TableColumn<com.hopital.models.RendezVous, String> colMotif = new TableColumn<>("Motif");
        colMotif.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motif"));

        table.getColumns().addAll(colDate, colPatient, colMedecin, colInfirmiers, colMotif);

        // --- CHARGEMENT ET BARRE DE RECHERCHE INTELLIGENTE ---
        javafx.collections.ObservableList<com.hopital.models.RendezVous> listeRdv = DatabaseHandler.getTousLesRendezVous();
        javafx.collections.transformation.FilteredList<com.hopital.models.RendezVous> donneesFiltrees = new javafx.collections.transformation.FilteredList<>(listeRdv, b -> true);

        txtRecherche.textProperty().addListener((observable, ancienneValeur, nouvelleValeur) -> {
            donneesFiltrees.setPredicate(rdv -> {
                if (nouvelleValeur == null || nouvelleValeur.isEmpty()) return true;
                String motCle = nouvelleValeur.toLowerCase();
                // Cherche dans Patient OU Medecin OU Infirmiers OU Motif
                return rdv.getNomCompletPatient().toLowerCase().contains(motCle) ||
                       rdv.getNomCompletMedecin().toLowerCase().contains(motCle) ||
                       rdv.getEquipeInfirmiere().toLowerCase().contains(motCle) ||
                       (rdv.getMotif() != null && rdv.getMotif().toLowerCase().contains(motCle));
            });
        });
        table.setItems(donneesFiltrees);

        // --- ACTIONS DES BOUTONS ---
        btnSupprimer.setOnAction(e -> {
            com.hopital.models.RendezVous selection = table.getSelectionModel().getSelectedItem();
            if (selection == null) return;
            
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation de suppression"); alert.setHeaderText("Supprimer le rendez-vous ?");
            alert.setContentText("Êtes-vous sûr de vouloir annuler le rendez-vous de " + selection.getNomCompletPatient() + " ?");
            
            if (alert.showAndWait().get() == javafx.scene.control.ButtonType.OK) {
                if (DatabaseHandler.supprimerRendezVous(selection.getIdRdv())) {
                    listeRdv.remove(selection); // Met à jour le tableau en temps réel
                }
            }
        });
        
        btnModifier.setOnAction(e -> {
            com.hopital.models.RendezVous selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                // On appelle le formulaire qu'on vient de créer !
                afficherFormulaireModificationRendezVous(selection); 
            }
        });

        vue.getChildren().addAll(lblTitre, barreOutils, table);
        return vue;
    }
 // ==========================================
    // FORMULAIRE DE MODIFICATION DE RENDEZ-VOUS
    // ==========================================
    private void afficherFormulaireModificationRendezVous(com.hopital.models.RendezVous rdvAmodifier) {
        Stage stage = new Stage();
        stage.setTitle("Modifier le Rendez-vous");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        // --- 1. LE CONTENEUR PRINCIPAL ET LE FOND NOIR/GRIS ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(12);
        layout.setPadding(new javafx.geometry.Insets(20, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_noir.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE AVEC LE LOGO ET LE TITRE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        try {
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_rdv.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        Label lblTitre = new Label("Modifier le Rendez-vous");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);");
        headerTitre.getChildren().add(lblTitre);

        // Style réutilisable pour les titres de sections
        String styleLabel = "-fx-text-fill: #f8f9fa; -fx-font-weight: bold; -fx-font-size: 14px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);";

        // ==========================================
        // 1. PATIENT (Pré-rempli)
        // ==========================================
        Label lblPatient = new Label("Patient");
        lblPatient.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Patient> tousPatients = DatabaseHandler.getTousLesPatients();
        ComboBox<com.hopital.models.Patient> cbPatients = new ComboBox<>(tousPatients);
        cbPatients.setMaxWidth(Double.MAX_VALUE);
        cbPatients.getStyleClass().add("form-input-clean");
        cbPatients.setConverter(new javafx.util.StringConverter<com.hopital.models.Patient>() {
            @Override public String toString(com.hopital.models.Patient p) { return p == null ? "" : p.getNom() + " " + p.getPrenom(); }
            @Override public com.hopital.models.Patient fromString(String string) { return null; }
        });
        
        tousPatients.stream().filter(p -> p.getIdPatient() == rdvAmodifier.getIdPatient()).findFirst().ifPresent(cbPatients::setValue);

        // ==========================================
        // 2. MÉDECIN (Pré-rempli)
        // ==========================================
        Label lblMedecin = new Label("Médecin (Spécialité & Nom)");
        lblMedecin.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Medecin> tousMedecins = DatabaseHandler.getTousLesMedecins();
        java.util.List<String> listeSpecialites = tousMedecins.stream().map(com.hopital.models.Medecin::getSpecialite).distinct().collect(java.util.stream.Collectors.toList());
        ComboBox<String> cbSpecialites = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(listeSpecialites));
        cbSpecialites.setMaxWidth(Double.MAX_VALUE);
        cbSpecialites.getStyleClass().add("form-input-clean");

        ComboBox<com.hopital.models.Medecin> cbMedecins = new ComboBox<>();
        cbMedecins.setMaxWidth(Double.MAX_VALUE);
        cbMedecins.getStyleClass().add("form-input-clean");

        cbSpecialites.setOnAction(e -> {
            cbMedecins.setItems(tousMedecins.filtered(m -> m.getSpecialite().equals(cbSpecialites.getValue())));
            cbMedecins.getSelectionModel().clearSelection();
        });
        cbMedecins.setConverter(new javafx.util.StringConverter<com.hopital.models.Medecin>() {
            @Override public String toString(com.hopital.models.Medecin m) { return m == null ? "" : "Dr. " + m.getNom() + " " + m.getPrenom(); }
            @Override public com.hopital.models.Medecin fromString(String string) { return null; }
        });

        tousMedecins.stream().filter(m -> m.getIdMedecin() == rdvAmodifier.getIdMedecin()).findFirst().ifPresent(m -> {
            cbSpecialites.setValue(m.getSpecialite()); 
            cbMedecins.setValue(m); 
        });

        // ==========================================
        // 3. INFIRMIERS (Pré-cochés)
        // ==========================================
        Label lblInfirmier = new Label("Équipe Infirmière");
        lblInfirmier.setStyle(styleLabel);

        javafx.collections.ObservableList<com.hopital.models.Infirmier> tousInfirmiers = DatabaseHandler.getTousLesInfirmiers();
        java.util.List<String> listeServices = tousInfirmiers.stream().map(com.hopital.models.Infirmier::getService).distinct().collect(java.util.stream.Collectors.toList());
        ComboBox<String> cbServices = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(listeServices));
        cbServices.setMaxWidth(Double.MAX_VALUE);
        cbServices.getStyleClass().add("form-input-clean");

        javafx.scene.layout.VBox boxInfirmiers = new javafx.scene.layout.VBox(8);
        boxInfirmiers.setPadding(new javafx.geometry.Insets(10));
        boxInfirmiers.setStyle("-fx-background-color: #ffffff;");
        
        javafx.scene.control.ScrollPane scrollInfirmiers = new javafx.scene.control.ScrollPane(boxInfirmiers);
        scrollInfirmiers.setPrefHeight(100); 
        scrollInfirmiers.setFitToWidth(true);
        scrollInfirmiers.setStyle("-fx-background-color: transparent; -fx-control-inner-background: #ffffff; -fx-border-color: transparent; -fx-background-radius: 8px;");

        java.util.Set<com.hopital.models.Infirmier> infirmiersSelectionnes = new java.util.HashSet<>();
        
        java.util.List<Integer> anciensInfirmiersIds = DatabaseHandler.getIdInfirmiersPourRdv(rdvAmodifier.getIdRdv());
        tousInfirmiers.stream().filter(i -> anciensInfirmiersIds.contains(i.getIdinf())).forEach(infirmiersSelectionnes::add);

        cbServices.setOnAction(e -> {
            boxInfirmiers.getChildren().clear(); 
            tousInfirmiers.filtered(i -> i.getService().equals(cbServices.getValue())).forEach(inf -> {
                javafx.scene.control.CheckBox checkBox = new javafx.scene.control.CheckBox(inf.getNom() + " " + inf.getPrenom());
                checkBox.setStyle("-fx-font-size: 13px; -fx-cursor: hand; -fx-text-fill: #2c3e50;");
                checkBox.setSelected(infirmiersSelectionnes.contains(inf)); 
                checkBox.setOnAction(ev -> {
                    if (checkBox.isSelected()) infirmiersSelectionnes.add(inf);
                    else infirmiersSelectionnes.remove(inf);
                });
                boxInfirmiers.getChildren().add(checkBox);
            });
        });

        // ==========================================
        // 4. DATE, HEURE ET MOTIF (Pré-remplis)
        // ==========================================
        Label lblDateHeure = new Label("Date & Heure");
        lblDateHeure.setStyle(styleLabel);

        javafx.scene.control.DatePicker dpDate = new javafx.scene.control.DatePicker(rdvAmodifier.getDateHeure().toLocalDate());
        dpDate.setMaxWidth(Double.MAX_VALUE); 
        dpDate.getStyleClass().add("form-input-clean");

        ComboBox<String> cbHeures = new ComboBox<>(javafx.collections.FXCollections.observableArrayList(
            "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
            "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30"
        ));
        cbHeures.setValue(String.format("%02d:%02d", rdvAmodifier.getDateHeure().getHour(), rdvAmodifier.getDateHeure().getMinute()));
        cbHeures.setMaxWidth(Double.MAX_VALUE); 
        cbHeures.getStyleClass().add("form-input-clean");

        javafx.scene.layout.HBox ligneDateHeure = new javafx.scene.layout.HBox(10, dpDate, cbHeures);
        dpDate.prefWidthProperty().bind(ligneDateHeure.widthProperty().multiply(0.6));
        cbHeures.prefWidthProperty().bind(ligneDateHeure.widthProperty().multiply(0.4));
        
        Label lblMotif = new Label("Motif");
        lblMotif.setStyle(styleLabel);
        
        TextField txtMotif = new TextField(rdvAmodifier.getMotif());
        txtMotif.getStyleClass().add("form-input-clean");

        // ==========================================
        // 5. BOUTON ENREGISTRER (Pilule Jaune/Or)
        // ==========================================
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        
        btnEnregistrer.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);");
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #95A5A6; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #7F8C8D; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            com.hopital.models.Patient p = cbPatients.getValue();
            com.hopital.models.Medecin m = cbMedecins.getValue();
            if (p == null || m == null || dpDate.getValue() == null || cbHeures.getValue() == null) return;

            java.time.LocalDateTime nouvelleDate = java.time.LocalDateTime.of(dpDate.getValue(), java.time.LocalTime.parse(cbHeures.getValue()));
            java.util.List<com.hopital.models.Infirmier> listeFinale = new java.util.ArrayList<>(infirmiersSelectionnes);

            if (DatabaseHandler.modifierRendezVous(rdvAmodifier.getIdRdv(), p.getIdPatient(), m.getIdMedecin(), nouvelleDate, txtMotif.getText(), listeFinale)) {
                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueRendezVous()); 
            }
        });

        // ==========================================
        // ASSEMBLAGE FINAL
        // ==========================================
        layout.getChildren().addAll(
            headerTitre, 
            lblPatient, cbPatients, 
            lblMedecin, cbSpecialites, cbMedecins, 
            lblInfirmier, cbServices, scrollInfirmiers, 
            lblDateHeure, ligneDateHeure, 
            lblMotif, txtMotif, 
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 480, 780);
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene); 
        stage.show();
    }
    private javafx.scene.layout.VBox creerVueAdministrateurs() {
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(20);
        layout.setPadding(new javafx.geometry.Insets(30));
        layout.setStyle("-fx-background-image: url('/images/background_violet.png'); -fx-background-size: cover;");

        // --- EN-TÊTE : TITRE ET RECHERCHE ---
        javafx.scene.layout.HBox entete = new javafx.scene.layout.HBox(20);
        entete.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        Button btnRetour = creerBoutonRetour();

        Label titre = new Label("Gestion des Administrateurs");
        // Titre Violet Améthyste !
        titre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #8E44AD;");

        javafx.scene.layout.Region ressort = new javafx.scene.layout.Region();
        javafx.scene.layout.HBox.setHgrow(ressort, javafx.scene.layout.Priority.ALWAYS);

        // Barre de recherche Neon/Cyberpunk
        javafx.scene.layout.HBox searchBox = new javafx.scene.layout.HBox(5);
        searchBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        searchBox.getStyleClass().add("search-container");
        Label searchIcon = new Label("🔍");
        searchIcon.setStyle("-fx-text-fill: #c0b9c0;");
        TextField champRecherche = new TextField();
        champRecherche.setPromptText("Rechercher un admin...");
        champRecherche.getStyleClass().add("search-input-neon");
        champRecherche.setPrefWidth(250);
        searchBox.getChildren().addAll(searchIcon, champRecherche);

        entete.getChildren().addAll(btnRetour,titre, ressort, searchBox);

        // --- LE TABLEAU ---
        javafx.scene.control.TableView<com.hopital.models.Administrateur> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-radius: 10px; -fx-border-radius: 10px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        javafx.scene.control.TableColumn<com.hopital.models.Administrateur, String> colNom = new javafx.scene.control.TableColumn<>("Nom");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        javafx.scene.control.TableColumn<com.hopital.models.Administrateur, String> colPrenom = new javafx.scene.control.TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        javafx.scene.control.TableColumn<com.hopital.models.Administrateur, String> colEmail = new javafx.scene.control.TableColumn<>("Adresse E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        table.getColumns().addAll(colNom, colPrenom, colEmail);

        // --- CHARGEMENT DES DONNÉES & FILTRE ---
        javafx.collections.ObservableList<com.hopital.models.Administrateur> listeAdmins = DatabaseHandler.getTousLesAdministrateurs();
        javafx.collections.transformation.FilteredList<com.hopital.models.Administrateur> listeFiltree = new javafx.collections.transformation.FilteredList<>(listeAdmins, p -> true);
        table.setItems(listeFiltree);

        champRecherche.textProperty().addListener((observable, ancienneValeur, nouvelleValeur) -> {
            listeFiltree.setPredicate(admin -> {
                if (nouvelleValeur == null || nouvelleValeur.isEmpty()) return true;
                String filtre = nouvelleValeur.toLowerCase();
                return admin.getNom().toLowerCase().contains(filtre) 
                    || admin.getPrenom().toLowerCase().contains(filtre)
                    || admin.getEmail().toLowerCase().contains(filtre);
            });
        });

        // --- BOUTONS D'ACTION (En bas) ---
        javafx.scene.layout.HBox actionsBox = new javafx.scene.layout.HBox(15);
        actionsBox.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        actionsBox.setPadding(new javafx.geometry.Insets(10, 0, 0, 0));

        Button btnAjouter = new Button("+ Ajouter un Administrateur");
        btnAjouter.getStyleClass().add("btn-ajouter");
      
        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn-action", "btn-modifier");
        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn-action", "btn-supprimer");

     
        // Activer les boutons quand on clique sur une ligne
     // Activer les boutons quand on clique sur une ligne
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            // LE MOUCHARD : Ça va écrire dans la console d'Eclipse
            System.out.println("🟢 CLIC DÉTECTÉ ! Admin : " + (newSelection != null ? newSelection.getNom() : "Vide"));
            
            boolean aSelection = newSelection != null;
            btnModifier.setDisable(!aSelection);
            btnSupprimer.setDisable(!aSelection);
        });

        // Les actions des boutons (on fera les formulaires juste après)
        btnAjouter.setOnAction(e -> {
            afficherFormulaireAdmin(); 
        });
     // --- Action MODIFIER ---
        btnModifier.setOnAction(e -> {
            com.hopital.models.Administrateur adminSelectionne = table.getSelectionModel().getSelectedItem();
            if (adminSelectionne != null) {
                afficherFormulaireModificationAdmin(adminSelectionne);
            }
        });

        // --- Action SUPPRIMER avec sécurité ---
        btnSupprimer.setOnAction(e -> {
            com.hopital.models.Administrateur adminSelectionne = table.getSelectionModel().getSelectedItem();
            if (adminSelectionne != null) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                alerte.setTitle("Confirmation de suppression");
                alerte.setHeaderText("Suppression du compte Administrateur");
                alerte.setContentText("Êtes-vous sûr de vouloir supprimer définitivement le compte de " + adminSelectionne.getNom() + " ?");

                java.util.Optional<javafx.scene.control.ButtonType> resultat = alerte.showAndWait();
                if (resultat.isPresent() && resultat.get() == javafx.scene.control.ButtonType.OK) {
                    if (DatabaseHandler.supprimerAdministrateur(adminSelectionne.getIdAdmin())) {
                        rootDashboard.setCenter(creerVueAdministrateurs()); // Rafraîchit le tableau
                    }
                }
            }
        });

        actionsBox.getChildren().addAll(btnAjouter, btnModifier, btnSupprimer);
        
        // Assemblage final
        layout.getChildren().addAll(entete, table, actionsBox);
        return layout;
    }
    private void afficherFormulaireAdmin() {
        Stage stage = new Stage();
        stage.setTitle("Ajouter un Administrateur");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 
        

        // --- 1. LE CONTENEUR PRINCIPAL (Fond Violet/Gris) ---
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_violet.png'); -fx-background-size: cover;");

        // --- 2. L'EN-TÊTE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        try {
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_admin.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        Label lblTitre = new Label("Nouvel Admin");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);");
        headerTitre.getChildren().add(lblTitre);

        // --- 3. CATÉGORIE : IDENTITÉ ---
        Label lblIdentite = new Label("Identité du Superviseur");
        lblIdentite.setStyle("-fx-text-fill: #2c3e50; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom de famille");
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV);
        });

        TextField txtPrenom = new TextField();
        txtPrenom.setPromptText("Prénom");
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV);
        });

        // --- 4. CATÉGORIE : AUTHENTIFICATION ---
        Label lblAuth = new Label("Authentification & Accès");
        lblAuth.setStyle("-fx-text-fill: #2c3e50; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");

        TextField txtEmail = new TextField(); 
        txtEmail.setPromptText("Adresse e-mail (@hopital.com)"); 
        txtEmail.getStyleClass().add("form-input-clean");

        // LA NOUVEAUTÉ : Le champ de mot de passe (les caractères sont cachés)
        javafx.scene.control.PasswordField txtMdp = new javafx.scene.control.PasswordField();
        txtMdp.setPromptText("Créer un mot de passe sécurisé");
        txtMdp.getStyleClass().add("form-input-clean");

        // --- 5. LE BOUTON D'ENREGISTREMENT (Violet) ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Créer le compte Administrateur");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setStyle("-fx-background-color: #8E44AD; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #9B59B6; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #8E44AD; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            String mdp = txtMdp.getText().trim();

            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || email.isEmpty() || mdp.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez remplir tous les champs de sécurité.");
                alerte.show();
                return; 
            }

            // Vérification stricte du domaine email pour les admins
            if (!email.endsWith("@hopital.com")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Niveau d'accès refusé : Les administrateurs doivent utiliser une adresse @hopital.com");
                alerte.show();
                return; 
            }

            if (mdp.length() < 6) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Le mot de passe est trop faible (minimum 6 caractères).");
                alerte.show();
                return;
            }
            
            if (DatabaseHandler.ajouterAdministrateur(txtNom.getText(), txtPrenom.getText(), email, mdp)) {
                stage.close();
                // On met à jour la vue des admins !
                // (Assure-toi que la méthode 'creerVueAdministrateurs' s'appelle bien comme ça chez toi)
                if (rootDashboard != null) {
                    // Cette ligne rafraîchit le tableau après l'ajout :
                    rootDashboard.setCenter(creerVueAdministrateurs()); 
                }
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Erreur : Cet e-mail est peut-être déjà utilisé par un autre administrateur.");
                alerte.showAndWait();
            }
        });

        layout.getChildren().addAll(
        		headerTitre, 
            lblIdentite, txtNom, txtPrenom, 
            lblAuth, txtEmail, txtMdp, 
            spacer, btnEnregistrer
        );

        Scene scene = new Scene(layout, 450, 600); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }
    private void afficherFormulaireModificationAdmin(com.hopital.models.Administrateur admin) {
        Stage stage = new Stage();
        stage.setTitle("Modifier l'Administrateur");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL); 

        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(15); 
        layout.setPadding(new javafx.geometry.Insets(25, 40, 25, 40));
        layout.getStyleClass().clear();
        layout.getStyleClass().add("form-fenetre_photo");
        layout.setStyle("-fx-background-image: url('/images/back_formulaire_violet.png'); -fx-background-size: cover;");
        // --- EN-TÊTE ---
        // --- 2. L'EN-TÊTE ---
        javafx.scene.layout.HBox headerTitre = new javafx.scene.layout.HBox(15);
        headerTitre.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        headerTitre.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        try {
            javafx.scene.image.ImageView iconeFormulaire = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/icon_admin.png")));
            iconeFormulaire.setFitWidth(40);
            iconeFormulaire.setFitHeight(40);
            headerTitre.getChildren().add(iconeFormulaire);
        } catch (Exception ex) { System.out.println("Logo non trouvé."); }

        Label lblTitre = new Label("Modifier Admin");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 5, 0, 0, 0);");
        headerTitre.getChildren().add(lblTitre);

        // --- CHAMPS PRÉ-REMPLIS ---
        Label lblIdentite = new Label("Identité du Superviseur");
        lblIdentite.setStyle("-fx-text-fill: #2c3e50; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");
        
        TextField txtNom = new TextField(admin.getNom());
        txtNom.getStyleClass().add("form-input-clean");
        txtNom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtNom.setText(oldV); });

        TextField txtPrenom = new TextField(admin.getPrenom());
        txtPrenom.getStyleClass().add("form-input-clean");
        txtPrenom.textProperty().addListener((obs, oldV, newV) -> { if (!newV.matches("[a-zA-ZÀ-ÿ\\s\\-']*")) txtPrenom.setText(oldV); });

        Label lblAuth = new Label("E-mail de contact");
        lblAuth.setStyle("-fx-text-fill: #2c3e50; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 10 0 0 0;");

        TextField txtEmail = new TextField(admin.getEmail()); 
        txtEmail.getStyleClass().add("form-input-clean");

        // --- BOUTON ENREGISTRER ---
        javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        Button btnEnregistrer = new Button("Enregistrer les modifications");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setStyle("-fx-background-color: #8E44AD; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);");
        
        btnEnregistrer.setOnMouseEntered(e -> btnEnregistrer.setStyle("-fx-background-color: #9B59B6; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 5);"));
        btnEnregistrer.setOnMouseExited(e -> btnEnregistrer.setStyle("-fx-background-color: #8E44AD; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 30px; -fx-padding: 12px; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 10, 0, 0, 5);"));

        btnEnregistrer.setOnAction(e -> {
            String email = txtEmail.getText().trim();
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() || email.isEmpty()) return; 

            if (!email.endsWith("@hopital.com")) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alerte.setContentText("Les administrateurs doivent utiliser une adresse @hopital.com");
                alerte.show();
                return; 
            }
            
            // On sauvegarde !
            if (DatabaseHandler.modifierAdministrateur(admin.getIdAdmin(), txtNom.getText(), txtPrenom.getText(), email)) {
                stage.close();
                if (rootDashboard != null) rootDashboard.setCenter(creerVueAdministrateurs()); // Rafraîchit
            }
        });

        layout.getChildren().addAll(headerTitre, lblIdentite, txtNom, txtPrenom, lblAuth, txtEmail, spacer, btnEnregistrer);

        Scene scene = new Scene(layout, 450, 500); 
        try { scene.getStylesheets().add(getClass().getResource("/css/splash.css").toExternalForm()); } catch (Exception ex) {}
        stage.setScene(scene);
        stage.show();
    }

    private javafx.scene.layout.VBox creerVueAccueil() {
        javafx.scene.layout.VBox layout = new javafx.scene.layout.VBox(30); // Espacement ajusté
        layout.setPadding(new javafx.geometry.Insets(30, 40, 30, 40));
        
        // Ton fond orange
        layout.setStyle("-fx-background-image: url('/images/background_orange.png'); -fx-background-size: cover; -fx-background-position: center center;");

        // ==========================================
        // 1. EN-TÊTE ET HORLOGE
        // ==========================================
        javafx.scene.layout.BorderPane enTete = new javafx.scene.layout.BorderPane();
        javafx.scene.layout.VBox zoneTextes = new javafx.scene.layout.VBox(5);
        Label lblTitre = new Label("Vue d'ensemble");
        lblTitre.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #d35400; -fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.7), 5, 0, 0, 0);");
        Label lblSousTitre = new Label("Bienvenue sur le système de gestion. Cliquez sur une carte pour voir les détails.");
        lblSousTitre.setStyle("-fx-font-size: 16px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");
        zoneTextes.getChildren().addAll(lblTitre, lblSousTitre);

        Label lblHorloge = new Label();
        lblHorloge.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50; -fx-background-color: rgba(255, 255, 255, 0.9); -fx-padding: 15px 25px; -fx-background-radius: 10px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5); -fx-alignment: center; -fx-text-alignment: center;");
        javafx.animation.Timeline clock = new javafx.animation.Timeline(new javafx.animation.KeyFrame(javafx.util.Duration.ZERO, e -> {
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss\ndd/MM/yyyy");
            lblHorloge.setText(now.format(formatter));
        }), new javafx.animation.KeyFrame(javafx.util.Duration.seconds(1)));
        clock.setCycleCount(javafx.animation.Animation.INDEFINITE);
        clock.play();
        enTete.setLeft(zoneTextes);
        enTete.setRight(lblHorloge);

        // ==========================================
        // 2. LES CARTES (Chiffres réels depuis SQL)
        // ==========================================
        int nbPatients = DatabaseHandler.compterPatients();
        int nbMedecins = DatabaseHandler.compterMedecins();
        int nbInfirmiers = DatabaseHandler.compterInfirmiers();
        int nbRdv = DatabaseHandler.compterRendezVous();

        javafx.scene.layout.HBox ligneCartes = new javafx.scene.layout.HBox(25); 
        ligneCartes.setAlignment(javafx.geometry.Pos.CENTER); 

        javafx.scene.layout.VBox cartePatients = creerCarteStatistique("Total Patients", String.valueOf(nbPatients), "🤒", "#00A97F", () -> rootDashboard.setCenter(creerVuePatients())); 
        javafx.scene.layout.VBox carteMedecins = creerCarteStatistique("Médecins Actifs", String.valueOf(nbMedecins), "👨‍⚕️", "#2980b9", () -> rootDashboard.setCenter(creerVueMedecins())); 
        javafx.scene.layout.VBox carteInfirmiers = creerCarteStatistique("Équipe Infirmière", String.valueOf(nbInfirmiers), "💉", "#f39c12", () -> rootDashboard.setCenter(creerVueInfirmiers())); 
        javafx.scene.layout.VBox carteRdv = creerCarteStatistique("Rendez-vous", String.valueOf(nbRdv), "📅", "#7F8C8D", () -> rootDashboard.setCenter(creerVueRendezVous())); 

        ligneCartes.getChildren().addAll(cartePatients, carteMedecins, carteInfirmiers, carteRdv);

        // ==========================================
        // 3. NOUVEAU : LE GRAPHIQUE D'ANALYSE
        // ==========================================
        javafx.scene.layout.VBox zoneGraphique = new javafx.scene.layout.VBox(10);
        zoneGraphique.setPadding(new javafx.geometry.Insets(20));
        // On met le graphique dans une "carte" blanche avec des bords arrondis et une ombre
        zoneGraphique.setStyle("-fx-background-color: rgba(255, 255, 255, 0.95); -fx-background-radius: 15px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 5);");
        
        // Configuration des axes (X = Les catégories, Y = Les nombres)
        javafx.scene.chart.CategoryAxis axeX = new javafx.scene.chart.CategoryAxis();
        javafx.scene.chart.NumberAxis axeY = new javafx.scene.chart.NumberAxis();
        axeY.setLabel("Quantité / Effectif");

        javafx.scene.chart.BarChart<String, Number> graphiqueStats = new javafx.scene.chart.BarChart<>(axeX, axeY);
        graphiqueStats.setTitle("Analyse globale des ressources de l'Hôpital");
        graphiqueStats.setLegendVisible(false); // On cache la légende car les étiquettes en bas suffisent
        graphiqueStats.setPrefHeight(300); // Hauteur du graphique
        
        // Ajout des vraies données (On réutilise les variables int calculées plus haut !)
        javafx.scene.chart.XYChart.Series<String, Number> donnees = new javafx.scene.chart.XYChart.Series<>();
        donnees.getData().add(new javafx.scene.chart.XYChart.Data<>("Patients", nbPatients));
        donnees.getData().add(new javafx.scene.chart.XYChart.Data<>("Médecins", nbMedecins));
        donnees.getData().add(new javafx.scene.chart.XYChart.Data<>("Infirmiers", nbInfirmiers));
        donnees.getData().add(new javafx.scene.chart.XYChart.Data<>("Rendez-vous", nbRdv));

        graphiqueStats.getData().add(donnees);
        
        // Ajout du graphique dans sa carte blanche
        zoneGraphique.getChildren().add(graphiqueStats);

        // ==========================================
        // 4. ASSEMBLAGE FINAL
        // ==========================================
        layout.getChildren().addAll(enTete, ligneCartes, zoneGraphique);
        
        return layout;
    }

    // Remarque : On a ajouté un 5ème paramètre "Runnable actionClic" pour dire à la carte quelle page ouvrir
    private javafx.scene.layout.VBox creerCarteStatistique(String titre, String valeur, String icone, String couleurHex, Runnable actionClic) {
        javafx.scene.layout.VBox carte = new javafx.scene.layout.VBox(8); // Espacement légèrement réduit
        carte.setAlignment(javafx.geometry.Pos.CENTER);
        carte.setPrefWidth(210);
        carte.setPrefHeight(160);
        
        carte.setStyle("-fx-background-color: white; -fx-background-radius: 15px; -fx-border-radius: 15px; -fx-border-width: 5px 0 0 0; -fx-border-color: " + couleurHex + "; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 5);");

        Label lblIcone = new Label(icone);
        lblIcone.setStyle("-fx-font-size: 35px;");

        Label lblValeur = new Label(valeur);
        lblValeur.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: " + couleurHex + ";");

        Label lblTitre = new Label(titre);
        lblTitre.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #7f8c8d;");

        // --- NOUVEAUTÉ : Le bouton "Voir info" ---
        // Une ligne de séparation discrète
        javafx.scene.shape.Line separateur = new javafx.scene.shape.Line(0, 0, 150, 0);
        separateur.setStroke(javafx.scene.paint.Color.web("#ecf0f1"));
        separateur.setStrokeWidth(1.5);
        
        Button btnInfo = new Button("Voir info ➔");
        // Style du bouton : Transparent, mais le texte prend la couleur de la carte
        btnInfo.setStyle("-fx-background-color: transparent; -fx-text-fill: " + couleurHex + "; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;");
        
        // Effet au survol du texte
        btnInfo.setOnMouseEntered(e -> btnInfo.setStyle("-fx-background-color: transparent; -fx-text-fill: #2c3e50; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand; -fx-underline: true;"));
        btnInfo.setOnMouseExited(e -> btnInfo.setStyle("-fx-background-color: transparent; -fx-text-fill: " + couleurHex + "; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand; -fx-underline: false;"));

        // L'action au clic : ouvre la page demandée
        btnInfo.setOnAction(e -> actionClic.run());
        
        // Pour une meilleure expérience, si on clique sur la carte entière, ça ouvre aussi la page !
        carte.setOnMouseClicked(e -> actionClic.run());

        carte.getChildren().addAll(lblIcone, lblValeur, lblTitre, separateur, btnInfo);

        // Animation au survol de la carte
        carte.setOnMouseEntered(e -> {
            carte.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 15px; -fx-border-radius: 15px; -fx-border-width: 5px 0 0 0; -fx-border-color: " + couleurHex + "; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 20, 0, 0, 8); -fx-cursor: hand;");
            carte.setTranslateY(-5);
        });
        carte.setOnMouseExited(e -> {
            carte.setStyle("-fx-background-color: white; -fx-background-radius: 15px; -fx-border-radius: 15px; -fx-border-width: 5px 0 0 0; -fx-border-color: " + couleurHex + "; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 5);");
            carte.setTranslateY(0);
        });

        return carte;
    }
 // --- MÉTHODE OUTIL : CRÉER LE BOUTON RETOUR ANIMÉ ---
    private Button creerBoutonRetour() {
        Button btnRetour = new Button();

        // 1. On dessine la flèche avec ton code SVG !
        javafx.scene.shape.SVGPath iconeFleche = new javafx.scene.shape.SVGPath();
        iconeFleche.setContent("M46 20.038c0-.7-.3-1.5-.8-2.1l-16-17c-1.1-1-3.2-1.4-4.4-.3-1.2 1.1-1.2 3.3 0 4.4l11.3 11.9H3c-1.7 0-3 1.3-3 3s1.3 3 3 3h33.1l-11.3 11.9c-1 1-1.2 3.3 0 4.4 1.2 1.1 3.3.8 4.4-.3l16-17c.5-.5.8-1.1.8-1.9z");
        
        // On fait pivoter la flèche pour qu'elle pointe vers la gauche (comme dans ton CSS)
        iconeFleche.setRotate(180); 
        // On réduit un peu sa taille pour qu'elle rentre dans le cercle
        iconeFleche.setScaleX(0.35); 
        iconeFleche.setScaleY(0.35);
        
        // Couleur par défaut (Gris foncé pour s'adapter à ton fond clair)
        iconeFleche.setFill(javafx.scene.paint.Color.web("#2c3e50")); 
        btnRetour.setGraphic(iconeFleche);

        // 2. Le style du cercle (Similaire à ton CSS)
        String styleNormal = "-fx-background-color: transparent; -fx-border-color: #2c3e50; -fx-border-width: 3px; -fx-border-radius: 50%; -fx-min-width: 45px; -fx-min-height: 45px; -fx-max-width: 45px; -fx-max-height: 45px; -fx-cursor: hand;";
        String styleHover = "-fx-background-color: transparent; -fx-border-color: #96daf0; -fx-border-width: 3px; -fx-border-radius: 50%; -fx-min-width: 45px; -fx-min-height: 45px; -fx-max-width: 45px; -fx-max-height: 45px; -fx-cursor: hand;";

        btnRetour.setStyle(styleNormal);

        // 3. Les Animations au survol (La flèche change de couleur et glisse !)
        javafx.animation.TranslateTransition glissade = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(200), iconeFleche);
        
        btnRetour.setOnMouseEntered(e -> {
            btnRetour.setStyle(styleHover); // Le cercle devient bleu cyan
            iconeFleche.setFill(javafx.scene.paint.Color.web("#96daf0")); // La flèche devient bleue
            glissade.setToX(-4); // La flèche glisse vers la gauche
            glissade.play();
        });
        
        btnRetour.setOnMouseExited(e -> {
            btnRetour.setStyle(styleNormal); // Retour au gris
            iconeFleche.setFill(javafx.scene.paint.Color.web("#2c3e50"));
            glissade.setToX(0); // La flèche revient au centre
            glissade.play();
        });

        // 4. L'ACTION MAGIQUE : Retour au tableau de bord !
        btnRetour.setOnAction(e -> {
            rootDashboard.setCenter(creerVueAccueil());
        });

        return btnRetour;
    }
    /* *********************************************************************************************************
   		LA TACHE MEDECIN
   	**********************************************************************************************************/
    private void creerPageLoginMedecin(Stage primaryStage) {
        // ==========================================
        // 1. LE CONTENEUR ET LE FOND
        // ==========================================
        javafx.scene.layout.StackPane rootLogin = new javafx.scene.layout.StackPane();
        
        rootLogin.setStyle(
            "-fx-background-image: url('/images/background_bleu.png'); " + 
            "-fx-background-size: 100% 100%; " +
            "-fx-background-repeat: no-repeat;"
        );

        // ==========================================
        // 2. LE FORMULAIRE CENTRAL (CARTE)
        // ==========================================
        javafx.scene.layout.VBox carteFormulaire = new javafx.scene.layout.VBox(20);
        carteFormulaire.setAlignment(javafx.geometry.Pos.CENTER);
        carteFormulaire.setMaxWidth(400);
        carteFormulaire.setPadding(new javafx.geometry.Insets(40));
        
        carteFormulaire.setStyle(
            "-fx-background-image: url('/images/back_formulaire_bleu.png'); " + 
            "-fx-background-size: cover; " + 
            "-fx-background-radius: 30px; " + 
            "-fx-border-radius: 30px; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 20, 0, 0, 10);"
        );

        // --- A. L'En-tête ---
        Label lblIcone = new Label("👨‍⚕️");
        lblIcone.setStyle("-fx-font-size: 50px;");
        
        Label lblTitre = new Label("Espace Médecin");
        lblTitre.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #00A4D6;"); 
        
        Label lblSousTitre = new Label("Veuillez vous identifier pour accéder à votre espace.");
        lblSousTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d; -fx-text-alignment: center;");
        lblSousTitre.setWrapText(true);

        // --- B. Les Champs de Saisie ---
        String styleInput = "-fx-font-size: 15px; -fx-padding: 15px 20px; -fx-background-color: #f8f9fa; -fx-background-radius: 30px; -fx-border-radius: 30px; -fx-border-color: transparent;";

        javafx.scene.control.TextField txtEmail = new javafx.scene.control.TextField();
        txtEmail.setPromptText("E-mail");
        txtEmail.setStyle(styleInput);

        javafx.scene.control.PasswordField txtPassword = new javafx.scene.control.PasswordField();
        txtPassword.setPromptText("Mot de passe");
        txtPassword.setStyle(styleInput);

        // --- C. Mot de passe oublié ---
        Label lblOubli = new Label("Mot de passe oublié ?");
        lblOubli.setStyle("-fx-text-fill: #00A4D6; -fx-font-size: 14px; -fx-cursor: hand;");
        javafx.scene.layout.HBox conteneurOubli = new javafx.scene.layout.HBox(lblOubli);
        conteneurOubli.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        conteneurOubli.setPadding(new javafx.geometry.Insets(0, 0, 0, 10));

        // --- D. Gestion des Erreurs ---
        Label lblErreur = new Label("Identifiants incorrects !");
        lblErreur.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px; -fx-font-weight: bold;");
        lblErreur.setVisible(false);

        // --- E. Le Bouton de Connexion ---
        Button btnConnexion = new Button("Se connecter");
        btnConnexion.setMaxWidth(Double.MAX_VALUE);
        String styleBoutonNormal = "-fx-background-color: #00A4D6; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 15px 0; -fx-background-radius: 30px; -fx-cursor: hand;";
        btnConnexion.setStyle(styleBoutonNormal);

        // ====================================================================
        // 👇 L'ACTION CORRIGÉE : ELLE APPELLE TON DASHBOARD ICI !
        // ====================================================================
        btnConnexion.setOnAction(e -> {
            String email = txtEmail.getText();
            String password = txtPassword.getText();
            
            if (email.isEmpty() || password.isEmpty()) {
                lblErreur.setText("Veuillez remplir tous les champs.");
                lblErreur.setVisible(true);
            } else {
                // On vérifie dans le DatabaseHandler (renvoie id_medecin)
                int idMedecin = DatabaseHandler.verifierLoginMedecin(email, password);

                if (idMedecin != -1) {
                    lblErreur.setVisible(false);
                    System.out.println("TEST CONNEXION : Le médecin connecté a l'ID numéro " + idMedecinConnecte);
                    
                    // 1. On mémorise l'ID du médecin qui vient de se connecter
                    idMedecinConnecte = idMedecin; 
                    
                    // 2. ON APPELLE TA MÉTHODE POUR CRÉER LA PAGE DASHBOARD
                    creerPageDashboardMedecin(primaryStage);
                    
                    // 3. ON CHANGE ENFIN D'ÉCRAN
                    primaryStage.setScene(sceneDashboardMedecin); 
                    
                } else {
                    lblErreur.setText("E-mail ou mot de passe incorrect.");
                    lblErreur.setVisible(true);
                }
            }
        });

        // --- F. Liens de retour ---
        Label lblTexteRetour = new Label("Ou retour à l'accueil");
        lblTexteRetour.setStyle("-fx-text-fill: #bdc3c7; -fx-font-size: 13px;");
        Label lblRetour = new Label("← Retour");
        lblRetour.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14px; -fx-cursor: hand;");
        lblRetour.setOnMouseClicked(e -> primaryStage.setScene(sceneRoles));
        
        javafx.scene.layout.VBox zoneRetour = new javafx.scene.layout.VBox(5, lblTexteRetour, lblRetour);
        zoneRetour.setAlignment(javafx.geometry.Pos.CENTER);
        zoneRetour.setPadding(new javafx.geometry.Insets(15, 0, 0, 0));

        // Assemblage
        carteFormulaire.getChildren().addAll(lblIcone, lblTitre, lblSousTitre, txtEmail, txtPassword, conteneurOubli, lblErreur, btnConnexion, zoneRetour);
        
        Button btnRetourHaut = creerBoutonRetour();
        btnRetourHaut.setOnAction(e -> primaryStage.setScene(sceneRoles)); 
        javafx.scene.layout.StackPane.setAlignment(btnRetourHaut, javafx.geometry.Pos.TOP_LEFT);
        javafx.scene.layout.StackPane.setMargin(btnRetourHaut, new javafx.geometry.Insets(30));
        
        rootLogin.getChildren().addAll(carteFormulaire, btnRetourHaut);
        sceneLoginMedecin = new Scene(rootLogin, 1000, 700);
      
    }
 // ==========================================
    // LE GRAND TABLEAU DE BORD DU MÉDECIN
    // ==========================================
    private void creerPageDashboardMedecin(Stage primaryStage) {
        rootDashboardMedecin = new javafx.scene.layout.BorderPane();
        
        // --- 1. LE MENU LATÉRAL (SIDEBAR BLEU NUIT) ---
        javafx.scene.layout.VBox sidebar = new javafx.scene.layout.VBox(20);
        sidebar.setPadding(new javafx.geometry.Insets(20));
        sidebar.setPrefWidth(230);
        sidebar.setStyle("-fx-background-color: #2c3e50;"); // Bleu nuit très pro

        Label lblProfil = new Label("👨‍⚕️");
        lblProfil.setStyle("-fx-font-size: 60px; -fx-alignment: center;");
        Label lblBienvenue = new Label("Espace Médical");
        lblBienvenue.setStyle("-fx-font-size: 18px; -fx-text-fill: white; -fx-font-weight: bold;");
        
        javafx.scene.layout.VBox conteneurProfil = new javafx.scene.layout.VBox(5, lblProfil, lblBienvenue);
        conteneurProfil.setAlignment(javafx.geometry.Pos.CENTER);
        conteneurProfil.setPadding(new javafx.geometry.Insets(10, 0, 30, 0)); 
        
        // Boutons du menu
     // --- Les Boutons du Menu ---
        Button btnMenuPlanning = new Button("📅 Mon Planning");
        btnMenuPlanning.setMaxWidth(Double.MAX_VALUE);
        btnMenuPlanning.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-padding: 10px; -fx-cursor: hand;");

        Button btnMenuMesPatients = new Button("🤒 Mes Patients");
        btnMenuMesPatients.setMaxWidth(Double.MAX_VALUE);
        btnMenuMesPatients.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-padding: 10px; -fx-cursor: hand;");

        // 👇 LE NOUVEAU BOUTON : MES DOSSIERS (HISTORIQUE)
        Button btnMenuMesDossiers = new Button("🗂️ Mes Dossiers");
        btnMenuMesDossiers.setMaxWidth(Double.MAX_VALUE);
        btnMenuMesDossiers.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-padding: 10px; -fx-cursor: hand;");

        Button btnDeconnexion = new Button("🚪 Déconnexion");
        btnDeconnexion.setMaxWidth(Double.MAX_VALUE);
        btnDeconnexion.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10px; -fx-cursor: hand;");

        javafx.scene.layout.Region espaceVide = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(espaceVide, javafx.scene.layout.Priority.ALWAYS);

     // Ajoute btnMenuMesDossiers ici :
        sidebar.getChildren().addAll(
            conteneurProfil, 
            btnMenuPlanning, 
            btnMenuMesPatients, 
            btnMenuMesDossiers, // 👈 Ajouté ici
            espaceVide, 
            btnDeconnexion
        );
        
        // --- 2. ZONE CENTRALE (ACCUEIL) ---
        javafx.scene.layout.VBox zoneInitiale = new javafx.scene.layout.VBox(20);
        zoneInitiale.setAlignment(javafx.geometry.Pos.CENTER);
        zoneInitiale.setStyle("-fx-background-color: #f8f9fa;");
        
        Label lblHello = new Label("Bienvenue Docteur !");
        lblHello.setStyle("-fx-font-size: 35px; -fx-text-fill: #2980b9; -fx-font-weight: bold;");
        Label lblInfo = new Label("Sélectionnez une option dans le menu de gauche pour commencer.");
        lblInfo.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");
        
        zoneInitiale.getChildren().addAll(lblHello, lblInfo);

        // --- 3. ACTIONS ---
        // Quand on clique sur "Mes Patients", on ouvre le tableau !
     // Action pour le nouveau bouton
        btnMenuMesDossiers.setOnAction(e -> rootDashboardMedecin.setCenter(creerVueMesDossiers()));
        btnMenuPlanning.setOnAction(e -> rootDashboardMedecin.setCenter(creerVuePlanningMedecin()));
        btnMenuMesPatients.setOnAction(e -> rootDashboardMedecin.setCenter(creerVueMesPatients()));
        // Déconnexion
        btnDeconnexion.setOnAction(e -> {
            idMedecinConnecte = -1; // On efface la mémoire
            rootDashboardMedecin.setCenter(zoneInitiale); // On remet à zéro
            primaryStage.setScene(sceneRoles); // Retour au menu principal
        });

        // --- 4. ASSEMBLAGE ---
        rootDashboardMedecin.setLeft(sidebar);
        rootDashboardMedecin.setCenter(zoneInitiale);

        sceneDashboardMedecin = new Scene(rootDashboardMedecin, 1000, 700);
    }
 // ==========================================
    // VUE : MES PATIENTS (ESPACE MÉDECIN)
    // ==========================================

    private javafx.scene.layout.VBox creerVueMesPatients() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(20);
        vue.setPadding(new javafx.geometry.Insets(30));
        vue.setStyle("-fx-background-color: #f8f9fa;");

        // --- EN-TÊTE ---
        Label lblTitre = new Label("🤒 Mes Consultations & Équipe");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        Label lblSousTitre = new Label("Liste de vos rendez-vous et des infirmiers qui vous assistent aujourd'hui.");
        lblSousTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        // --- TABLEAU (On utilise RendezVous pour avoir l'équipe) ---
        javafx.scene.control.TableView<com.hopital.models.RendezVous> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);

        javafx.scene.control.TableColumn<com.hopital.models.RendezVous, String> colNom = new javafx.scene.control.TableColumn<>("Patient");
        colNom.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNomCompletPatient()));
        
        javafx.scene.control.TableColumn<com.hopital.models.RendezVous, String> colMotif = new javafx.scene.control.TableColumn<>("Motif de visite");
        colMotif.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motif"));

        // LA COLONNE MAGIQUE POUR LES INFIRMIERS !
        javafx.scene.control.TableColumn<com.hopital.models.RendezVous, String> colEquipe = new javafx.scene.control.TableColumn<>("Équipe Infirmière");
        colEquipe.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("equipeInfirmiere"));

        // On n'ajoute les colonnes qu'une seule fois !
        table.getColumns().addAll(colNom, colMotif, colEquipe);

        // On charge les données
        table.setItems(DatabaseHandler.getPatientsPlanifiesDuMedecin(idMedecinConnecte));

        // --- BOUTON D'ACTION ---
        Button btnOuvrirDossier = new Button("Ouvrir le Dossier Médical");
        btnOuvrirDossier.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 5px; -fx-cursor: hand;");
        
        btnOuvrirDossier.setOnAction(e -> {
            System.out.println("1. Clic détecté !");
            com.hopital.models.RendezVous rdvSelectionne = table.getSelectionModel().getSelectedItem();
            
            if (rdvSelectionne != null) {
                System.out.println("2. Rendez-vous sélectionné. ID RDV : " + rdvSelectionne.getIdRdv());
                com.hopital.models.Patient vraiPatient = DatabaseHandler.getPatientParId(rdvSelectionne.getIdPatient());
                
                if (vraiPatient != null) {
                    System.out.println("3. Vrai patient trouvé : " + vraiPatient.getNom());
                    try {
                        // C'EST ICI QU'ON APPELLE LA VUE AVEC LES 2 PARAMÈTRES
                        rootDashboardMedecin.setCenter(creerVueDossierMedical(vraiPatient, rdvSelectionne));
                        System.out.println("4. La page s'est ouverte avec succès !");
                    } catch (Exception ex) {
                        System.out.println("🚨 ERREUR GRAVE PENDANT LA CRÉATION DE LA PAGE :");
                        ex.printStackTrace(); // Ça va afficher l'erreur exacte en rouge
                    }
                } else {
                    System.out.println("🚨 ERREUR : Le patient est introuvable dans la base !");
                    javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                    alerte.setContentText("Impossible de trouver le dossier de ce patient.");
                    alerte.show();
                }
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez d'abord sélectionner une consultation dans le tableau.");
                alerte.show();
            }
        });
        javafx.scene.layout.HBox boxBoutons = new javafx.scene.layout.HBox(btnOuvrirDossier);
        boxBoutons.setAlignment(javafx.geometry.Pos.CENTER);

        vue.getChildren().addAll(lblTitre, lblSousTitre, table, boxBoutons);
        
        return vue;
        
    }
    
 // ==========================================
    // VUE : DOSSIER MÉDICAL (AVEC ANTÉCÉDENTS)
    // ==========================================
    private javafx.scene.control.SplitPane creerVueDossierMedical(com.hopital.models.Patient patient, com.hopital.models.RendezVous rdv) {
        
        javafx.scene.layout.VBox vueGauche = new javafx.scene.layout.VBox(15);
        vueGauche.setPadding(new javafx.geometry.Insets(25));
        vueGauche.setStyle("-fx-background-color: white;");

        Label lblTitre = new Label("Consultation : " + patient.getNom() + " " + patient.getPrenom());
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        Label lblInfo = new Label("Groupe Sanguin : " + patient.getGroupeSanguin() + " | Sexe : " + patient.getSexe());
        lblInfo.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

     // ==========================================
        // AFFICHAGE DES CONSTANTES VITALES
        // ==========================================
        javafx.scene.layout.HBox boxConstantes = new javafx.scene.layout.HBox(15);
        boxConstantes.setPadding(new javafx.geometry.Insets(10));
        boxConstantes.setStyle("-fx-background-color: #e8f8f5; -fx-border-color: #1abc9c; -fx-border-radius: 5; -fx-background-radius: 5;");
        
        String[] constantes = DatabaseHandler.getConstantesVitales(rdv.getIdRdv());
        
        if (constantes != null) {
            Label lblPoids = new Label("⚖️ Poids: " + constantes[0] + " kg");
            Label lblTemp = new Label("🌡️ Temp: " + constantes[1] + " °C");
            Label lblTension = new Label("🩸 Tension: " + constantes[2]);
            Label lblCoeur = new Label("❤️ Rythme: " + constantes[3] + " bpm");
            
            String styleBadge = "-fx-font-weight: bold; -fx-text-fill: #16a085; -fx-font-size: 13px;";
            lblPoids.setStyle(styleBadge); lblTemp.setStyle(styleBadge); 
            lblTension.setStyle(styleBadge); lblCoeur.setStyle(styleBadge);
            
            boxConstantes.getChildren().addAll(lblPoids, lblTemp, lblTension, lblCoeur);
        } else {
            Label lblAttente = new Label("⏳ Constantes vitales non renseignées par l'infirmier.");
            lblAttente.setStyle("-fx-text-fill: #e67e22; -fx-font-style: italic;");
            boxConstantes.getChildren().add(lblAttente);
        }

        javafx.scene.control.Separator sep = new javafx.scene.control.Separator();
        
        // ==========================================
        // NOUVEAU : DÉLÉGATION INFIRMIÈRE
        // ==========================================
        Label lblTaches = new Label("👩‍⚕️ Assigner une tâche à l'équipe :");
        lblTaches.setStyle("-fx-font-weight: bold; -fx-text-fill: #e67e22;");

        // Liste déroulante qui se remplit automatiquement avec les infirmiers du RDV
        javafx.scene.control.ComboBox<com.hopital.models.Infirmier> cbInfirmiers = new javafx.scene.control.ComboBox<>(DatabaseHandler.getInfirmiersDuRdv(rdv.getIdRdv()));
        cbInfirmiers.setPromptText("Choisir un infirmier...");
        
        // Astuce pour que la ComboBox affiche "Nom Prénom" au lieu du code bizarre de l'objet Java
        cbInfirmiers.setConverter(new javafx.util.StringConverter<com.hopital.models.Infirmier>() {
            @Override public String toString(com.hopital.models.Infirmier inf) { return inf == null ? "" : inf.getNom() + " " + inf.getPrenom(); }
            @Override public com.hopital.models.Infirmier fromString(String s) { return null; }
        });

        javafx.scene.control.TextField txtTache = new javafx.scene.control.TextField();
        txtTache.setPromptText("Ex: Prise de sang, Tension...");
        txtTache.setPrefWidth(200);

        Button btnAjouterTache = new Button("Assigner");
        btnAjouterTache.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        
        btnAjouterTache.setOnAction(e -> {
            com.hopital.models.Infirmier infChoisi = cbInfirmiers.getValue();
            String descTache = txtTache.getText();
            
            if (infChoisi != null && !descTache.isEmpty()) {
                boolean succes = DatabaseHandler.ajouterTacheInfirmiere(rdv.getIdRdv(), infChoisi.getIdinf(), descTache);
                if (succes) {
                    txtTache.clear(); // On vide la case
                    javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                    alerte.setContentText("Tâche assignée à " + infChoisi.getNom() + " avec succès !");
                    alerte.show();
                }
            } else {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Veuillez sélectionner un infirmier et écrire une tâche.");
                alerte.show();
            }
        });

        javafx.scene.layout.HBox boxTache = new javafx.scene.layout.HBox(10, cbInfirmiers, txtTache, btnAjouterTache);
        boxTache.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        boxTache.setPadding(new javafx.geometry.Insets(0, 0, 15, 0));

        // N'oublie pas d'ajouter lblTaches et boxTache dans le vueGauche.getChildren().addAll() !

        Label lblObservations = new Label("Observations / Symptômes :");
        lblObservations.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtObservations = new javafx.scene.control.TextArea();
        txtObservations.setPromptText("Saisissez les observations ici...");
        txtObservations.setPrefHeight(100);

        Label lblDiagnostic = new Label("Diagnostic :");
        lblDiagnostic.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtDiagnostic = new javafx.scene.control.TextArea();
        txtDiagnostic.setPromptText("Établissez le diagnostic...");
        txtDiagnostic.setPrefHeight(80);

        Label lblPrescription = new Label("Ordonnance / Prescription :");
        lblPrescription.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtPrescription = new javafx.scene.control.TextArea();
        txtPrescription.setPromptText("Listez les médicaments et la posologie...");
        txtPrescription.setPrefHeight(120);

        // --- BOUTONS ---
        javafx.scene.layout.HBox barreBoutons = new javafx.scene.layout.HBox(20);
        barreBoutons.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        barreBoutons.setPadding(new javafx.geometry.Insets(20, 0, 0, 0));

        Button btnRetour = new Button("⬅ Retour");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-cursor: hand;");
        btnRetour.setOnAction(e -> rootDashboardMedecin.setCenter(creerVueMesPatients()));

        Button btnConfirmer = new Button("✅ Confirmer le dossier");
        btnConfirmer.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-cursor: hand;");
        
        btnConfirmer.setOnAction(e -> {
            String obs = txtObservations.getText();
            String diag = txtDiagnostic.getText();
            String pres = txtPrescription.getText();

            if (obs.isEmpty() && diag.isEmpty() && pres.isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("Le dossier est vide !");
                alerte.show();
                return;
            }

            boolean succes = DatabaseHandler.validerDossierMedical(patient.getIdPatient(), idMedecinConnecte, obs, diag, pres);
            if (succes) {
                rootDashboardMedecin.setCenter(creerVueMesPatients());
            }
        });

        barreBoutons.getChildren().addAll(btnRetour, btnConfirmer);
        vueGauche.getChildren().addAll(lblTitre, lblInfo,sep, lblTaches, boxTache,lblObservations, txtObservations, lblDiagnostic, txtDiagnostic, lblPrescription, txtPrescription, barreBoutons);

        // =========================================================
        // PARTIE DROITE : L'HISTORIQUE (ANTÉCÉDENTS)
        // =========================================================
        javafx.scene.layout.VBox contenuHistorique = new javafx.scene.layout.VBox(15);
        contenuHistorique.setPadding(new javafx.geometry.Insets(15));
        contenuHistorique.setStyle("-fx-background-color: #f8f9fa;");

        Label lblTitreHist = new Label("🕒 Antécédents Médicaux");
        lblTitreHist.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #34495e;");
        contenuHistorique.getChildren().add(lblTitreHist);

        // On récupère la liste des anciens dossiers
        java.util.List<String[]> historique = DatabaseHandler.getHistoriquePatient(patient.getIdPatient());

        if (historique.isEmpty()) {
            Label lblVide = new Label("Aucun antécédent. C'est la première visite.");
            lblVide.setStyle("-fx-text-fill: #95a5a6; -fx-font-style: italic;");
            contenuHistorique.getChildren().add(lblVide);
        } else {
            // On crée une petite "carte" pour chaque ancien dossier
            for (String[] dos : historique) {
                javafx.scene.layout.VBox carte = new javafx.scene.layout.VBox(5);
                carte.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 15; -fx-background-radius: 10; -fx-border-color: #bdc3c7; -fx-border-radius: 10;");

                Label lblDateCard = new Label("📅 " + dos[3]);
                lblDateCard.setStyle("-fx-font-weight: bold; -fx-text-fill: #2980b9; -fx-font-size: 13px;");

                Label lblDiagCard = new Label("Diag: " + dos[1]);
                lblDiagCard.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
                lblDiagCard.setWrapText(true);

                Label lblObsCard = new Label("Obs: " + dos[0]);
                lblObsCard.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 12px;");
                lblObsCard.setWrapText(true);

                carte.getChildren().addAll(lblDateCard, lblDiagCard, lblObsCard);
                contenuHistorique.getChildren().add(carte);
            }
        }

        // On met l'historique dans un ScrollPane pour pouvoir le faire défiler si le patient a beaucoup d'archives
        javafx.scene.control.ScrollPane scrollHistorique = new javafx.scene.control.ScrollPane(contenuHistorique);
        scrollHistorique.setFitToWidth(true);
        scrollHistorique.setStyle("-fx-background-color: transparent; -fx-control-inner-background: #f8f9fa;");

        // =========================================================
        // ASSEMBLAGE DANS LE SPLITPANE
        // =========================================================
        javafx.scene.control.SplitPane splitPane = new javafx.scene.control.SplitPane();
        splitPane.getItems().addAll(vueGauche, scrollHistorique);
        
        // La partie gauche prend 65% de l'espace, la partie droite 35%
        splitPane.setDividerPositions(0.65); 

        return splitPane;
    }
 // ==========================================
    // VUE : MES DOSSIERS (HISTORIQUE / ARCHIVES)
    // ==========================================
    private javafx.scene.layout.VBox creerVueMesDossiers() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(20);
        vue.setPadding(new javafx.geometry.Insets(30));
        vue.setStyle("-fx-background-color: #f4f7f6;"); // Un gris-bleu très léger pour différencier

        // --- EN-TÊTE ---
        Label lblTitre = new Label("🗂️ Historique des Dossiers");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        Label lblSousTitre = new Label("Consultez ici les dossiers médicaux que vous avez déjà validés.");
        lblSousTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        // --- TABLEAU DES DOSSIERS TERMINÉS ---
        javafx.scene.control.TableView<com.hopital.models.Patient> tableDossiers = new javafx.scene.control.TableView<>();
        tableDossiers.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);

        javafx.scene.control.TableColumn<com.hopital.models.Patient, String> colNom = new javafx.scene.control.TableColumn<>("Patient");
        colNom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nom"));

        javafx.scene.control.TableColumn<com.hopital.models.Patient, String> colPrenom = new javafx.scene.control.TableColumn<>("Prénom");
        colPrenom.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("prenom"));

        // Plus tard, on pourra ajouter une colonne "Date de clôture" ou "Diagnostic"
        javafx.scene.control.TableColumn<com.hopital.models.Patient, String> colEmail = new javafx.scene.control.TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        tableDossiers.getColumns().addAll(colNom, colPrenom, colEmail);

        // --- CHARGEMENT DES DONNÉES ---
        // Pour l'instant, on laisse vide ou on charge une liste de test. 
        // On connectera la requête SQL "WHERE statut = 'Terminé'" à la prochaine étape.
        tableDossiers.setItems(DatabaseHandler.getDossiersTerminesDuMedecin(idMedecinConnecte));

        // --- BOUTON POUR REVOIR LE DOSSIER ---
        Button btnConsulter = new Button("📄 Voir le compte-rendu");
        btnConsulter.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-padding: 10 20; -fx-cursor: hand;");
        
        btnConsulter.setOnAction(e -> {
            com.hopital.models.Patient patientSelectionne = tableDossiers.getSelectionModel().getSelectedItem();
            
            if (patientSelectionne != null) {
                // 1. On va chercher le texte dans la base de données
                String[] contenuDossier = DatabaseHandler.getDossierArchive(patientSelectionne.getIdPatient(), idMedecinConnecte);
                
                if (contenuDossier != null) {
                    // 2. Si on a trouvé le dossier, on affiche la page d'archive !
                    rootDashboardMedecin.setCenter(creerVueDossierArchive(patientSelectionne, contenuDossier));
                } else {
                    javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                    alert.setContentText("Impossible de retrouver les détails de ce dossier.");
                    alert.show();
                }
            } else {
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alert.setContentText("Veuillez d'abord sélectionner un patient dans l'historique.");
                alert.show();
            }
        });

        javafx.scene.layout.HBox boxAction = new javafx.scene.layout.HBox(btnConsulter);
        boxAction.setAlignment(javafx.geometry.Pos.CENTER);

        vue.getChildren().addAll(lblTitre, lblSousTitre, tableDossiers, boxAction);
        return vue;
    }
 // ==========================================
    // VUE : MON PLANNING (ACCUEIL MÉDECIN)
    // ==========================================
    private javafx.scene.layout.VBox creerVuePlanningMedecin() {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(25);
        vue.setPadding(new javafx.geometry.Insets(30));
        vue.setStyle("-fx-background-color: #f8f9fa;");

        // --- TITRE ET DATE ---
        Label lblTitre = new Label("📅 Mon Planning du Jour");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        String dateAujourdhui = java.time.format.DateTimeFormatter.ofPattern("dd MMMM yyyy").format(java.time.LocalDate.now());
        Label lblDate = new Label("Aujourd'hui, le " + dateAujourdhui);
        lblDate.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");
        
        System.out.println("TEST PLANNING : Recherche des patients pour l'ID " + idMedecinConnecte);

        // --- ZONE DE STATISTIQUES (CARTES) ---
     // --- ZONE DE STATISTIQUES (CARTES) ---
        javafx.scene.layout.HBox boxStats = new javafx.scene.layout.HBox(20);
        
        // On récupère les chiffres en temps réel !
        int nbAttente = DatabaseHandler.getPatientsPlanifiesDuMedecin(idMedecinConnecte).size();
        int nbTermines = DatabaseHandler.getDossiersTerminesDuMedecin(idMedecinConnecte).size();
        int nbInfirmiers = DatabaseHandler.compterInfirmiersPourMedecin(idMedecinConnecte); // 👈 Le nouveau calcul

        // On ajoute les 3 cartes
        boxStats.getChildren().addAll(
            creerCarteStat("Patients en attente", String.valueOf(nbAttente), "#3498db"),
            creerCarteStat("Dossiers clôturés", String.valueOf(nbTermines), "#2ecc71"),
            creerCarteStat("Équipe Infirmière", String.valueOf(nbInfirmiers), "#9b59b6") // 👈 La nouvelle carte
        );

        vue.getChildren().addAll(lblTitre, lblDate, boxStats);
        return vue;
    }

    // Petite méthode utilitaire pour créer des belles cartes de stats
    private javafx.scene.layout.VBox creerCarteStat(String titre, String valeur, String couleur) {
        javafx.scene.layout.VBox carte = new javafx.scene.layout.VBox(10);
        carte.setPadding(new javafx.geometry.Insets(20));
        carte.setPrefWidth(250);
        carte.setStyle("-fx-background-color: white; -fx-background-radius: 15px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5); -fx-border-left-color: " + couleur + "; -fx-border-left-width: 5px;");

        Label lblTitre = new Label(titre);
        lblTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #95a5a6; -fx-font-weight: bold;");
        
        Label lblValeur = new Label(valeur);
        lblValeur.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: " + couleur + ";");

        carte.getChildren().addAll(lblTitre, lblValeur);
        return carte;
    }
 // ==========================================
    // VUE : DOSSIER EN LECTURE SEULE (ARCHIVES)
    // ==========================================
    private javafx.scene.layout.VBox creerVueDossierArchive(com.hopital.models.Patient patient, String[] contenuDossier) {
        javafx.scene.layout.VBox vue = new javafx.scene.layout.VBox(15);
        vue.setPadding(new javafx.geometry.Insets(25));
        vue.setStyle("-fx-background-color: white;");

        // --- EN-TÊTE ---
        Label lblTitre = new Label("Compte Rendu : " + patient.getNom() + " " + patient.getPrenom());
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label lblDate = new Label("Consultation enregistrée le : " + contenuDossier[3]);
        lblDate.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d; -fx-font-style: italic;");

        javafx.scene.control.Separator sep = new javafx.scene.control.Separator();

        // --- ZONES DE TEXTE (VERROUILLÉES) ---
        String styleZoneTexte = "-fx-control-inner-background: #f4f7f6; -fx-font-family: 'Segoe UI'; -fx-font-size: 14px;";

        Label lblObservations = new Label("Observations / Symptômes :");
        lblObservations.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtObservations = new javafx.scene.control.TextArea(contenuDossier[0]);
        txtObservations.setPrefHeight(100);
        txtObservations.setEditable(false); // 🔒 Empêche la modification
        txtObservations.setStyle(styleZoneTexte);

        Label lblDiagnostic = new Label("Diagnostic :");
        lblDiagnostic.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtDiagnostic = new javafx.scene.control.TextArea(contenuDossier[1]);
        txtDiagnostic.setPrefHeight(80);
        txtDiagnostic.setEditable(false); 
        txtDiagnostic.setStyle(styleZoneTexte);

        Label lblPrescription = new Label("Ordonnance / Prescription :");
        lblPrescription.setStyle("-fx-font-weight: bold;");
        javafx.scene.control.TextArea txtPrescription = new javafx.scene.control.TextArea(contenuDossier[2]);
        txtPrescription.setPrefHeight(120);
        txtPrescription.setEditable(false); 
        txtPrescription.setStyle(styleZoneTexte);
        
     // --- SECTION : TÂCHES INFIRMIÈRES ARCHIVÉES ---
        Label lblTitreTaches = new Label("📋 Tâches assignées à l'équipe :");
        lblTitreTaches.setStyle("-fx-font-weight: bold; -fx-margin-top: 10px;");
        
        javafx.scene.layout.VBox boxTachesArchivees = new javafx.scene.layout.VBox(10);
        boxTachesArchivees.setPadding(new javafx.geometry.Insets(10));
        boxTachesArchivees.setStyle("-fx-background-color: #fdf2e9; -fx-border-color: #e67e22; -fx-border-radius: 5;");

        // On récupère les tâches depuis la base de données
        java.util.List<String[]> listeTaches = DatabaseHandler.getTachesDossierArchive(patient.getIdPatient(), idMedecinConnecte);

        if (listeTaches.isEmpty()) {
            boxTachesArchivees.getChildren().add(new Label("Aucune tâche n'avait été assignée pour ce dossier."));
        } else {
            for (String[] t : listeTaches) {
                Label lblT = new Label("• [" + t[2] + "] : " + t[0] + " (" + t[1] + ")");
                lblT.setStyle("-fx-font-size: 13px;");
                boxTachesArchivees.getChildren().add(lblT);
            }
        }

     // --- BOUTONS (RETOUR + IMPRIMER) ---
        Button btnRetour = new Button("⬅ Retour aux archives");
        btnRetour.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-cursor: hand;");
        btnRetour.setOnAction(e -> rootDashboardMedecin.setCenter(creerVueMesDossiers()));

        // LE NOUVEAU BOUTON MAGIQUE !
        Button btnImprimer = new Button("🖨️ Imprimer l'Ordonnance");
        btnImprimer.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-cursor: hand;");
        
        btnImprimer.setOnAction(e -> {
            // On récupère le texte qui est dans la zone de prescription (qui vient du tableau contenuDossier[2])
            String textePrescription = txtPrescription.getText();
            
            if (textePrescription == null || textePrescription.trim().isEmpty()) {
                javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                alerte.setContentText("L'ordonnance est vide, rien à imprimer !");
                alerte.show();
            } else {
                // On appelle notre méthode de création de PDF !
                genererOrdonnancePDF(patient, textePrescription);
            }
        });

        javafx.scene.layout.HBox barreBoutons = new javafx.scene.layout.HBox(15, btnRetour, btnImprimer);
        barreBoutons.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        barreBoutons.setPadding(new javafx.geometry.Insets(20, 0, 0, 0));

        vue.getChildren().addAll(lblTitre, lblDate, sep, lblObservations, txtObservations, lblDiagnostic, txtDiagnostic, lblPrescription, txtPrescription, lblTitreTaches, boxTachesArchivees, barreBoutons);
        
        return vue;
    }
    
 // ==========================================
    // GÉNÉRATEUR D'ORDONNANCE PDF
    // ==========================================
    private void genererOrdonnancePDF(com.hopital.models.Patient patient, String textePrescription) {
        try {
            // 1. Nom du fichier (Il va se créer dans le dossier de ton projet)
            String nomFichier = "Ordonnance_" + patient.getNom() + "_" + patient.getPrenom() + ".pdf";
            
            com.itextpdf.text.Document document = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(nomFichier));
            
            document.open();
            
            // 2. En-tête de l'hôpital (en gras et centré)
            com.itextpdf.text.Font fontTitre = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 22, com.itextpdf.text.Font.BOLD, com.itextpdf.text.BaseColor.BLUE);
            com.itextpdf.text.Paragraph titre = new com.itextpdf.text.Paragraph("HÔPITAL MOUTAWAKIL", fontTitre);
            titre.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(titre);
            
            // 3. Informations du patient et date
            document.add(new com.itextpdf.text.Paragraph("\n---------------------------------------------------------------------------------------------------\n"));
            document.add(new com.itextpdf.text.Paragraph("Date : " + java.time.LocalDate.now().toString()));
            document.add(new com.itextpdf.text.Paragraph("Patient : " + patient.getNom() + " " + patient.getPrenom()));
            document.add(new com.itextpdf.text.Paragraph("Sexe : " + patient.getSexe() + " | Groupe sanguin : " + patient.getGroupeSanguin()));
            document.add(new com.itextpdf.text.Paragraph("---------------------------------------------------------------------------------------------------\n\n"));
            
            // 4. Le contenu de l'ordonnance
            com.itextpdf.text.Font fontSousTitre = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 16, com.itextpdf.text.Font.BOLD);
            document.add(new com.itextpdf.text.Paragraph("PRESCRIPTION MÉDICALE :\n\n", fontSousTitre));
            
            com.itextpdf.text.Paragraph prescription = new com.itextpdf.text.Paragraph(textePrescription);
            document.add(prescription);
            
            // 5. Espace signature
            document.add(new com.itextpdf.text.Paragraph("\n\n\n\n\nSignature et Cachet du Médecin :"));
            
            document.close();
            
            // Alerte de succès pour le médecin
            javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alerte.setTitle("Succès");
            alerte.setHeaderText("Impression terminée !");
            alerte.setContentText("Le fichier PDF a été généré avec succès sous le nom :\n" + nomFichier);
            alerte.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alerte.setContentText("Erreur lors de la création du PDF. Vérifiez la console.");
            alerte.show();
        }
    }
    
    // //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
 // ==========================================
    // PAGE DE CONNEXION : INFIRMIER (DESIGN MODERNE)
    // ==========================================
    private void creerPageLoginInfirmier(Stage primaryStage) {
        // --- 1. L'arrière-plan (Image verte) ---
        javafx.scene.image.Image imageFond = new javafx.scene.image.Image(getClass().getResourceAsStream("/images/background_vert.png"));
        javafx.scene.image.ImageView bgView = new javafx.scene.image.ImageView(imageFond);
        // L'image s'adapte à la taille de la fenêtre
        bgView.fitWidthProperty().bind(primaryStage.widthProperty());
        bgView.fitHeightProperty().bind(primaryStage.heightProperty());

        // --- 2. La carte du formulaire (Effet Verre / Glassmorphism) ---
        javafx.scene.layout.VBox vueLogin = new javafx.scene.layout.VBox(25);
        vueLogin.setAlignment(javafx.geometry.Pos.CENTER);
        vueLogin.setPadding(new javafx.geometry.Insets(40));
        vueLogin.setMaxWidth(400); // Taille fixe pour la carte
        vueLogin.setMaxHeight(450);
        // Fond blanc semi-transparent avec bords arrondis et ombre douce
        vueLogin.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0, 0, 10);");

        // --- Icône et Titre ---
        javafx.scene.image.ImageView iconeInfirmier = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/infirmier.png")));
        iconeInfirmier.setFitWidth(80);
        iconeInfirmier.setPreserveRatio(true);
        
        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("Espace Infirmier");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        javafx.scene.control.Label lblSousTitre = new javafx.scene.control.Label("Veuillez vous identifier");
        lblSousTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d; -fx-padding: -10 0 10 0;");

        // --- Styles modernes pour les champs ---
        String styleChamp = "-fx-background-radius: 25; -fx-padding: 12px 15px; -fx-font-size: 14px; -fx-border-radius: 25; -fx-border-color: #bdc3c7; -fx-background-color: #f8f9fa;";

        // --- Formulaire ---
        javafx.scene.control.TextField txtEmail = new javafx.scene.control.TextField();
        txtEmail.setPromptText("Adresse E-mail");
        txtEmail.setMaxWidth(300);
        txtEmail.setStyle(styleChamp);

        javafx.scene.control.PasswordField txtPassword = new javafx.scene.control.PasswordField();
        txtPassword.setPromptText("Mot de passe");
        txtPassword.setMaxWidth(300);
        txtPassword.setStyle(styleChamp);

        // --- Boutons ---
        javafx.scene.control.Button btnConnexion = new javafx.scene.control.Button("Se connecter");
        // Bouton arrondi, couleur verte moderne
        btnConnexion.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 12px 20px; -fx-background-radius: 25; -fx-cursor: hand;");
        btnConnexion.setMaxWidth(300);

        javafx.scene.control.Button btnRetour = new javafx.scene.control.Button("← Retour à l'accueil");
        btnRetour.setStyle("-fx-background-color: transparent; -fx-text-fill: #95a5a6; -fx-font-weight: bold; -fx-font-size: 13px; -fx-cursor: hand;");

        // --- Actions ---
        btnRetour.setOnAction(e -> primaryStage.setScene(sceneRoles));

        btnConnexion.setOnAction(e -> {
            System.out.println("--- DÉBUT DU TEST DE CONNEXION ---");
            String email = txtEmail.getText();
            String password = txtPassword.getText();
            System.out.println("1. Email saisi : " + email);

            try {
                com.hopital.models.Infirmier inf = DatabaseHandler.verifierLoginInfirmier(email, password);
                
                if (inf != null) {
                    System.out.println("2. Base de données OK ! ID Infirmier = " + inf.getIdinf());
                    idInfirmierConnecte = inf.getIdinf();
                    
                    System.out.println("3. Création de la page Dashboard en cours (chargement des images)...");
                    // C'est souvent ici que ça bloque si une image est introuvable !
                    javafx.scene.Scene sceneDashboard = creerPageDashboardInfirmier(primaryStage);
                    
                    System.out.println("4. Changement d'écran...");
                    primaryStage.setScene(sceneDashboard);
                    System.out.println("5. SUCCÈS ! Bienvenue sur le Dashboard.");
                } else {
                    System.out.println("2. ÉCHEC : Identifiants refusés par la base de données.");
                    new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR, "Identifiants invalides.").show();
                }
            } catch (Exception ex) {
                System.out.println("❌ ERREUR FATALE PENDANT LE CLIC :");
                ex.printStackTrace(); // Cela va écrire l'erreur exacte dans la console
            }
        });

        // On rassemble tout dans la carte
        vueLogin.getChildren().addAll(iconeInfirmier, lblTitre, lblSousTitre, txtEmail, txtPassword, btnConnexion, btnRetour);
        
        // --- 3. Le conteneur principal (StackPane superpose la carte sur l'image) ---
        javafx.scene.layout.StackPane rootLogin = new javafx.scene.layout.StackPane();
        rootLogin.getChildren().addAll(bgView, vueLogin);

        sceneLoginInfirmier = new javafx.scene.Scene(rootLogin, 1000, 700);
    }

 // ==========================================
    // DASHBOARD INFIRMIER (MENU PRINCIPAL)
    // ==============================

    private javafx.scene.Scene creerPageDashboardInfirmier(javafx.stage.Stage primaryStage) {
        javafx.scene.layout.StackPane mainStack = new javafx.scene.layout.StackPane();
        
        // --- 1. IMAGE DE FOND GLOBALE ---
        javafx.scene.image.ImageView imgBgView = new javafx.scene.image.ImageView(
            new javafx.scene.image.Image(getClass().getResourceAsStream("/images/background_vert.png"))
        );
        imgBgView.fitWidthProperty().bind(primaryStage.widthProperty());
        imgBgView.fitHeightProperty().bind(primaryStage.heightProperty());

        rootDashboardInfirmier = new javafx.scene.layout.BorderPane();
        rootDashboardInfirmier.setStyle("-fx-background-color: transparent;");

        // --- 2. MENU LATÉRAL (SIDEBAR) ---
        javafx.scene.layout.VBox sidebar = new javafx.scene.layout.VBox(15);
        sidebar.setPadding(new javafx.geometry.Insets(40, 20, 40, 20));
        sidebar.setPrefWidth(260);

        // Application de l'image de fond du menu
        javafx.scene.image.Image imgSidebar = new javafx.scene.image.Image(getClass().getResourceAsStream("/images/back_formulaire_vert.png"));
        sidebar.setBackground(new javafx.scene.layout.Background(new javafx.scene.layout.BackgroundImage(
            imgSidebar, null, null, null, new javafx.scene.layout.BackgroundSize(1.0, 1.0, true, true, false, true)
        )));
        sidebar.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 0);");

        // Titre "Espace Infirmier"
        javafx.scene.control.Label lblTitreSidebar = new javafx.scene.control.Label("Espace Infirmier");
        lblTitreSidebar.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 1, 1);");
        
        javafx.scene.layout.VBox conteneurProfil = new javafx.scene.layout.VBox(10, lblTitreSidebar);
        conteneurProfil.setAlignment(javafx.geometry.Pos.CENTER);
        conteneurProfil.setPadding(new javafx.geometry.Insets(0, 0, 40, 0));

        // --- 3. STYLES DES BOUTONS (ÉCRITURE EN VERT) ---
        
        // Style pour le bouton NON sélectionné (Texte vert clair pour être visible sur le fond)
        String styleBoutonVertClair = "-fx-background-color: transparent; " +
                                     "-fx-text-fill: #2ecc71; " + // <--- VERT ICI
                                     "-fx-font-size: 16px; -fx-font-weight: bold; " +
                                     "-fx-alignment: CENTER_LEFT; -fx-padding: 15px 20px; -fx-cursor: hand;";

        // Style pour le bouton SÉLECTIONNÉ (Fond blanc pour faire ressortir le texte vert foncé)
        String styleBoutonActifVert = "-fx-background-color: rgba(255, 255, 255, 0.9); " + // Fond blanc "verre"
                                     "-fx-text-fill: #27ae60; " + // <--- VERT FONCÉ ICI
                                     "-fx-font-size: 16px; -fx-font-weight: bold; " +
                                     "-fx-alignment: CENTER_LEFT; -fx-padding: 15px 20px; " +
                                     "-fx-background-radius: 10; -fx-border-color: #27ae60; " +
                                     "-fx-border-width: 0 0 0 5; -fx-border-radius: 5;";

        javafx.scene.control.Button btnMenuTaches = new javafx.scene.control.Button("📋  Mes Tâches");
        btnMenuTaches.setMaxWidth(Double.MAX_VALUE);
        btnMenuTaches.setStyle(styleBoutonActifVert); // Actif par défaut

        javafx.scene.control.Button btnMenuHistorique = new javafx.scene.control.Button("📂  Historique");
        btnMenuHistorique.setMaxWidth(Double.MAX_VALUE);
        btnMenuHistorique.setStyle(styleBoutonVertClair);

        javafx.scene.layout.Region espaceVide = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(espaceVide, javafx.scene.layout.Priority.ALWAYS);

        // Bouton déconnexion (On le laisse en rouge pour la sécurité)
        javafx.scene.control.Button btnDeconnexion = new javafx.scene.control.Button("🚪  Déconnexion");
        btnDeconnexion.setMaxWidth(Double.MAX_VALUE);
        btnDeconnexion.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 12; -fx-cursor: hand;");

        // --- ACTIONS ---
        btnMenuTaches.setOnAction(e -> {
            btnMenuTaches.setStyle(styleBoutonActifVert);
            btnMenuHistorique.setStyle(styleBoutonVertClair);
            rootDashboardInfirmier.setCenter(creerVueTachesInfirmier());
        });

        btnMenuHistorique.setOnAction(e -> {
            btnMenuHistorique.setStyle(styleBoutonActifVert);
            btnMenuTaches.setStyle(styleBoutonVertClair);
            rootDashboardInfirmier.setCenter(creerVueHistoriqueInfirmier());
        });

        btnDeconnexion.setOnAction(e -> {
            idInfirmierConnecte = -1; 
            primaryStage.setScene(sceneRoles); 
        });

        sidebar.getChildren().addAll(conteneurProfil, btnMenuTaches, btnMenuHistorique, espaceVide, btnDeconnexion);
        rootDashboardInfirmier.setLeft(sidebar);

        rootDashboardInfirmier.setCenter(creerVueTachesInfirmier());
        mainStack.getChildren().addAll(imgBgView, rootDashboardInfirmier);

        return new javafx.scene.Scene(mainStack, 1200, 700);
    }
 // ==========================================
    // VUE : ACCUEIL PATIENT (CONSTANTES VITALES)
    // ==========================================

    private javafx.scene.layout.HBox creerVueConstantesInfirmier() {
        javafx.scene.layout.HBox vuePrincipale = new javafx.scene.layout.HBox(30);
        vuePrincipale.setPadding(new javafx.geometry.Insets(40));
        // 1. Fond transparent pour laisser apparaître l'image de fond globale
        vuePrincipale.setStyle("-fx-background-color: transparent;");

        // =======================================
        // GAUCHE : TABLEAU DES PATIENTS
        // =======================================
        javafx.scene.layout.VBox partieGauche = new javafx.scene.layout.VBox(15);
        partieGauche.setPrefWidth(450);
        // Effet carte semi-transparente (Glassmorphism)
        partieGauche.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-padding: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");

        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("🩺 Patients du jour");
        lblTitre.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        javafx.scene.control.TableView<com.hopital.models.RendezVous> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

        javafx.scene.control.TableColumn<com.hopital.models.RendezVous, String> colNom = new javafx.scene.control.TableColumn<>("Patient");
        colNom.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNomCompletPatient()));

        javafx.scene.control.TableColumn<com.hopital.models.RendezVous, String> colMotif = new javafx.scene.control.TableColumn<>("Motif");
        colMotif.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("motif"));

        table.getColumns().addAll(colNom, colMotif);
        table.setItems(DatabaseHandler.getRdvPourInfirmier(idInfirmierConnecte)); 

        partieGauche.getChildren().addAll(lblTitre, table);

        // =======================================
        // DROITE : FORMULAIRE DES CONSTANTES
        // =======================================
        javafx.scene.layout.VBox partieDroite = new javafx.scene.layout.VBox(20);
        partieDroite.setPadding(new javafx.geometry.Insets(30));
        // Effet carte semi-transparente
        partieDroite.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");
        partieDroite.setPrefWidth(400);

        javafx.scene.control.Label lblFormTitre = new javafx.scene.control.Label("Saisie des Constantes");
        lblFormTitre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #16a085;");

        javafx.scene.control.Label lblPatientSelect = new javafx.scene.control.Label("Sélectionnez un patient dans la liste...");
        lblPatientSelect.setStyle("-fx-text-fill: #7f8c8d; -fx-font-style: italic;");

        // Style moderne pour les TextFields (Arrondis)
        String styleInputField = "-fx-background-radius: 20; -fx-padding: 10 15; -fx-border-radius: 20; -fx-border-color: #dcdde1; -fx-background-color: #fafafa; -fx-font-size: 14px;";

        javafx.scene.control.TextField txtPoids = new javafx.scene.control.TextField();
        txtPoids.setPromptText("Ex: 75"); 
        txtPoids.setStyle(styleInputField);
        
        javafx.scene.control.TextField txtTemp = new javafx.scene.control.TextField();
        txtTemp.setPromptText("Ex: 37.5"); 
        txtTemp.setStyle(styleInputField);
        
        javafx.scene.control.TextField txtTension = new javafx.scene.control.TextField();
        txtTension.setPromptText("Ex: 12/8"); 
        txtTension.setStyle(styleInputField);
        
        javafx.scene.control.TextField txtRythme = new javafx.scene.control.TextField();
        txtRythme.setPromptText("Ex: 80"); 
        txtRythme.setStyle(styleInputField);

        // Bouton moderne arrondi
        javafx.scene.control.Button btnEnregistrer = new javafx.scene.control.Button("✅ Enregistrer & Transmettre");
        btnEnregistrer.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12 20; -fx-background-radius: 25; -fx-cursor: hand; -fx-font-size: 14px;");
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);
        btnEnregistrer.setDisable(true); 

        // Événement quand on clique sur un patient dans le tableau
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                lblPatientSelect.setText("Patient : " + newSelection.getNomCompletPatient());
                lblPatientSelect.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50; -fx-font-size: 14px;");
                btnEnregistrer.setDisable(false); 
            }
        });

        // Événement du bouton Enregistrer (AVEC SÉCURITÉ OBLIGATOIRE)
        btnEnregistrer.setOnAction(e -> {
            com.hopital.models.RendezVous rdv = table.getSelectionModel().getSelectedItem();
            
            if (rdv != null) {
                if (txtPoids.getText().trim().isEmpty() || txtTemp.getText().trim().isEmpty() || 
                    txtTension.getText().trim().isEmpty() || txtRythme.getText().trim().isEmpty()) {
                    
                    javafx.scene.control.Alert alerteErreur = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                    alerteErreur.setTitle("Champs obligatoires");
                    alerteErreur.setHeaderText(null);
                    alerteErreur.setContentText("⚠️ Attention : Vous devez remplir TOUTES les constantes (Poids, Température, Tension, Rythme) avant de transmettre le patient au médecin !");
                    alerteErreur.show();
                    return; 
                }

                boolean succes = DatabaseHandler.enregistrerConstantes(rdv.getIdRdv(), txtPoids.getText(), txtTemp.getText(), txtTension.getText(), txtRythme.getText());
                
                if (succes) {
                    javafx.scene.control.Alert alerte = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                    alerte.setContentText("✅ Constantes enregistrées ! Le patient quitte la salle de triage et attend le médecin.");
                    alerte.show();
                    
                    table.setItems(DatabaseHandler.getRdvPourInfirmier(idInfirmierConnecte));
                    txtPoids.clear(); txtTemp.clear(); txtTension.clear(); txtRythme.clear();
                    lblPatientSelect.setText("Sélectionnez un patient dans la liste...");
                    lblPatientSelect.setStyle("-fx-text-fill: #7f8c8d; -fx-font-style: italic;");
                    btnEnregistrer.setDisable(true);
                }
            }
        });
        
        partieDroite.getChildren().addAll(
            lblFormTitre, lblPatientSelect, 
            new javafx.scene.control.Label("⚖️ Poids (kg) :"), txtPoids, 
            new javafx.scene.control.Label("🌡️ Température (°C) :"), txtTemp, 
            new javafx.scene.control.Label("🩸 Tension artérielle :"), txtTension, 
            new javafx.scene.control.Label("❤️ Rythme cardiaque (bpm) :"), txtRythme, 
            new javafx.scene.control.Separator(), btnEnregistrer
        );

        vuePrincipale.getChildren().addAll(partieGauche, partieDroite);
        return vuePrincipale;
    }
 // ==========================================
    // VUE : MES TÂCHES (DESIGN MODERNE TRANSPARENT)
    // ==========================================
    private javafx.scene.layout.HBox creerVueTachesInfirmier() {
        javafx.scene.layout.HBox vuePrincipale = new javafx.scene.layout.HBox(30);
        vuePrincipale.setPadding(new javafx.geometry.Insets(40));
        // 1. Fond transparent pour laisser apparaître l'image de fond globale
        vuePrincipale.setStyle("-fx-background-color: transparent;");

        // --- GAUCHE : TABLEAU ---
        javafx.scene.layout.VBox partieGauche = new javafx.scene.layout.VBox(15);
        partieGauche.setPrefWidth(550);
        // Effet carte semi-transparente (Glassmorphism)
        partieGauche.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-padding: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");

        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("📋 Mes Tâches en cours");
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        javafx.scene.control.TableView<String[]> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

        javafx.scene.control.TableColumn<String[], String> colPatient = new javafx.scene.control.TableColumn<>("Patient");
        colPatient.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[1]));

        javafx.scene.control.TableColumn<String[], String> colDesc = new javafx.scene.control.TableColumn<>("Tâche");
        colDesc.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[2]));

        table.getColumns().addAll(colPatient, colDesc);
        table.setItems(DatabaseHandler.getTachesPourInfirmier(idInfirmierConnecte));
        partieGauche.getChildren().addAll(lblTitre, table);

        // --- DROITE : FORMULAIRE MODERNE ---
        javafx.scene.layout.VBox partieDroite = new javafx.scene.layout.VBox(18);
        partieDroite.setPadding(new javafx.geometry.Insets(30));
        // Effet carte semi-transparente
        partieDroite.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");
        partieDroite.setPrefWidth(450);

        javafx.scene.control.Label lblDetailsTitre = new javafx.scene.control.Label("Détails & Constantes");
        lblDetailsTitre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #16a085;");

        // Style moderne pour les TextFields
        String styleInput = "-fx-background-radius: 20; -fx-padding: 10px 15px; -fx-border-radius: 20; -fx-border-color: #dcdde1; -fx-background-color: #fafafa;";

        javafx.scene.control.TextField txtPoids = new javafx.scene.control.TextField(); txtPoids.setPromptText("Ex: 75"); txtPoids.setStyle(styleInput);
        javafx.scene.control.TextField txtTemp = new javafx.scene.control.TextField(); txtTemp.setPromptText("Ex: 37.5"); txtTemp.setStyle(styleInput);
        javafx.scene.control.TextField txtTension = new javafx.scene.control.TextField(); txtTension.setPromptText("Ex: 12/8"); txtTension.setStyle(styleInput);
        javafx.scene.control.TextField txtRythme = new javafx.scene.control.TextField(); txtRythme.setPromptText("Ex: 80"); txtRythme.setStyle(styleInput);

        javafx.scene.control.Button btnValider = new javafx.scene.control.Button("✅ Enregistrer & Terminer la tâche");
        // Bouton vert vif, arrondi
        btnValider.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 12px; -fx-background-radius: 25; -fx-cursor: hand;");
        btnValider.setMaxWidth(Double.MAX_VALUE);

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                int idRdv = Integer.parseInt(newSel[5]);
                String[] constantes = DatabaseHandler.getConstantesVitales(idRdv);
                if (constantes != null) {
                    txtPoids.setText(constantes[0] != null ? constantes[0] : ""); txtTemp.setText(constantes[1] != null ? constantes[1] : "");
                    txtTension.setText(constantes[2] != null ? constantes[2] : ""); txtRythme.setText(constantes[3] != null ? constantes[3] : "");
                } else {
                    txtPoids.clear(); txtTemp.clear(); txtTension.clear(); txtRythme.clear();
                }
            }
        });

        btnValider.setOnAction(e -> {
            String[] selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                if (txtPoids.getText().trim().isEmpty() || txtTemp.getText().trim().isEmpty() || 
                    txtTension.getText().trim().isEmpty() || txtRythme.getText().trim().isEmpty()) {
                    new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING, "⚠️ Veuillez remplir tous les champs !").show();
                    return;
                }
                DatabaseHandler.sauvegarderConstantes(Integer.parseInt(selection[5]), txtPoids.getText(), txtTemp.getText(), txtTension.getText(), txtRythme.getText());
                DatabaseHandler.validerTache(Integer.parseInt(selection[0])); 
                table.setItems(DatabaseHandler.getTachesPourInfirmier(idInfirmierConnecte));
                txtPoids.clear(); txtTemp.clear(); txtTension.clear(); txtRythme.clear();
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION, "✅ Tâche terminée !").show();
            }
        });

        partieDroite.getChildren().addAll(
            lblDetailsTitre, 
            new javafx.scene.control.Label("⚖️ Poids (kg) :"), txtPoids, 
            new javafx.scene.control.Label("🌡️ Température (°C) :"), txtTemp, 
            new javafx.scene.control.Label("🩸 Tension :"), txtTension, 
            new javafx.scene.control.Label("❤️ Rythme (bpm) :"), txtRythme, 
            new javafx.scene.control.Separator(), btnValider
        );
        vuePrincipale.getChildren().addAll(partieGauche, partieDroite);
        
        return vuePrincipale;
    }
 // ==========================================
    // VUE : HISTORIQUE (DESIGN MODERNE)
    // ==========================================
    private javafx.scene.layout.HBox creerVueHistoriqueInfirmier() {
        javafx.scene.layout.HBox vuePrincipale = new javafx.scene.layout.HBox(30);
        vuePrincipale.setPadding(new javafx.geometry.Insets(40));
        vuePrincipale.setStyle("-fx-background-color: transparent;");

        // --- GAUCHE : TABLEAU ---
        javafx.scene.layout.VBox partieGauche = new javafx.scene.layout.VBox(15);
        partieGauche.setPrefWidth(550);

        partieGauche.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-padding: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");
        
        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("📂 Historique des tâches");
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        javafx.scene.control.TableView<String[]> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

        javafx.scene.control.TableColumn<String[], String> colDate = new javafx.scene.control.TableColumn<>("Date");
        colDate.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[4]));

        javafx.scene.control.TableColumn<String[], String> colPatient = new javafx.scene.control.TableColumn<>("Patient");
        colPatient.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[1]));

        javafx.scene.control.TableColumn<String[], String> colDesc = new javafx.scene.control.TableColumn<>("Tâche accomplie");
        colDesc.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[2]));

        table.getColumns().addAll(colDate, colPatient, colDesc);
        table.setItems(DatabaseHandler.getHistoriqueTachesInfirmier(idInfirmierConnecte));
        partieGauche.getChildren().addAll(lblTitre, table);

        // --- DROITE : FORMULAIRE MODERNE ---
        javafx.scene.layout.VBox partieDroite = new javafx.scene.layout.VBox(15);
        partieDroite.setPadding(new javafx.geometry.Insets(30));
        partieDroite.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 5);");
        partieDroite.setPrefWidth(450);

        javafx.scene.control.Label lblDetailsTitre = new javafx.scene.control.Label("Modifier les données");
        lblDetailsTitre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        String styleInput = "-fx-background-radius: 20; -fx-padding: 10px 15px; -fx-border-radius: 20; -fx-border-color: #dcdde1; -fx-background-color: #fafafa;";

        javafx.scene.control.TextField txtPoids = new javafx.scene.control.TextField(); txtPoids.setStyle(styleInput);
        javafx.scene.control.TextField txtTemp = new javafx.scene.control.TextField(); txtTemp.setStyle(styleInput);
        javafx.scene.control.TextField txtTension = new javafx.scene.control.TextField(); txtTension.setStyle(styleInput);
        javafx.scene.control.TextField txtRythme = new javafx.scene.control.TextField(); txtRythme.setStyle(styleInput);

        javafx.scene.control.Button btnModifier = new javafx.scene.control.Button("✏️ Modifier les constantes");
        btnModifier.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 25; -fx-padding: 10px; -fx-cursor: hand;");
        btnModifier.setMaxWidth(Double.MAX_VALUE);
        
        javafx.scene.control.Button btnSupprimer = new javafx.scene.control.Button("🗑️ Supprimer de l'historique");
        btnSupprimer.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 25; -fx-padding: 10px; -fx-cursor: hand;");
        btnSupprimer.setMaxWidth(Double.MAX_VALUE);

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                int idRdv = Integer.parseInt(newSel[5]);
                String[] constantes = DatabaseHandler.getConstantesVitales(idRdv);
                if (constantes != null) {
                    txtPoids.setText(constantes[0] != null ? constantes[0] : ""); txtTemp.setText(constantes[1] != null ? constantes[1] : "");
                    txtTension.setText(constantes[2] != null ? constantes[2] : ""); txtRythme.setText(constantes[3] != null ? constantes[3] : "");
                }
            }
        });

        btnModifier.setOnAction(e -> {
            String[] selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                DatabaseHandler.modifierConstantes(Integer.parseInt(selection[5]), txtPoids.getText(), txtTemp.getText(), txtTension.getText(), txtRythme.getText());
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION, "✅ Constantes mises à jour !").show();
            }
        });

        btnSupprimer.setOnAction(e -> {
            String[] selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                DatabaseHandler.supprimerTache(Integer.parseInt(selection[0])); 
                table.setItems(DatabaseHandler.getHistoriqueTachesInfirmier(idInfirmierConnecte)); 
                txtPoids.clear(); txtTemp.clear(); txtTension.clear(); txtRythme.clear();
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION, "🗑️ Tâche supprimée.").show();
            }
        });

        partieDroite.getChildren().addAll(
            lblDetailsTitre, 
            new javafx.scene.control.Label("⚖️ Poids :"), txtPoids, 
            new javafx.scene.control.Label("🌡️ Température :"), txtTemp, 
            new javafx.scene.control.Label("🩸 Tension :"), txtTension, 
            new javafx.scene.control.Label("❤️ Rythme :"), txtRythme, 
            new javafx.scene.control.Separator(), btnModifier, btnSupprimer
        );
        vuePrincipale.getChildren().addAll(partieGauche, partieDroite);
        
        return vuePrincipale;
    }
    // /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
 // ==========================================
    // PAGE DE CONNEXION : PATIENT
    // ==========================================
 // ==========================================
    // PAGE DE CONNEXION : PATIENT (DESIGN VIOLET)
    // ==========================================
    private void creerPageLoginPatient(javafx.stage.Stage primaryStage) {
        // 1. L'arrière-plan (Image médicale verte)
        javafx.scene.image.Image imageFond = new javafx.scene.image.Image(getClass().getResourceAsStream("/images/background_violet.png"));
        javafx.scene.image.ImageView bgView = new javafx.scene.image.ImageView(imageFond);
        bgView.fitWidthProperty().bind(primaryStage.widthProperty());
        bgView.fitHeightProperty().bind(primaryStage.heightProperty());

        // 2. La carte du formulaire (Glassmorphism)
        javafx.scene.layout.VBox vueLogin = new javafx.scene.layout.VBox(25);
        vueLogin.setAlignment(javafx.geometry.Pos.CENTER);
        vueLogin.setPadding(new javafx.geometry.Insets(40));
        vueLogin.setMaxWidth(400); 
        vueLogin.setMaxHeight(500);
        // Design : Fond blanc semi-transparent, bords très arrondis et ombre douce
        vueLogin.setStyle("-fx-background-color: rgba(255, 255, 255, 0.92); -fx-background-radius: 30; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 20, 0, 0, 10);");

        // --- Icône du Patient ---
        javafx.scene.image.ImageView iconePatient = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/patient.png")));
        iconePatient.setFitWidth(100); // Taille de l'icône
        iconePatient.setPreserveRatio(true);
        
        // Titres
        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("Espace Patient");
        lblTitre.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        javafx.scene.control.Label lblSousTitre = new javafx.scene.control.Label("Veuillez vous identifier");
        lblSousTitre.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d; -fx-padding: -10 0 10 0;");

        // Styles des champs de texte (Arrondis)
        String styleChamp = "-fx-background-radius: 25; -fx-padding: 12px 15px; -fx-font-size: 14px; -fx-border-radius: 25; -fx-border-color: #bdc3c7; -fx-background-color: #f8f9fa;";

        javafx.scene.control.TextField txtEmail = new javafx.scene.control.TextField();
        txtEmail.setPromptText("Adresse E-mail");
        txtEmail.setMaxWidth(300);
        txtEmail.setStyle(styleChamp);

        javafx.scene.control.PasswordField txtPassword = new javafx.scene.control.PasswordField();
        txtPassword.setPromptText("Mot de passe");
        txtPassword.setMaxWidth(300);
        txtPassword.setStyle(styleChamp);

        // --- BOUTON VIOLET ---
        javafx.scene.control.Button btnConnexion = new javafx.scene.control.Button("Se connecter");
        // Couleur Violette moderne (#8e44ad)
        btnConnexion.setStyle("-fx-background-color: #8e44ad; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 12px 20px; -fx-background-radius: 25; -fx-cursor: hand;");
        btnConnexion.setMaxWidth(300);
        
        // Effet de survol pour le bouton (devient un peu plus clair au survol)
        btnConnexion.setOnMouseEntered(e -> btnConnexion.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 12px 20px; -fx-background-radius: 25; -fx-cursor: hand;"));
        btnConnexion.setOnMouseExited(e -> btnConnexion.setStyle("-fx-background-color: #8e44ad; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-padding: 12px 20px; -fx-background-radius: 25; -fx-cursor: hand;"));

        javafx.scene.control.Button btnRetour = new javafx.scene.control.Button("← Retour à l'accueil");
        btnRetour.setStyle("-fx-background-color: transparent; -fx-text-fill: #95a5a6; -fx-font-weight: bold; -fx-font-size: 13px; -fx-cursor: hand;");

        // Actions
        btnRetour.setOnAction(e -> primaryStage.setScene(sceneRoles));

        btnConnexion.setOnAction(e -> {
            String email = txtEmail.getText();
            String password = txtPassword.getText();
            com.hopital.models.Patient patient = DatabaseHandler.verifierLoginPatient(email, password);

            if (patient != null) {
                idPatientConnecte = patient.getIdPatient(); 
                primaryStage.setScene(creerPageDashboardPatient(primaryStage, patient.getPrenom() + " " + patient.getNom())); 
            } else {
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR, "Email ou mot de passe incorrect.");
                alert.show();
            }
        });

        // On rassemble tout dans la carte
        vueLogin.getChildren().addAll(iconePatient, lblTitre, lblSousTitre, txtEmail, txtPassword, btnConnexion, btnRetour);
        
        // 3. Superposition sur l'image de fond
        javafx.scene.layout.StackPane rootLogin = new javafx.scene.layout.StackPane();
        rootLogin.getChildren().addAll(bgView, vueLogin);

        sceneLoginPatient = new javafx.scene.Scene(rootLogin, 1000, 700);
    }
 // ==========================================
    // DASHBOARD PATIENT (MENU PRINCIPAL AVEC ICÔNE)
    // ==========================================
    private javafx.scene.Scene creerPageDashboardPatient(javafx.stage.Stage primaryStage, String nomPatient) {
        javafx.scene.layout.StackPane mainStack = new javafx.scene.layout.StackPane();
        
        // Image de fond globale
        javafx.scene.image.ImageView imgBgView = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/background_violet.png")));
        imgBgView.fitWidthProperty().bind(primaryStage.widthProperty());
        imgBgView.fitHeightProperty().bind(primaryStage.heightProperty());

        rootDashboardPatient = new javafx.scene.layout.BorderPane();
        rootDashboardPatient.setStyle("-fx-background-color: transparent;");

        // Menu latéral (Sidebar)
        javafx.scene.layout.VBox sidebar = new javafx.scene.layout.VBox(15);
        sidebar.setPadding(new javafx.geometry.Insets(40, 20, 40, 20));
        sidebar.setPrefWidth(260);

        javafx.scene.image.Image imgSidebar = new javafx.scene.image.Image(getClass().getResourceAsStream("/images/back_formulaire_violet.png"));
        sidebar.setBackground(new javafx.scene.layout.Background(new javafx.scene.layout.BackgroundImage(imgSidebar, null, null, null, new javafx.scene.layout.BackgroundSize(1.0, 1.0, true, true, false, true))));
        sidebar.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 15, 0, 0, 0);");

        // --- PROFIL AVEC ICÔNE ---
        
        // 1. Chargement de l'icône patient
        //
        javafx.scene.image.ImageView imgIconePatient = new javafx.scene.image.ImageView(new javafx.scene.image.Image(getClass().getResourceAsStream("/images/patient.png")));
        imgIconePatient.setFitWidth(80); // Ajuste la taille de l'icône (ex: 80px de large)
        imgIconePatient.setPreserveRatio(true);
        imgIconePatient.setSmooth(true); // Pour un meilleur rendu

        // Titre "Espace Patient"
        javafx.scene.control.Label lblTitreSidebar = new javafx.scene.control.Label("Espace Patient");
        lblTitreSidebar.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 3, 0, 1, 1);");
        
        // Nom du patient
        javafx.scene.control.Label lblNom = new javafx.scene.control.Label(nomPatient);
        lblNom.setStyle("-fx-font-size: 14px; -fx-text-fill: #e8f8f5;");

        // 2. Création du conteneur profil en ajoutant l'icône au début
        //
        javafx.scene.layout.VBox conteneurProfil = new javafx.scene.layout.VBox(10, imgIconePatient, lblTitreSidebar, lblNom);
        conteneurProfil.setAlignment(javafx.geometry.Pos.CENTER);
        // On augmente légèrement le padding supérieur pour descendre un peu l'icône du bord de la fenêtre
        conteneurProfil.setPadding(new javafx.geometry.Insets(20, 0, 40, 0));

        // ... (le reste des styles de boutons : Écriture Verte reste inchangé) ...

        // Styles boutons (Écriture Verte)
        String styleBoutonVertClair = "-fx-background-color: transparent; -fx-text-fill: #2ecc71; -fx-font-size: 16px; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; -fx-padding: 15px 20px; -fx-cursor: hand;";
        String styleBoutonActifVert = "-fx-background-color: rgba(255, 255, 255, 0.9); -fx-text-fill: #27ae60; -fx-font-size: 16px; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; -fx-padding: 15px 20px; -fx-background-radius: 10; -fx-border-color: #27ae60; -fx-border-width: 0 0 0 5; -fx-border-radius: 5;";

        javafx.scene.control.Button btnMenuDossier = new javafx.scene.control.Button("📁  Mon Dossier");
        btnMenuDossier.setMaxWidth(Double.MAX_VALUE);
        btnMenuDossier.setStyle(styleBoutonActifVert);

        javafx.scene.control.Button btnMenuRdv = new javafx.scene.control.Button("📅  Mes Rendez-vous");
        btnMenuRdv.setMaxWidth(Double.MAX_VALUE);
        btnMenuRdv.setStyle(styleBoutonVertClair);

        javafx.scene.layout.Region espaceVide = new javafx.scene.layout.Region();
        javafx.scene.layout.VBox.setVgrow(espaceVide, javafx.scene.layout.Priority.ALWAYS);

        javafx.scene.control.Button btnDeconnexion = new javafx.scene.control.Button("🚪  Déconnexion");
        btnDeconnexion.setMaxWidth(Double.MAX_VALUE);
        btnDeconnexion.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 12; -fx-cursor: hand;");
        
     // Action du bouton "Mon Dossier"
        btnMenuDossier.setOnAction(e -> {
            btnMenuDossier.setStyle(styleBoutonActifVert); // Actif
            btnMenuRdv.setStyle(styleBoutonVertClair); // Inactif
            rootDashboardPatient.setCenter(creerVueDossierPatient());
        });

        // Et remplace la vue temporaire par défaut par "Mon Dossier"
        rootDashboardPatient.setCenter(creerVueDossierPatient());
        btnMenuRdv.setOnAction(e -> {
            btnMenuRdv.setStyle(styleBoutonActifVert); // Passe en mode sélectionné
            btnMenuDossier.setStyle(styleBoutonVertClair); // Passe en mode normal
            rootDashboardPatient.setCenter(creerVueRdvPatient()); // Affiche le tableau !
        });
        
        // Optionnel : Tu peux aussi décider d'afficher cette vue par défaut au démarrage
        rootDashboardPatient.setCenter(creerVueRdvPatient());
        // Actions
        btnDeconnexion.setOnAction(e -> {
            idPatientConnecte = -1; 
            primaryStage.setScene(sceneRoles); 
        });

        // (On ajoutera les actions des menus Dossier et Rdv plus tard)

        sidebar.getChildren().addAll(conteneurProfil, btnMenuDossier, btnMenuRdv, espaceVide, btnDeconnexion);
        rootDashboardPatient.setLeft(sidebar);

        // Vue temporaire en attendant qu'on la code
        javafx.scene.control.Label lblTemp = new javafx.scene.control.Label("Bienvenue dans votre Espace Patient !");
        lblTemp.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        rootDashboardPatient.setCenter(new javafx.scene.layout.StackPane(lblTemp));

        mainStack.getChildren().addAll(imgBgView, rootDashboardPatient);
        return new javafx.scene.Scene(mainStack, 1200, 700);
    }
    
 // ==========================================
    // VUE : MES RENDEZ-VOUS (ESPACE PATIENT)
    // ==========================================
    private javafx.scene.layout.VBox creerVueRdvPatient() {
        javafx.scene.layout.VBox vuePrincipale = new javafx.scene.layout.VBox(20);
        vuePrincipale.setPadding(new javafx.geometry.Insets(40));
        vuePrincipale.setStyle("-fx-background-color: transparent;");

        // --- Conteneur effet "Verre" ---
        javafx.scene.layout.VBox carte = new javafx.scene.layout.VBox(15);
        carte.setPadding(new javafx.geometry.Insets(30));
        carte.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);");

        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("📅 Historique de mes Rendez-vous");
        // Titre en violet foncé
        lblTitre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #8e44ad;");

        // --- Tableau ---
        javafx.scene.control.TableView<String[]> table = new javafx.scene.control.TableView<>();
        table.setColumnResizePolicy(javafx.scene.control.TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

        javafx.scene.control.TableColumn<String[], String> colDate = new javafx.scene.control.TableColumn<>("Date & Heure");
        colDate.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[0]));

        javafx.scene.control.TableColumn<String[], String> colMotif = new javafx.scene.control.TableColumn<>("Motif de la consultation");
        colMotif.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[1]));

        javafx.scene.control.TableColumn<String[], String> colStatut = new javafx.scene.control.TableColumn<>("Statut");
        colStatut.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue()[2]));

        table.getColumns().addAll(colDate, colMotif, colStatut);
        
        // On remplit le tableau avec les données du patient connecté !
        table.setItems(DatabaseHandler.getHistoriqueRdvPatient(idPatientConnecte));

        carte.getChildren().addAll(lblTitre, table);
        vuePrincipale.getChildren().add(carte);

        return vuePrincipale;
    }
    
 // ==========================================
    // VUE : MON DOSSIER MEDICAL COMPLET (PATIENT)
    // ==========================================
    private javafx.scene.layout.VBox creerVueDossierPatient() {
        javafx.scene.layout.VBox vuePrincipale = new javafx.scene.layout.VBox(25);
        vuePrincipale.setPadding(new javafx.geometry.Insets(40));
        vuePrincipale.setStyle("-fx-background-color: transparent;");

        // --- Titre de la page ---
        javafx.scene.control.Label lblTitre = new javafx.scene.control.Label("📁 Mon Dossier Médical");
        lblTitre.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // --- ON RÉCUPÈRE LES INFOS DU PATIENT ---
        com.hopital.models.Patient patient = DatabaseHandler.getPatientById(idPatientConnecte);

        // ========================================
        // CARTE 1 : INFORMATIONS PERSONNELLES
        // ========================================
        javafx.scene.layout.VBox carteInfo = new javafx.scene.layout.VBox(15);
        carteInfo.setPadding(new javafx.geometry.Insets(25));
        carteInfo.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        javafx.scene.control.Label lblTitreInfo = new javafx.scene.control.Label("👤 Mes Informations Personnelles");
        lblTitreInfo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #8e44ad;"); // Violet

        javafx.scene.layout.GridPane grilleInfo = new javafx.scene.layout.GridPane();
        grilleInfo.setHgap(40); grilleInfo.setVgap(15);

        String styleLabel = "-fx-font-size: 15px; -fx-text-fill: #7f8c8d; -fx-font-weight: bold;";
        String styleValeur = "-fx-font-size: 16px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;";

        // Création des labels pour les infos (On vérifie si c'est pas null)
        String nomComplet = (patient != null) ? patient.getPrenom() + " " + patient.getNom() : "Inconnu";
        String dateNaiss = (patient != null && patient.getDateNaissance() != null) ? patient.getDateNaissance().toString() : "Non renseignée";
        String sexe = (patient != null && patient.getSexe() != null) ? patient.getSexe() : "Non renseigné";
        String groupeSanguin = (patient != null && patient.getGroupeSanguin() != null) ? patient.getGroupeSanguin() : "Inconnu";
        String tel = (patient != null && patient.getTelephone() != null) ? patient.getTelephone() : "Non renseigné";

        ajouterLigneGrille(grilleInfo, "Nom complet :", nomComplet, 0, 0, styleLabel, styleValeur);
        ajouterLigneGrille(grilleInfo, "Date de Naissance :", dateNaiss, 0, 1, styleLabel, styleValeur);
        ajouterLigneGrille(grilleInfo, "Sexe :", sexe, 0, 2, styleLabel, styleValeur);
        ajouterLigneGrille(grilleInfo, "Groupe Sanguin :", groupeSanguin + " 🩸", 2, 0, styleLabel, "-fx-font-size: 16px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        ajouterLigneGrille(grilleInfo, "Téléphone :", tel, 2, 1, styleLabel, styleValeur);

        carteInfo.getChildren().addAll(lblTitreInfo, new javafx.scene.control.Separator(), grilleInfo);

        // ========================================
        // CARTE 2 : CONSTANTES VITALES
        // ========================================
        javafx.scene.layout.VBox carteConstantes = new javafx.scene.layout.VBox(15);
        carteConstantes.setPadding(new javafx.geometry.Insets(25));
        carteConstantes.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        javafx.scene.control.Label lblTitreConstantes = new javafx.scene.control.Label("🩺 Dernier relevé de constantes");    
        lblTitreConstantes.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #8e44ad;");

        javafx.scene.layout.GridPane grilleConst = new javafx.scene.layout.GridPane();
        grilleConst.setHgap(40); grilleConst.setVgap(15);

        String[] constantes = DatabaseHandler.getDernieresConstantesPatient(idPatientConnecte);
        String styleValeurConst = "-fx-font-size: 16px; -fx-text-fill: #2c3e50; -fx-font-weight: bold; -fx-background-color: #f0f3f5; -fx-padding: 5 10; -fx-background-radius: 5;";

        // On vérifie que la valeur existe ET qu'elle n'est pas vide pour éviter d'afficher juste "kg"
        String poids = (constantes != null && constantes[0] != null && !constantes[0].trim().isEmpty()) ? constantes[0] + " kg" : "Non renseigné";
        String temp = (constantes != null && constantes[1] != null && !constantes[1].trim().isEmpty()) ? constantes[1] + " °C" : "Non renseigné";
        String tension = (constantes != null && constantes[2] != null && !constantes[2].trim().isEmpty()) ? constantes[2] : "Non renseigné";
        String rythme = (constantes != null && constantes[3] != null && !constantes[3].trim().isEmpty()) ? constantes[3] + " bpm" : "Non renseigné";

        ajouterLigneGrille(grilleConst, "⚖️ Poids :", poids, 0, 0, styleLabel, styleValeurConst);
        ajouterLigneGrille(grilleConst, "🌡️ Température :", temp, 0, 1, styleLabel, styleValeurConst);
        ajouterLigneGrille(grilleConst, "Tension artérielle :", tension, 2, 0, styleLabel, styleValeurConst);
        ajouterLigneGrille(grilleConst, "♥ Rythme cardiaque :", rythme, 2, 1, styleLabel, styleValeurConst);
        carteConstantes.getChildren().addAll(lblTitreConstantes, new javafx.scene.control.Separator(), grilleConst);

        vuePrincipale.getChildren().addAll(lblTitre, carteInfo, carteConstantes);

        return vuePrincipale;
    }

    // Petite méthode utilitaire pour éviter de répéter du code dans la grille
    private void ajouterLigneGrille(javafx.scene.layout.GridPane grille, String texteLabel, String texteValeur, int col, int ligne, String styleLabel, String styleValeur) {
        javafx.scene.control.Label lbl = new javafx.scene.control.Label(texteLabel);
        lbl.setStyle(styleLabel);
        javafx.scene.control.Label val = new javafx.scene.control.Label(texteValeur);
        val.setStyle(styleValeur);
        grille.add(lbl, col, ligne);
        grille.add(val, col + 1, ligne);
    }
    public static void main(String[] args) {
        launch(args);
    }
}