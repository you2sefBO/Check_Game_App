/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package variante;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import piece.*;

/**
 *
 * @author YOUSSEF
 */


public class SandboxChess {

    public void saveGameState(String filePath, List<Piece> pieces) {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            for (Piece piece : pieces) {
                String pieceData = piece.toString() + System.lineSeparator();
                fos.write(pieceData.getBytes()); 
                fos.flush();
            }
            System.out.println("Game state saved successfully to: " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving game state: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        List<Piece> pieces = new ArrayList<>();
        pieces.add(new Roi(4, 7, Couleur.Blanc));
        pieces.add(new Tour(0, 7, Couleur.Blanc));
        pieces.add(new Cavalier(1, 7, Couleur.Blanc));
        pieces.add(new Fou(2, 7, Couleur.Blanc));
        pieces.add(new Reine(3, 7, Couleur.Blanc));
        pieces.add(new Pion(1, 6, Couleur.Blanc));
        pieces.add(new Roi(4, 0, Couleur.Noir));
        
        SandboxChess chessGame = new SandboxChess();
        String filePath = "./SaveGame.txt"; 
        chessGame.saveGameState(filePath, pieces);
    }
}
