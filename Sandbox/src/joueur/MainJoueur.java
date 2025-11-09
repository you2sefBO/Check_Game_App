/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package joueur;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainJoueur extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/joueur/JoueursTableView.fxml"));
            Parent root = loader.load();
            JoueursController joueursController = loader.getController();

            FXMLLoader dialogLoader = new FXMLLoader(getClass().getResource("/joueur/AjouterJoueur.fxml"));
            Parent dialogRoot = dialogLoader.load();
            JoueurController joueurController = dialogLoader.getController();

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.setTitle("Saisir les Joueurs");
            dialogStage.setScene(new Scene(dialogRoot));

            joueurController.setJoueursController(joueursController);
            joueurController.setDialogStage(dialogStage);

            dialogStage.showAndWait();

            if (!GestionnaireJoueurs.getInstance().getJoueurs().isEmpty()) {
                primaryStage.setTitle("Gestion des Joueurs");
                primaryStage.setScene(new Scene(root));
                primaryStage.show();
            } else {
                System.exit(0);
            }
            
    }

    public static void main(String[] args) {
        launch(args);
    }
}
