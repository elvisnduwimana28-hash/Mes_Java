package TD6;


import java.io.FileOutputStream;
import java.io.IOException;

import java.io.ObjectOutputStream;

public class Serialiser {
	
	public static void main(String Args[]) throws IOException{
		
		Personne teste = new Personne("NDUWIMANA","Elvis",26);
		FileOutputStream fichier= new FileOutputStream ("src/TD6/fichier.txt");
		ObjectOutputStream flux = new ObjectOutputStream(fichier);
		flux.writeObject(teste);
		System.out.println("Sérialisation Réussi");
		
		
		
		
		
	}
	

}
