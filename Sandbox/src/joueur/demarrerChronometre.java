/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;

/**
 *
 * @author YOUSSEF
 */
public class demarrerChronometre implements Runnable {
    private int tempsRestant; 
    private final String joueur;
    private boolean enCours;

    public demarrerChronometre(String joueur, int tempsInitial) {
        this.joueur = joueur;
        this.tempsRestant = tempsInitial;
        this.enCours = false;
    }

    @Override
    public void run() {
        enCours = true;
        while (enCours && tempsRestant > 0) {
            try {
                Thread.sleep(1000); 
                tempsRestant--;
                System.out.println("Temps restant pour " + joueur + ": " + tempsRestant + " secondes");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        if (tempsRestant == 0) {
            System.out.println("Temps écoulé pour " + joueur + " !");
        }
    }

    public void stop() {
        enCours = false;
    }

    public int getTempsRestant() {
        return tempsRestant;
    }
}
