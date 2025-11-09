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
public final class General extends Piece{
    public General(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("General");
        setPoints(3);
        
        setDeplacementValidator((x1, y1, x2, y2, tab) -> {
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);
            return dx == dy ; 
        });
    }

    @Override
    public List<Position> posPossible(Piece[][] tab,int x,int y) {
        List<Position> positions = new ArrayList<>();
        int[][] directions = {{1, 1}, {-1, 1}, {1, -1}, {-1, -1}};
        for (int[] dir : directions) {
            ajouterMouvementsDirectionnels(positions, dir[0],x,y, dir[1], tab);
        }
        return positions;
    }
    @Override
    public boolean deplacementValide(int x1, int y1, int x2, int y2, Piece[][] tab) {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        return dx == dy; 
    }
}
