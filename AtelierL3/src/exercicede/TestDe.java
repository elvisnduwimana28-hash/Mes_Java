package exercicede;

public class TestDe {
	
	public static void main(String[]args) {
		De de1= new De(null);
		System.out.println("le nombre de faces est: "+de1.getNom());
		
		De de2= new De(null);
		de2.setNbFaces(8);
		System.out.println("le nombre de faces est: "+de2.getNom());
		
		System.out.println("le nombre de faces est: "+de2.getNbFaces());
		System.out.println("on a lancé le: "+de2.lancer());
		
		
	}
	
	
	

}
