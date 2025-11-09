/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piece;

import java.util.LinkedList;

/**
 *
 * @author LASSAAD
 */
public final class Baidaq extends Piece {
    public Baidaq(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Baidaq");
        setPoints(1);
    }
    
    @Override
    public LinkedList<Position> posPossible(Piece[][] tab,int x,int y) {
        LinkedList<Position> positions = new LinkedList<>();
        int direction;
        if(getCouleur() == Couleur.Blanc){
            direction=-1;
        }else{
            direction=1;
        }

        int newY = y + direction;
        if (estDansLimite(x, newY, tab) && tab[x][newY] == null) {
            positions.add(new Position(x, newY));
        }

        for (int dx = -1; dx <= 1; dx += 2) {
            int newX = x + dx;
            if (estDansLimite(newX, newY, tab) && tab[newX][newY] != null 
                && tab[newX][newY].getCouleur() != getCouleur()) {
                positions.add(new Position(newX, newY));
            }
        }

        return positions;
    }
}
