/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;
import piece.Piece;
import piece.Couleur;
import piece.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Stream;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
/**
 *
 * @author YOUSSEF
 */
public class Joueur implements Comparable <Joueur> {
    
    private String nom;          
    private Couleur couleur;      
    private Piece roi;
    private Piece shah;
    private int score;
    private ArrayList<Piece> piecesCapturees;
    private ArrayList<Piece> piecesPerdues;
    
    public Joueur(String nom,int score) {
      
        this.nom = nom;
        this.couleur = null; 
        this.roi = null; 
        this.shah=null;
        this.score = 1000; 
        this.piecesCapturees = new ArrayList<>();
        this.piecesPerdues = new ArrayList<>();
    }
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom=nom;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score=score;
    }

    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
            this.couleur = couleur;
    }

    public Piece getRoi() {
        return roi;
    }
    
    public Piece getShah() {
        return shah;
    }
    
    public void setRoi(Piece roi) {
        this.roi = roi;
    }
    
    public void setShah(Piece shah) {
        if (shah != null && shah.getNom().equalsIgnoreCase("shah")) {
            this.shah = shah;
        } else {
            throw new IllegalArgumentException("La pièce doit être un shah.");
        }
    }

    public void ajouterPieceCapturee(Piece piece) {
        piecesCapturees.add(piece);
    }

    public void ajouterPiecePerdue(Piece piece) {
        piecesPerdues.add(piece);
    }
    
    public int calculerScore(boolean victoire) {
        int valeurCaptures = piecesCapturees.stream().mapToInt(Piece::getPoints).sum();
        int valeurPerdues = piecesPerdues.stream().mapToInt(Piece::getPoints).sum();
        
        if (victoire) {
            score += valeurCaptures;
        } else {
            score -= valeurPerdues;
        }
        return score;
    }
    
    @Override
    public int compareTo(Joueur j) {
        return this.getScore()-j.getScore(); 
    }
    

    public boolean estEnEchec(Piece[][] echiquier) throws ExecutionException {
        if (roi == null) {
            throw new IllegalStateException("Le roi n'a pas été défini pour ce joueur.");
        }

        int roiX = roi.getX();
        int roiY = roi.getY();

        ExecutorService executor = Executors.newFixedThreadPool(4); 
        List<Callable<Boolean>> tasks = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[x][y];
                if (piece != null && !piece.getCouleur().equals(this.couleur)) {
                    tasks.add(() -> {
                        for (Position pos : piece.posPossible(echiquier,piece.getX(),piece.getY())) {
                            if (pos.x() == roiX && pos.y() == roiY) {
                                return true; 
                            }
                        }
                        return false;
                    });
                }
            }
        }

        try {
            List<Future<Boolean>> results = executor.invokeAll(tasks);
            for (Future<Boolean> result : results) {
                if (result.get()) {
                    executor.shutdown();
                    return true;
                }
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        return false;
    }

    public boolean enEchec(Piece[][] echiquier) throws ExecutionException {
        if (shah == null) {
            throw new IllegalStateException("Le shah n'a pas été défini pour ce joueur.");
        }

        int shahX = shah.getX();
        int shahY = shah.getY();

        ExecutorService executor = Executors.newFixedThreadPool(4); 
        List<Callable<Boolean>> tasks = new ArrayList<>();

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = echiquier[x][y];
                if (piece != null && !piece.getCouleur().equals(this.couleur)) {
                    tasks.add(() -> {
                        for (Position pos : piece.posPossible(echiquier,piece.getX(),piece.getY())) {
                            if (pos.x() == shahX && pos.y() == shahY) {
                                return true; 
                            }
                        }
                        return false;
                    });
                }
            }
        }

        try {
            List<Future<Boolean>> results = executor.invokeAll(tasks);
            for (Future<Boolean> result : results) {
                if (result.get()) {
                    executor.shutdown();
                    return true;
                }
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        return false;
    }
    
    @Override
    public String toString() {
        return "Joueur{" +
               "nom='" + nom + '\'' +
               ", couleur=" + couleur +
               ", score=" + score +
               '}';
    }

}

