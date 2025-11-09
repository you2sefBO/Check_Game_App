/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package piece;

import java.util.List;

public class Main {
    public static void main(String[] args) {
 
        Piece[][] echiquier = new Piece[8][8];

        // Test de la Tour
        Piece tour = new Tour(0, 0,Couleur.Noir); 
        echiquier[0][0] = tour; 
        afficherPositionsPossibles(tour, echiquier);
        echiquier[0][0] = null; // Nettoyage

        // Test du Cavalier
        Piece cavalier = new Cavalier(0, 1,Couleur.Noir); 
        echiquier[0][1] = cavalier;
        afficherPositionsPossibles(cavalier, echiquier);
        echiquier[0][1] = null;

        // Test du Fou
        Piece fou = new Fou(0, 2,Couleur.Noir); 
        echiquier[0][2] = fou;
        afficherPositionsPossibles(fou, echiquier);
        echiquier[0][2] = null;

        // Test de la Reine
        Piece reine = new Reine(3, 3,Couleur.Noir); 
        echiquier[3][3] = reine;
        afficherPositionsPossibles(reine, echiquier);
        echiquier[3][3] = null;

        // Test du Roi
        Piece roi = new Roi(4, 4,Couleur.Noir); 
        echiquier[4][4] = roi;
        afficherPositionsPossibles(roi, echiquier);
        echiquier[4][4] = null;

        // Test du Pion
        Piece pion = new Pion(6, 3,Couleur.Noir); 
        echiquier[6][3] = pion;
        afficherPositionsPossibles(pion, echiquier);
        echiquier[6][3] = null;

        
    }

    public static void afficherPositionsPossibles(Piece piece, Piece[][] echiquier) {
        System.out.println("Positions possibles pour " + piece.getNom() + " " + piece.getCouleur() + " :");
        List<Position> positions = piece.posPossible(echiquier,piece.getX(),piece.getY());
        for (Position pos : positions) {
            System.out.println(" - (" + pos.x() + ", " + pos.y() + ")");
        }
        System.out.println();
    }
}

