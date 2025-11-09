/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Shatranj;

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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import joueur.Joueur;
import piece.*;
import variante.Shatranj;

/**
 *
 * @author YOUSSEF
 */

public class ShatranjController implements Initializable{
    
    @FXML
    private GridPane plateau;
    
    @FXML
    private Label joueurActuelLabel;

    private Shatranj shatranj;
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

        this.shatranj = new Shatranj(joueur1, joueur2);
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
        
        Piece[][] echiquier = shatranj.getEchiquier();
        
        echiquier[0][7] = new Rukh(0, 7, Couleur.Blanc);
        echiquier[1][7] = new Faras(1, 7, Couleur.Blanc);
        echiquier[2][7] = new Elephant(2, 7, Couleur.Blanc);
        echiquier[3][7] = new General(3, 7, Couleur.Blanc);
        echiquier[4][7] = new Shah(4, 7, Couleur.Blanc);
        echiquier[5][7] = new Elephant(5, 7, Couleur.Blanc);
        echiquier[6][7] = new Faras(6, 7, Couleur.Blanc);
        echiquier[7][7] = new Rukh(7, 7, Couleur.Blanc);
        
        for (int i = 0; i < 8; i++) {
            echiquier[i][6] = new Baidaq(i, 6, Couleur.Blanc);
        }

        echiquier[0][0] = new Rukh(0, 0, Couleur.Noir);
        echiquier[1][0] = new Faras(1, 0, Couleur.Noir);
        echiquier[2][0] = new Elephant(2,0, Couleur.Noir);
        echiquier[3][0] = new General(3, 0, Couleur.Noir);
        echiquier[4][0] = new Shah(4,0,Couleur.Noir);
        echiquier[5][0] = new Elephant(5,0, Couleur.Noir);
        echiquier[6][0] = new Faras(6, 0, Couleur.Noir);
        echiquier[7][0] = new Rukh(7,0,Couleur.Noir);

        for (int i = 0; i < 8; i++) {
            echiquier[i][1] = new Baidaq(i, 1, Couleur.Noir);
        }

        for (int y = 2; y < 6; y++) {
            for (int x = 0; x < 8; x++) {
                shatranj.getEchiquier()[x][y] = null; 
            }
        }

        joueur1.setShah((Shah) echiquier[4][7]);
        joueur2.setShah((Shah) echiquier[4][0]);
        
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[y][x];
                Button cell = (Button) getNode(y, x, plateau);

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

        if (piece instanceof Baidaq) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_baidaq.png" : "/images/noir_baidaq.png";
        } else if (piece instanceof Shah) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_shah.png": "/images/noir_shah.png";
        } else if (piece instanceof General) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_general.png" : "/images/noir_general.png";
        } else if (piece instanceof Faras) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_faras.png" : "/images/noir_faras.png";
        } else if (piece instanceof Elephant) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_elephant.png" : "/images/noir_elephant.png";
        } else if (piece instanceof Rukh) {
            imagePath = piece.getCouleur() == Couleur.Blanc ? "/images/blanc_rukh.png" : "/images/noir_rukh.png";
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
            Piece piece = shatranj.getEchiquier()[y][x];
            System.out.println("Pièce sélectionnée : " + (piece == null ? "Aucune" : piece.getClass().getSimpleName() + " " + piece.getCouleur()));
            
            if (x1 == -1 && y1 == -1) {
                if (piece != null && piece.getCouleur() == joueurActuel.getCouleur()) {
                    x1 = x;
                    y1 = y;
                } else {
                    showAlert("Erreur", "Veuillez sélectionner une pièce de votre couleur.");
                }
            } 
            else {
                boolean mouvementValide = shatranj.deplacerPiece(y1, x1, y, x);
                
                if (mouvementValide) {
                    updateBoard(y1,x1,y,x);
                    if(shatranj.shahEnEchec(shatranj.getAdversaire().getCouleur(),shatranj.getEchiquier()))
                            {
                                changerJoueur();
                              if(!shatranj.peutSortirEchec(joueurActuel)){
                                shatranj.afficherVictoire(shatranj.getAdversaire());
                                root = FXMLLoader.load(getClass().getResource("/variante/Bienvenue.fxml"));
                                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                scene = new Scene(root);
                                stage.setScene(scene);
                                stage.show();
                                }  
                        }
                    changerJoueur();
                } else {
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
 
        Piece piece = shatranj.getEchiquier()[y1][x1];
        shatranj.getEchiquier()[y1][x1] = piece;
        shatranj.getEchiquier()[y2][x2] = null;
    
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
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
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

