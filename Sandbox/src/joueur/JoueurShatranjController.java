/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import Shatranj.ShatranjController;
import javafx.scene.Node;
import javafx.scene.Parent;
import variante.Echeque;
import variante.Shatranj;

/**
 *
 * @author YOUSSEF
 */

public class JoueurShatranjController {
    
    private String nom1;
    
    private String nom2;
    
    private Stage dialogStage;
    
    private JoueursController joueursController;
    
    private ShatranjController shatranjController;
    
    private Shatranj shatranj;
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @FXML
    private TextField tx1;
    
    @FXML
    private TextField tx2;
    
    @FXML
    private Label messageLabel;

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage; 
    }
    
    public void setJoueursController(JoueursController joueursController) {
        this.joueursController = joueursController;
    }
    
    public void setShatranjController(ShatranjController shatranjController) {
        this.shatranjController =shatranjController ;
    }

    @FXML
    private void handlevalider(ActionEvent event) throws IOException{ 
        
        if(isInputValid()==true){
        
            nom1=tx1.getText();
            nom2=tx2.getText();
            
            joueursController.ajouterJoueur(nom1); 
            joueursController.ajouterJoueur(nom2);
            
            shatranjController.setJoueurs(nom1,nom2); 
            
            if (shatranj != null) {
                shatranj.setBlanc(new Joueur(nom1, 1000));
                shatranj.setNoir(new Joueur(nom2, 1000));
            }
            
            messageLabel.setText("Les noms des joueurs ont été enregistrés avec succès !");
            messageLabel.setStyle("-fx-text-fill: green;");
        }
    }


    private boolean isInputValid() {
        
        String errorMessage = "";

        if (tx1.getText() == null || tx1.getText().length() == 0) {
            errorMessage += "Le nom du joueur Blanc est invalide !\n";
        }
        if (tx2.getText() == null || tx2.getText().length() == 0) {
            errorMessage += "Le nom du joueur Noir est invalide !\n";
        }

        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(dialogStage);
            alert.setTitle("Champs invalides");
            alert.setHeaderText("Veuillez corriger les champs invalides.");
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }
    
    @FXML
    private void handleRetour(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/variante/Bienvenue.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
}