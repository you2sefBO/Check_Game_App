
/*
 * Click nbfs://nbhost/SystemElephanteSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemElephanteSystem/Templates/Classes/Class.java to edit this template
 */
package variante;

import joueur.Joueur;
import piece.Faras;
import piece.Couleur;
import piece.Elephant;
import piece.Piece;
import piece.Baidaq;
import piece.General;
import piece.Position;
import piece.Shah;
import piece.Rukh;
import java.util.LinkedList;
import java.util.List;
import javafx.scene.control.Alert;

/**
 *
 * @author LASSAAD
 */
public final class Shatranj extends Variante{
    
    private final Piece[][] echiquier;
    private Joueur blanc ;
    private Joueur noir ;
    private Joueur joueurActuel;
    private LinkedList <Joueur> joueurs;

    public Shatranj(Joueur blanc,Joueur noir) {
        super("Shatranj", 8);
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
        return joueurs;}
    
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


        blanc.setShah((Shah) echiquier[4][0]);
        noir.setShah((Shah) echiquier[4][7]);
    }

    @Override
    public boolean estEnEchec(Piece[][] echiquier, Piece shah) {
        if (!(shah instanceof Shah)) {
            throw new IllegalArgumentException("La pièce n'est pas un Shah");
        }

        Position positionShah = new Position(shah.getX(), shah.getY());
        
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[x][y];
                if (piece != null && !piece.getCouleur().equals(shah.getCouleur())) {
                    if (piece.posPossible(echiquier,x,y).contains(positionShah)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
    
    public void afficherVictoire(Joueur gagnant) {
        
        String message = "Le joueur " + gagnant.getNom() + " a gagné !";

        Joueur perdant = (gagnant == blanc) ? noir : blanc;
        
        String scoreMessage =  gagnant.getNom()+"  "+gagnant.calculerScore(true)+ "\n" +
                          perdant.getNom()+"  "+perdant.calculerScore(false);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin de la partie");
        alert.setHeaderText(message);
        alert.setContentText(scoreMessage);

        alert.showAndWait();
    }

    @Override
    public boolean partieTerminee() {
        Joueur joueurAdverse ;
        if (joueurActuel==blanc){
            joueurAdverse=noir;
        }else{ 
            joueurAdverse=blanc;
        }
        
        return estEnEchec(echiquier, joueurAdverse.getRoi()) && !peutSortirEchec(joueurAdverse);
    }

    public boolean peutSortirEchec(Joueur joueur) {
        
       for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[x][y];
                if (piece != null && piece.getCouleur().equals(joueur.getCouleur())) {
                    List<Position> positionsPossibles = piece.posPossible(echiquier,x,y);
                    for (Position pos : positionsPossibles) {
                        Piece anciennePiece = echiquier[pos.x()][pos.y()];
                        echiquier[pos.x()][pos.y()] = piece;
                        echiquier[x][y] = null;
                        
                        if (!shahEnEchec(piece.getCouleur(),echiquier)) { 
                            echiquier[x][y] = piece;
                            echiquier[pos.x()][pos.y()] = anciennePiece;
                            
                            return true;
                        }
                        echiquier[x][y] = piece;
                        echiquier[pos.x()][pos.y()] = anciennePiece;
                        
                        
                    }
                }
            }
       }
       
       return false;
    }
    @Override
    public boolean deplacerPiece(int x1, int y1, int x2, int y2) {
        Piece piece = echiquier[x1][y1];

        if (piece == null) {
            System.out.println("Vous devez sélectionner une pièce de votre couleur.");
            return false;
        }

        List<Position> positionsPossibles = piece.posPossible(echiquier,x1,y1);
        System.out.println("Positions possibles pour " + piece.getNom() + ": " + positionsPossibles);
        Position p = new Position(x2,y2);
        if(!positionsPossibles.contains(p)){
            return false;
        }

        Piece temp = echiquier[x2][y2];
        echiquier[x2][y2] = piece;
        echiquier[x1][y1] = null;
        if (temp != null) {
            joueurActuel.ajouterPieceCapturee(temp);
            getAdversaire().ajouterPiecePerdue(temp);
        }
        piece.setX(x2);
        piece.setY(y2);

        if (shahEnEchec(joueurActuel.getCouleur(), echiquier)) {
            echiquier[x1][y1] = piece;
            echiquier[x2][y2] = temp;
            System.out.println("Ce mouvement met votre roi en échec.");
            return false;
        }

        /*if(trouverShah(getAdversaire().getCouleur())==null){
            afficherVictoire(joueurActuel);
        }*/
        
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

    public boolean shahEnEchec(Couleur couleur,Piece[][]echiquer){
        Position positionShah=trouverShah(couleur); 
        for(int x=0;x<8;x++){
            for(int y=0;y<8;y++){
                Piece p=echiquier[x][y];  
                if(p!=null&& !p.getCouleur().equals(couleur)){  
                    List<Position>attaques=p.posPossible(echiquer,x,y);  
                    if (attaques.contains(positionShah)) {
                        return true;
                    }
                }  
            }  
        }  
        return false;  
    }  

    public Position trouverShah(Couleur couleur){
        Position pos = null;
        for(int x=0;x<8;x++){  
            for(int y=0;y<8;y++){  
                Piece p=echiquier[x][y];  
                if(p instanceof Shah&&p.getCouleur()==couleur){  
                    pos=new Position(x,y);  
                }  
            }  
        }  
        return pos;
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

