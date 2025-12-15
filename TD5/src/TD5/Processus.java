package TD5;

import java.util.Random;

public class Processus {
	public static void main(String[] args) {
        System.out.println("Lancement des 10 processus...\n");

        // Boucle pour créer et démarrer 10 threads
        for (int i = 1; i <= 10; i++) {
            // On capture l'index pour l'affichage (i doit être "final" pour être utilisé dans le thread)
            final int numeroProcessus = i;

            // Création d'un nouveau Thread
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        // Génération d'un temps d'attente aléatoire entre 0 et 10 secondes
                        // nextInt(11) génère un nombre de 0 à 10 inclus.
                        int attente = new Random().nextInt(11); 
                        
                        // Pause du thread (conversion en millisecondes)
                        Thread.sleep(attente * 1000);
                        
                        // Affichage du message de fin
                        System.out.println("Processus " + numeroProcessus 
                                + " a bien été exécuté (Temps d'attente : " + attente + "s)");
                        
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            });

            // Démarrage du thread
            thread.start();
        }
    }

}
