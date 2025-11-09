/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;

import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author YOUSSEF
 */

public class JoueursController implements Initializable {

    @FXML
    private TableColumn<Joueur, String> nomcol;
    @FXML
    private TableColumn<Joueur, Integer> scorecol;
    @FXML
    private TableView<Joueur> table;
    
    private Stage stage;
    private Scene scene;
    private Parent root;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ObservableList<Joueur> joueurs = GestionnaireJoueurs.getInstance().getJoueurs();
        nomcol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNom()));
        scorecol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getScore()).asObject());
        table.setItems(null); 
        table.setItems(joueurs);
    }
    
    public TableView<Joueur> getTable() {
        return table;
    }
    @FXML
    private void supprimerJoueur(ActionEvent event) {
        int selectedIndex = table.getSelectionModel().getSelectedIndex();

        if (selectedIndex >= 0) {
            table.getItems().remove(selectedIndex);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucune sélection");
            alert.setHeaderText("Aucun joueur sélectionné");
            alert.setContentText("Veuillez sélectionner un joueur dans la table.");
            alert.showAndWait();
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

    public void ajouterJoueur(String nom) {
        GestionnaireJoueurs.getInstance().ajouterJoueur(new Joueur(nom, 1000));
    }    
    
    public void mettreAJourScores(Joueur gagnant, Joueur perdant) {
        GestionnaireJoueurs.getInstance().mettreAJourScores(gagnant, perdant);
        table.refresh();
    }
}
