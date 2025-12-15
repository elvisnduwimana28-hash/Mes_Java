package TD3;

public class Banque {
	private int solde;
	
	public Banque(int solde) {
		this.solde=solde;
	}
	
	public void retrait(int somme) throws RetraitException{
		if (somme > this.solde) {
			throw new RetraitException("Le solde est insufisant");
		}
		System.out.println("Retrait reussi");
		this.solde -= somme;
		
	}
	
	public void depot(int somme) {
		this.solde+=somme;
	}
	
	public static void main(String args[]) {
		try {
			Banque solde= new Banque(1000);
			solde.retrait(50);
			
			solde.retrait(1000);
		}catch(RetraitException e) {
			System.err.println(e.getMessage());
		}
	}

}
