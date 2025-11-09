/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piece;

/**
 *
 * @author YOUSSEF
 */

@FunctionalInterface
public interface DeplacementValidator {
    boolean valider(int x1, int y1, int x2, int y2, Piece[][] tab);
}
