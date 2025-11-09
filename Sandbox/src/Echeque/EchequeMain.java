/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Echeque;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import joueur.GameManager;
import variante.Echeque;

/**
 *
 * @author YOUSSEF
 */
public class EchequeMain extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception{
        
        Parent root = FXMLLoader.load(getClass().getResource("/Echeque/Echeque.fxml"));
            
        Scene scene = new Scene(root);
           
        primaryStage.setTitle("Jeu d'Échecs");
        primaryStage.setScene(scene);
        primaryStage.show();
        GameManager gestionnaireDePartie = new GameManager();
        
        gestionnaireDePartie.demarrerPartie();
    }

    public static void main(String[] args) {
        launch(args); 
    }
    
}
