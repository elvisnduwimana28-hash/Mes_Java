package TD6;

import java.io.FileInputStream;

import java.io.IOException;
import java.io.ObjectInputStream;


public class Deserialiser {
	
	public static void main(String Args[]) throws IOException, ClassNotFoundException{
		
		
		FileInputStream fichier1= new FileInputStream ("src/TD6/fichier.txt");
		ObjectInputStream flux1 = new ObjectInputStream(fichier1);
		Object objet = (Object) flux1.readObject();
		System.out.println("Désérialisation Réussi");
		
		System.out.println(objet);
		
		
		
	}

}
