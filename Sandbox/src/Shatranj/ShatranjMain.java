/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Shatranj;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author YOUSSEF
 */
public class ShatranjMain extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception{
        
            Parent root = FXMLLoader.load(getClass().getResource("Shatranj.fxml"));
            
            Scene scene = new Scene(root);
           
            primaryStage.setTitle("Jeu de Shatranj");
            primaryStage.setScene(scene);
            primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); 
    }
    
}
