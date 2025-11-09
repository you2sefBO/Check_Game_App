/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piece;

import java.util.LinkedList;

/**
 *
 * @author YOUSSEF
 */

public final class Pion extends Piece {
    public Pion(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Pion");
        setPoints(1);

        setDeplacementValidator((x1, y1, x2, y2, tab) -> {
            int direction = (getCouleur() == Couleur.Blanc) ? -1 : 1;
            int dx = x2 - x1;
            int dy = y2 - y1;

            if (dx == 0 && dy == direction && tab[x2][y2] == null) {
                return true;
            }

            if (dx == 0 && dy == 2 * direction && tab[x2][y2] == null && tab[x1 + direction][y1] == null &&
                (y1 == 1 && direction == 1 || y1 == 6 && direction == -1)) {
                return true;
            }

            if (Math.abs(dx) == 1 && dy == direction) {
                Piece cible = tab[x2][y2];
                return cible != null && cible.getCouleur() != this.getCouleur();
            }

            return false;
        });
    }

    @Override
    public LinkedList<Position> posPossible(Piece[][] tab,int x,int y) {
        LinkedList<Position> positions = new LinkedList<>();
        int direction = (getCouleur() == Couleur.Blanc) ? -1 : 1;

        int newY = y + direction;
        if (estDansLimite(x, newY, tab) && tab[x][newY] == null) {
            positions.add(new Position(x, newY));
        }

        if ((y == 1 && direction == 1) || (y == 6 && direction == -1)) {
            int newY2 = y + 2*direction;
            if (estDansLimite(x, newY2, tab) && tab[x][newY2] == null && estCheminLibre(x,y,x,newY2,tab)) {
                positions.add(new Position(x, newY2));
            }
        }

        for (int dx = -1; dx <= 1; dx += 2) {
            int newX = x + dx;
            if (estDansLimite(newX, newY, tab)) {
                Piece cible = tab[newX][newY];
                if (cible != null && cible.getCouleur() != this.getCouleur()) {
                    positions.add(new Position(newX, newY));
                }
                
            }
        }
        return positions;
    }
}
