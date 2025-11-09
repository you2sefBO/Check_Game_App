/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package variante;

import piece.*;
import joueur.Joueur;

import java.util.List;
import java.util.LinkedList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import joueur.GestionnaireJoueurs;
import joueur.JoueursController;
import Echeque.EchequeControlleur;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public final class Echeque extends Variante {
    private final Piece[][] echiquier;
    private Joueur blanc ;
    private Joueur noir ;
    private Joueur joueurActuel;
    private LinkedList <Joueur> joueurs;

    public Echeque(Joueur blanc,Joueur noir) {
        super("Échecs classiques", 8);
        this.echiquier = new Piece[8][8];
        joueurs = new LinkedList <Joueur>();

        blanc.setCouleur(Couleur.Blanc);
        noir.setCouleur(Couleur.Noir);
        
        this.blanc = blanc;
        this.noir = noir;
        
        this.joueurActuel = blanc;
        initialiserEchiquier();
    }

    public void setBlanc(Joueur blanc) {
        this.blanc = blanc;
    }

    public void setNoir(Joueur noir) {
        this.noir = noir;
    }
    
    @Override
    public void ajouterJoueur(Joueur j) throws VarianteException {
        if (!joueurs.contains(j)) {
            joueurs.add(j);
        } else {
            throw new VarianteException("Joueur déjà dans ce jeu");
        }
    }
    
    @Override
    public Joueur getJoueur(int i){
        Joueur j = (Joueur)joueurs.get(i);
        return j; 
    }
    
    @Override    
    public List <Joueur> getJoueurs(){
        joueurs.add(blanc);
        joueurs.add(noir);
        return joueurs;
    }
    
    @Override
    public void afficherJoueurs(){
        System.out.println("liste des joueurs de jeu d'echeque:");
        joueurs.forEach(System.out::println); }
    
    @Override
    public void afficher(){
        System.out.println("Informations sur le jeu d'cheque: ");
        System.out.println();
        afficherJoueurs(); 
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        for (Joueur joueur : joueurs) {
            sb.append("\n " + joueur.toString()+" . "); 
        }
        return sb.toString(); 
    }

    @Override
    public void initialiserEchiquier() {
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

        blanc.setRoi((Roi) echiquier[4][7]);
        noir.setRoi((Roi) echiquier[4][0]);
    }

    @Override
    public boolean estEnEchec(Piece[][] echiquier, Piece roi) {
        if (!(roi instanceof Roi)) {
            throw new IllegalArgumentException("La pièce n'est pas un roi.");
        }

        Position positionRoi = new Position(roi.getX(), roi.getY());
        
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[y][x];
                if (piece != null && !piece.getCouleur().equals(roi.getCouleur())) {
                    if (piece.posPossible(echiquier,y,x).contains(positionRoi)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }

    @Override
    public boolean partieTerminee() {
        Joueur adversaire = getAdversaire();
        
        if (estEnEchec(echiquier, adversaire.getRoi()) && !peutSortirEchec(adversaire)) {
            afficherVictoire(joueurActuel);
            return true; 
        }
        return false; 
    }
    
    public void afficherVictoire(Joueur gagnant) {
        
        String message = "Le joueur " + gagnant.getNom() + " a gagné !";

        Joueur perdant ;
        if (gagnant == blanc) {
            perdant=noir;
        }else{
            perdant=blanc;
        }
 
        int nouveauScoreGagnant = gagnant.calculerScore(true);
        int nouveauScorePerdant = perdant.calculerScore(false);

        gagnant.setScore(nouveauScoreGagnant);
        perdant.setScore(nouveauScorePerdant);

        
        GestionnaireJoueurs.getInstance().mettreAJourScores(gagnant, perdant);

        String scoreMessage = gagnant.getNom() + " " + nouveauScoreGagnant + "\n" +
                          perdant.getNom() + " " + nouveauScorePerdant;
 
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Fin de la partie");
        alert.setHeaderText(message);
        alert.setContentText(scoreMessage);

        alert.showAndWait();
    }
    
    public boolean roiEnEchec(Couleur couleur,Piece[][]echiquer){
        Position positionRoi=trouverRoi(couleur); 
        for(int x=0;x<8;x++){
            for(int y=0;y<8;y++){
                Piece p=echiquier[y][x];  
                if(p!=null&& !p.getCouleur().equals(couleur)){  
                    List<Position>attaques=p.posPossible(echiquier,y,x);  
                    if (attaques.contains(positionRoi)) {
                        return true;
                    }
                }  
            }  
        }  
        return false;  
    }

    public Position trouverRoi(Couleur couleur){  
        Position pos = null;
        for(int x=0;x<8;x++){  
            for(int y=0;y<8;y++){  
                Piece p=echiquier[y][x];  
                if(p instanceof Roi&&p.getCouleur().equals(couleur)){  
                    pos=new Position(y,x);
                    return pos;
                }  
            }  
        }  
        return pos;
    }  
   
    
    public boolean peutSortirEchec(Joueur joueur) {
        
       for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[y][x];
                if (piece != null && piece.getCouleur().equals(joueur.getCouleur())) {
                    List<Position> positionsPossibles = piece.posPossible(echiquier,y,x);
                    for (Position pos : positionsPossibles) {
                        Piece anciennePiece = echiquier[pos.y()][pos.x()];
                        echiquier[pos.y()][pos.x()] = piece;
                        echiquier[y][x] = null;

                        if (!estEnEchec(echiquier, joueur.getRoi())) { 
                            echiquier[y][x] = piece;
                            echiquier[pos.y()][pos.x()] = anciennePiece;
                            return true;
                        }
                        echiquier[y][x] = piece;
                        echiquier[pos.y()][pos.x()] = anciennePiece;
                    }
                }
            }
       }
       
       return false;
    }
    
    @Override
    public boolean deplacerPiece(int y1, int x1, int y2, int x2) {
        Piece piece = echiquier[y1][x1];

        if (piece == null ) {
            System.out.println("Vous devez sélectionner une pièce de votre couleur.");
            return false;
        }

        List<Position> positionsPossibles = piece.posPossible(echiquier,y1,x1);
        System.out.println("Positions possibles pour " + piece.getNom() + ": " + positionsPossibles);
        Position p = new Position(y2,x2);
        if(!positionsPossibles.contains(p)){
            return false;
        }
        
        Piece temp = echiquier[y2][x2];
        echiquier[y2][x2] = piece;
        echiquier[y1][x1] = null;
        if (temp != null) {
            joueurActuel.ajouterPieceCapturee(temp);
            getAdversaire().ajouterPiecePerdue(temp);
        }
        piece.setX(x2);
        piece.setY(y2);
        
        if (roiEnEchec(joueurActuel.getCouleur(),echiquier)) {
            echiquier[y1][x1] = piece; 
            echiquier[y2][x2] = temp;
            System.out.println("Ce mouvement met votre roi en échec.");
            return false;
        }
        
        
        
        return true;
    }

    @Override
    public void changerJoueur() { 
        if (joueurActuel==blanc){
            joueurActuel=noir;
        }else{ 
            joueurActuel=blanc;
        }
        System.out.println("C'est au tour de : " + joueurActuel.getNom());
    }

    @Override
   public Joueur getJoueurActuel() { 
      return joueurActuel;
   }
   
    @Override
    public Joueur getAdversaire() {
        if (joueurActuel == blanc){
            return noir;
        } else{
            return blanc;
        }
    }

    public Piece[][] getEchiquier() {
        return echiquier;
    }
    
    public void afficherEchiquier() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
               Piece p = echiquier[i][j];
               System.out.print((p == null ? "." : p.getClass().getSimpleName().charAt(0)) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

}