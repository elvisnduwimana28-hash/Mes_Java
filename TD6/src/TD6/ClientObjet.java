package TD6;

import java.io.*;
import java.net.*;

public class ClientObjet {
    public static void main(String[] args) {
        try {
            System.out.println("Connexion au serveur...");
            // 1. Connexion au serveur
            Socket socket = new Socket("localhost", 5000);

            // 2. Création de l'objet à envoyer
            Personne maPersonne = new Personne("NDUWIMANA", "Elvis", 26);

            // 3. Création du flux de sortie pour envoyer des OBJETS
            // On utilise ObjectOutputStream au lieu de PrintWriter
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

            // 4. Envoi de l'objet
            System.out.println("Envoi de l'objet : " + maPersonne);
            out.writeObject(maPersonne);
            
            // Important : vider le tampon pour être sûr que tout part
            out.flush(); 

            // Fermeture
            socket.close();
            System.out.println("Objet envoyé et connexion fermée.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
