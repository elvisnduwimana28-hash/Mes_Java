package TD6;

import java.io.*;
import java.net.*;

public class ServeurObjet {
    public static void main(String[] args) {
        try {
            // 1. Démarrage du serveur
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Serveur en attente d'un objet Personne...");

            // 2. Attente de la connexion
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté.");

            // 3. Création du flux d'entrée pour recevoir des OBJETS
            // On utilise ObjectInputStream au lieu de BufferedReader
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            // 4. Lecture de l'objet
            // Note : readObject renvoie un "Object" générique, il faut le "Caster" en (Personne)
            try {
                Personne personneRecue = (Personne) in.readObject();
                
                // 5. Affichage (C'est ici que toString() est appelé automatiquement)
                System.out.println("Objet reçu du client :");
                System.out.println(personneRecue); 
                
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }

            // Fermeture
            socket.close();
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}