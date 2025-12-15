package exercicede;
import java.util.*;

public class De {
	private String nom;
	private int nbFaces=FACES;
	public static final short MIN_FACES=3;
	public static final short MAX_FACES=120;
	public static final short FACES=6;
	private static Random r= new Random();
	private static int nbDeDe=0;
	
	public De(String nom) {
		nbDeDe++;
		
		if (nom==null) {
			this.nom="De"+nbDeDe;
		}else {
			this.nom=nom;
		}
		
	}
	
	public int getNbFaces() {
		return nbFaces;
	}
	
	public void setNbFaces(int nbFaces) {
		if(MIN_FACES <= nbFaces && MAX_FACES>=nbFaces) {
			this.nbFaces=nbFaces;
		}else {
			System.out.println("Il faut entrer un nombre compris entre 3 et 120");
		}
		
	}
	public String getNom() {
		return nom;
	}
	
	public int lancer() {
		
		int nbAleartoire=r.nextInt(nbFaces)+1;
		return nbAleartoire;
	}
	
	
	
	

}
