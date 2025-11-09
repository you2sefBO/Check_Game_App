/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author YOUSSEF
 */

public class GestionnaireJoueurs {
    private static GestionnaireJoueurs instance;
    private ObservableList<Joueur> joueurs = FXCollections.observableArrayList();

    private GestionnaireJoueurs() {}
    
    public static GestionnaireJoueurs getInstance() {
        if (instance == null) {
            instance = new GestionnaireJoueurs();
        }
        return instance;
    }

    public ObservableList<Joueur> getJoueurs() {
        return joueurs;
    }

    public Joueur ajouterJoueur(Joueur joueur) {
        Joueur joueurExistant = joueurs.stream()
                .filter(j -> j.getNom().equalsIgnoreCase(joueur.getNom()))
                .findFirst()
                .orElse(null);

        if (joueurExistant != null) {
            return joueurExistant;
        } else {
            joueurs.add(joueur);
            return joueur;
        }
    }
    
    public void mettreAJourScores(Joueur gagnant, Joueur perdant) {
    
        joueurs.forEach(joueur -> {
            if (joueur.equals(gagnant)) {
                int nouveauScore = joueur.calculerScore(true);
                joueur.setScore(nouveauScore); 
            } else if (joueur.equals(perdant)) {
                int nouveauScore = joueur.calculerScore(false);
                joueur.setScore(nouveauScore); 
            }
         });    
    }
}