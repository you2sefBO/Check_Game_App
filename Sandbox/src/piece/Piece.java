package piece;

import java.util.ArrayList;
import java.util.List;

public sealed class Piece permits Roi, Tour, Reine, Fou, Cavalier, Pion, Shah, Rukh, Faras, General, Baidaq, Elephant{
    
    private int x, y;
    private Couleur cl;
    private String nom;
    private int points;
    private DeplacementValidator deplacementValidator;

    public Piece(int x, int y, Couleur cl) {
        this.x = x;
        this.y = y;
        this.cl = cl;
    }
    
    public void setDeplacementValidator(DeplacementValidator deplacementValidator) {
        this.deplacementValidator = deplacementValidator;
    }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public Couleur getCouleur() { return cl; }
    public void setCouleur(Couleur cl) { this.cl = cl; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public boolean estDansLimite(int x, int y, Piece[][] tab) {
        return x >= 0 && x < tab.length && y >= 0 && y < tab[0].length;
    }

    public void validerMouvement(int x1, int y1, int x2, int y2, Piece[][] tab) throws PositionException {
        try {
       
            if (!estDansLimite(x2, y2, tab)) {
                throw new PositionException("Position en dehors de l'échiquier.");
            }

            Piece cible = tab[x2][y2];
            if (cible != null && cible.getCouleur().equals(this.getCouleur())) {
                throw new PositionException("La case est occupée par une pièce de la même couleur.");
            }

            if (!deplacementValide(x1, y1, x2, y2, tab)) {
                throw new PositionException("Le déplacement est invalide pour cette pièce.");
            }

            if (!estCheminLibre(x1, y1, x2, y2, tab)) {
                throw new PositionException("Le chemin est bloqué par une autre pièce.");
            }
        } catch (PositionException e) {
            throw e; 
        }
    }

    public boolean estCheminLibre(int x1, int y1, int x2, int y2, Piece[][] tab) {
        if ((this instanceof Cavalier) || (this instanceof Faras)) {
            return true;
        }

        int dx = Integer.compare(x2, x1); 
        int dy = Integer.compare(y2, y1); 

        int x = x1 + dx;
        int y = y1 + dy;

        while (x != x2 || y != y2) {
            if (tab[x][y] != null) {
                return false;
            }
            x += dx;
            y += dy;
        }

        return true; 
    }

    public boolean deplacementValide(int x1, int y1, int x2, int y2, Piece[][] tab) {
        if (deplacementValidator == null) {
            throw new UnsupportedOperationException("Validator non défini pour cette pièce.");
        }
        return deplacementValidator.valider(x1, y1, x2, y2, tab);
    }

    public List<Position> posPossible(Piece[][] tab, int x, int y) {
        List<Position> positions = new ArrayList<>();
        return positions;
    }

    public void ajouterMouvementsDirectionnels(List<Position> positions, int dx,int a,int b, int dy,Piece[][] echiquier) {
        int x = a;
        int y = b;
        while (estDansLimite(x + dx, y + dy, echiquier)) {
            int nx = x + dx;
            int ny = y + dy;
            try {
                validerMouvement(x, y, nx, ny, echiquier);
                positions.add(new Position(nx, ny));
                if (echiquier[nx][ny] != null) {
                    break;
                }
                x = nx;
                y = ny;
            } catch (PositionException e) {
                break; 
            }
        }
    }

    @Override
    public String toString() {
        return getNom() + " (" + getX() + "," + getY() + ") [" + getCouleur() + "]";
    }
}
