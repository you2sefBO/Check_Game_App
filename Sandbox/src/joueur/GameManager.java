/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joueur;

/**
 *
 * @author YOUSSEF
 */
public class GameManager {
    private demarrerChronometre timerJoueur1;
    private demarrerChronometre timerJoueur2;
    private Thread threadTimer1;
    private Thread threadTimer2;
    private boolean partieEnCours;

    public GameManager() {
        partieEnCours = true;
    }

    public void initialiserChronometres(int tempsInitial) {
        timerJoueur1 = new demarrerChronometre("Joueur 1", tempsInitial);
        timerJoueur2 = new demarrerChronometre("Joueur 2", tempsInitial);

        threadTimer1 = new Thread(timerJoueur1);
        threadTimer2 = new Thread(timerJoueur2);
    }

    public void demarrerChronometres() {
        if (timerJoueur1 != null && timerJoueur2 != null) {
            threadTimer1.start();
            threadTimer2.start();
            System.out.println("Chronomètres démarrés !");
        } else {
            System.out.println("Les chronomètres ne sont pas initialisés.");
        }
    }

    public void arreterChronometres() {
        if (timerJoueur1 != null && timerJoueur2 != null) {
            timerJoueur1.stop();
            timerJoueur2.stop();
            System.out.println("Chronomètres arrêtés !");
        }
    }

    
    public void demarrerPartie() {
        
        initialiserChronometres(300); 
        demarrerChronometres();

        while (partieEnCours) {
            
            System.out.println("Partie en cours...");
            try {
                Thread.sleep(5000); 
                partieEnCours = false; 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        arreterChronometres();
        System.out.println("La partie est terminée !");
    }
}

