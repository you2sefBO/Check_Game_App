/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Echeque;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import joueur.Joueur;
import variante.Echeque;
import piece.*;

/**
 *
 * @author YOUSSEF
 */

public class EchequeControlleur implements Initializable {

    @FXML
    private GridPane plateau;
    
    @FXML
    private Label joueurActuelLabel;

    private Echeque echeque;
    private Joueur joueur1;
    private Joueur joueur2;
    private Joueur joueurActuel;

    private Stage stage;
    private Scene scene;
    private Parent root;

    private int x1 = -1, y1 = -1; 

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (plateau == null) {
            throw new IllegalStateException("Le GridPane plateau n'est pas initialisé !");
        }
    }

    public void setJoueurs(String nomJoueur1, String nomJoueur2) {
        this.joueur1 = new Joueur(nomJoueur1, 1000);
        this.joueur2 = new Joueur(nomJoueur2, 1000);

        joueur1.setCouleur(Couleur.Blanc);
        joueur2.setCouleur(Couleur.Noir);

        this.echeque = new Echeque(joueur1, joueur2);
        this.joueurActuel = joueur1;
        joueurActuelLabel.setText("Joueur courant : " + joueurActuel.getNom());
        initPieces();
    }

    private void changerJoueur() {
        if (joueurActuel == joueur1) {
            joueurActuel = joueur2;
        } else {
            joueurActuel = joueur1;
        }
        joueurActuelLabel.setText("Joueur courant : " + joueurActuel.getNom());
    }

    private void initPieces() {
        if (echeque == null) {
             System.out.println("Echeque est null, pièces non initialisées.");
            return;
        }

        Piece[][] echiquier = echeque.getEchiquier();
        echiquier[0][7] = new Tour(0, 7, Couleur.Blanc);
        echiquier[1][7] = new Cavalier(1, 7, Couleur.Blanc);
        echiquier[2][7] = new Fou(2, 7, Couleur.Blanc);
        echiquier[3][7] = new Reine(3, 7, Couleur.Blanc);
        echiquier[4][7] = new Roi(4, 7, Couleur.Blanc);
        echiquier[5][7] = new Fou(5, 7, Couleur.Blanc);
        echiquier[6][7] = new Cavalier(6, 7, Couleur.Blanc);
        echiquier[7][7] = new Tour(7, 7, Couleur.Blanc);
        
        for (int i = 0; i < 8; i++) {
            echiquier[i][6] = new Pion(i, 6, Couleur.Blanc);
        }

        echiquier[0][0] = new Tour(0, 0, Couleur.Noir);
        echiquier[1][0] = new Cavalier(1, 0, Couleur.Noir);
        echiquier[2][0] = new Fou(2, 0, Couleur.Noir);
        echiquier[3][0] = new Reine(3, 0, Couleur.Noir);
        echiquier[4][0] = new Roi(4, 0, Couleur.Noir);
        echiquier[5][0] = new Fou(5, 0, Couleur.Noir);
        echiquier[6][0] = new Cavalier(6, 0, Couleur.Noir);
        echiquier[7][0] = new Tour(7, 0, Couleur.Noir);

        for (int i = 0; i < 8; i++) {
            echiquier[i][1] = new Pion(i, 1, Couleur.Noir);
        }
        
        for (int y = 2; y < 6; y++) {
            for (int x = 0; x < 8; x++) {
                echeque.getEchiquier()[x][y] = null; 
            }
        }

        joueur1.setRoi((Roi) echiquier[4][7]);
        joueur2.setRoi((Roi) echiquier[4][0]);
        
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[y][x];
                Button cell = (Button) getNode(y, x,plateau);

                if (cell == null) {
                    continue;
                }

                ImageView pieceImageView = (ImageView) cell.getGraphic();

                if (pieceImageView == null) {
                    pieceImageView = new ImageView();
                    pieceImageView.setFitHeight(45);
                    pieceImageView.setFitWidth(45);
                    cell.setGraphic(pieceImageView);
                }

                if (piece != null) {
                    pieceImageView.setImage(getPieceImage(piece));
                } else {
                    cell.setGraphic(null);
                }
            }
        }
    }

    private Image getPieceImage(Piece piece) {
        String imagePath = "";

        if (piece instanceof Pion) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_pion.png" : "/images/noir_pion.png";
        } else if (piece instanceof Roi) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_roi.png" : "/images/noir_roi.png";
        } else if (piece instanceof Reine) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_reine.png" : "/images/noir_reine.png";
        } else if (piece instanceof Cavalier) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_cavalier.png" : "/images/noir_cavalier.png";
        } else if (piece instanceof Fou) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_fou.png" : "/images/noir_fou.png";
        } else if (piece instanceof Tour) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_tour.png" : "/images/noir_tour.png";
        }

        InputStream stream = getClass().getResourceAsStream(imagePath);
        if (stream == null) {
            System.err.println("Image introuvable : " + imagePath);
            return null; 
        }
        return new Image(stream);
    }

    
    @FXML
    private void handleCaseClick(MouseEvent event) {
        try {
            Node clickedNode = event.getPickResult().getIntersectedNode();
            if (clickedNode == null) {
                showAlert("Erreur", "Impossible de détecter la case cliquée.");
                return;
            }

            Integer row = GridPane.getRowIndex(clickedNode);
            Integer col = GridPane.getColumnIndex(clickedNode);
            
            int x = (row == null) ? 0 : row;
            int y = (col == null) ? 0 : col;
            
            System.out.println("Case cliquée : (" + x + ", " + y + ")");
            Piece piece = echeque.getEchiquier()[y][x];
            System.out.println("Pièce sélectionnée : " + (piece == null ? "Aucune" : piece.getClass().getSimpleName() + " " + piece.getCouleur()));
            
            if (x1 == -1 && y1 == -1) {
                if (piece != null && piece.getCouleur() == joueurActuel.getCouleur()) {
                    x1 = x;
                    y1 = y;
                } else {
                    showAlert("Erreur", "Veuillez sélectionner une pièce de votre couleur.");
                }
            } else {
                boolean mouvementValide = echeque.deplacerPiece(y1, x1, y, x);
                if (mouvementValide) {
                    updateBoard(y1,x1,y,x);
                    if(echeque.roiEnEchec(echeque.getAdversaire().getCouleur(),echeque.getEchiquier()))
                            {
                              
                              if(!echeque.peutSortirEchec(echeque.getAdversaire())){
                                echeque.afficherVictoire(echeque.getAdversaire());
                                root = FXMLLoader.load(getClass().getResource("/variante/Bienvenue.fxml"));
                                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                scene = new Scene(root);
                                stage.setScene(scene);
                                stage.show();
                                }  
                        }
                        changerJoueur();
                }
                else
                {
                    showAlert("Erreur", "Ce mouvement n'est pas valide.");
                }
                x1 = -1;
                y1 = -1;
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Une exception s'est produite : " + e.getMessage());
        }
    }
    
    private void updateBoard(int y2, int x2, int y1, int x1) {
 
        Piece piece = echeque.getEchiquier()[y1][x1];
        if((x1==7 ||x1==0) && piece instanceof Pion){
                piece = new Reine(y1,x1,piece.getCouleur());
            }
        echeque.getEchiquier()[y1][x1] = piece;
        echeque.getEchiquier()[y2][x2] = null;
    
        Node oldNode = getNode(y2, x2, plateau); 
        if (oldNode instanceof Button) {
            ((Button) oldNode).setGraphic(null); 
        }

        Node newNode = getNode(y1, x1, plateau); 
        if (newNode instanceof Button) {
            ImageView pieceImageView = new ImageView(getPieceImage(piece));
            
            pieceImageView.setFitWidth(45);
            pieceImageView.setFitHeight(45);
            ((Button) newNode).setGraphic(pieceImageView); 
        }
    }

    private Node getNode(int col, int lig, GridPane gridPane) {
        for (Node node : gridPane.getChildren()) {
            Integer nodeLig = GridPane.getRowIndex(node);
            Integer nodeCol = GridPane.getColumnIndex(node);

            if (nodeLig == null) nodeLig = 0; 
            if (nodeCol == null) nodeCol = 0; 

            if (nodeLig == lig && nodeCol == col) {
            return node;
            }
        }
        return null;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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
