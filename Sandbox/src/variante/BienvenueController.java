/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package variante;

import Echeque.EchequeControlleur;
import Shatranj.ShatranjController;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import joueur.GestionnaireJoueurs;
import joueur.JoueurController;
import joueur.JoueurShatranjController;
import joueur.JoueursController;

/**
 *
 * @author YOUSSEF
 */

public class BienvenueController {
    
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    public void jouerEchecs(ActionEvent event) {
        try {
            
            FXMLLoader joueursLoader = new FXMLLoader(getClass().getResource("/joueur/JoueursTableView.fxml"));
            Parent joueursRoot = joueursLoader.load();
            JoueursController joueursController = joueursLoader.getController();

            FXMLLoader echecsLoader = new FXMLLoader(getClass().getResource("/Echeque/Echeque.fxml"));
            Parent echecsRoot = echecsLoader.load();
            EchequeControlleur echequeControlleur = echecsLoader.getController();

            FXMLLoader dialogLoader = new FXMLLoader(getClass().getResource("/joueur/AjouterJoueur.fxml"));
            Parent dialogRoot = dialogLoader.load();
            JoueurController joueurController = dialogLoader.getController();

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.setTitle("Saisir les Joueurs");
            dialogStage.setScene(new Scene(dialogRoot));

            joueurController.setJoueursController(joueursController);
            joueurController.setEchequeController(echequeControlleur);
            joueurController.setDialogStage(dialogStage);

            dialogStage.showAndWait();

            if (!GestionnaireJoueurs.getInstance().getJoueurs().isEmpty()) {
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setTitle("Jeu d'échecs");
                stage.setScene(new Scene(echecsRoot));
                stage.show();
            } else {
                afficherMessageAlerte("Aucun joueur ajouté", "Veuillez ajouter des joueurs pour commencer le jeu.");
            }
        } catch (IOException e) {
            afficherMessageAlerte("Erreur", "Impossible de charger les fichiers nécessaires : " + e.getMessage());
        }
    }


    private void afficherMessageAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    public void jouerShatranj(ActionEvent event) throws IOException {
        try {
            
            FXMLLoader joueursLoader = new FXMLLoader(getClass().getResource("/joueur/JoueursTableView.fxml"));
            Parent joueursRoot = joueursLoader.load();
            JoueursController joueursController = joueursLoader.getController();

            FXMLLoader shatranjLoader = new FXMLLoader(getClass().getResource("/Shatranj/Shatranj.fxml"));
            Parent shatranjRoot = shatranjLoader.load();
            ShatranjController shatranjController = shatranjLoader.getController();

            FXMLLoader dialogLoader = new FXMLLoader(getClass().getResource("/joueur/AjouterJoueurShatranj.fxml"));
            Parent dialogRoot = dialogLoader.load();
            JoueurShatranjController joueurShatranjController = dialogLoader.getController();

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.setTitle("Saisir les Joueurs");
            dialogStage.setScene(new Scene(dialogRoot));

            joueurShatranjController.setJoueursController(joueursController);
            joueurShatranjController.setShatranjController(shatranjController);
            joueurShatranjController.setDialogStage(dialogStage);

            dialogStage.showAndWait();

            if (!GestionnaireJoueurs.getInstance().getJoueurs().isEmpty()) {
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setTitle("Jeu de shatranj");
                stage.setScene(new Scene(shatranjRoot));
                stage.show();
            } else {
                afficherMessageAlerte("Aucun joueur ajouté", "Veuillez ajouter des joueurs pour commencer le jeu.");
            }
        } catch (IOException e) {
            afficherMessageAlerte("Erreur", "Impossible de charger les fichiers nécessaires : " + e.getMessage());
        }
    }

    @FXML
    public void voirClassementJoueurs(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/joueur/JoueursTableView.fxml"));
        Parent root = loader.load();
        JoueursController joueursController = loader.getController();

        joueursController.initialize(null, null);

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        /*root = FXMLLoader.load(getClass().getResource("/joueur/JoueursTableView.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();*/
    }
    
     @FXML
    public void quitterApplication(ActionEvent event) {
        System.exit(0);
    }
}