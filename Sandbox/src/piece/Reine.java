/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piece;

import java.util.ArrayList;
import java.util.List;

public final class Reine extends Piece {
    public Reine(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Reine");
        setPoints(9);

        setDeplacementValidator((x1, y1, x2, y2, tab) -> {
            int dx = Math.abs(x2 - x1);
            int dy = Math.abs(y2 - y1);
            return dx == dy || x1 == x2 || y1 == y2; 
        });
    }

    @Override
    public List<Position> posPossible(Piece[][] tab,int x,int y) {
        List<Position> positions = new ArrayList<>();
        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}, 
            {1, 1}, {-1, 1}, {1, -1}, {-1, -1} 
        };
        for (int[] dir : directions) {
            ajouterMouvementsDirectionnels(positions, dir[0],x,y, dir[1], tab);
        }
        return positions;
    }
}
