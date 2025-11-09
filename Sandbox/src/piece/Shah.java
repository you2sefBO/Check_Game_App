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
public final class Shah extends Piece {
    
    public Shah(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Shah");
        setPoints(100); 
        
        setDeplacementValidator((x1, y1, x2, y2, tab) -> {
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);
            return dx <= 1 && dy <= 1;
        });
    }
    
    @Override
    public List<Position> posPossible(Piece[][] tab,int x,int y) {
        List<Position> positions = new ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx != 0 || dy != 0) { 
                    int newX = x + dx;
                    int newY = y + dy;
                    if (estDansLimite(newX, newY, tab)) { 
                        try {
                            validerMouvement(x,y,newX, newY, tab); 
                            positions.add(new Position(newX, newY)); 
                        } catch (PositionException e) {
                        }
                    }
                }
            }
        }
        return positions; 
    }
    
}
