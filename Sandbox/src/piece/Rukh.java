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
public final class Rukh extends Piece{
     public Rukh(int x, int y, Couleur cl) {
        super(x, y, cl);
        setNom("Rukh");
        setPoints(5);
        
         setDeplacementValidator((x1, y1, x2, y2, tab) -> x1 == x2 || y1 == y2);
    }

    @Override
    public List<Position> posPossible(Piece[][] tab,int x,int y) {
        List<Position> positions = new ArrayList<>();
        ajouterMouvementsDirectionnels(positions, 1,x,y, 0, tab);  
        ajouterMouvementsDirectionnels(positions, -1,x,y, 0, tab); 
        ajouterMouvementsDirectionnels(positions, 0,x,y, 1, tab);  
        ajouterMouvementsDirectionnels(positions, 0,x,y, -1, tab); 
        return positions;
    }
}

