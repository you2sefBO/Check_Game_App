/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package variante;
import joueur.Joueur;
import piece.Piece;
import java.util.List;
/**
 *
 * @author YOUSSEF
 */


public sealed abstract class Variante permits Echeque, Shatranj{
    private final String nomVariante;


    public Variante(String nomVariante, int tailleEchiquier) {
        this.nomVariante = nomVariante;
    }

 
    public String getNomVariante() {
        return nomVariante;
    }

    public abstract void initialiserEchiquier();

    public abstract boolean partieTerminee();

    public abstract boolean estEnEchec(Piece[][] echiquier, Piece roi);
    
    public abstract void ajouterJoueur(Joueur j) throws VarianteException ;
    
    public abstract Joueur getJoueur(int i);
    
    public abstract List <Joueur> getJoueurs();
    
    public abstract void afficherJoueurs();
    
    public abstract void afficher();
    
    public abstract Joueur getJoueurActuel();
    
    public abstract Joueur getAdversaire() ;
    
    public abstract boolean deplacerPiece(int x1, int y1, int x2, int y2);
    
    public abstract void changerJoueur();
    
    @Override
    public String toString() {
        return "Variante: " + nomVariante;
    }

}
