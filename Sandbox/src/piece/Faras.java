/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piece;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LASSAAD
 */
public final class Faras extends Piece{
    public Faras(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Faras");
        setPoints(3);
        
        setDeplacementValidator((x1, y1, x2, y2, tab) -> {
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);
            return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
        });
    }

    @Override
    public List<Position> posPossible(Piece[][] tab,int x,int y) {
        List<Position> positions = new ArrayList<>();
        int[][] directions = {{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}};
        for (int[] dir : directions) {
            int newX = x + dir[0];
            int newY = y + dir[1];
            if (estDansLimite(newX, newY, tab)) {
                try {
                    validerMouvement(x,y,newX, newY, tab);
                    positions.add(new Position(newX, newY));
                } catch (PositionException e) {

                }
            }
        }
        return positions;
    }
    
}
