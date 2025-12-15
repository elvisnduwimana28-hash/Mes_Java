package TD3;

public class Ducks <El> {
	private El Riri;
	private El Fifi;
	private El Loulou;
	
	public Ducks(El Riri, El Fifi,El Loulou){
		this.Riri=Riri;
		this.Fifi=Fifi;
		this.Loulou=Loulou;
		
	}
	
	public El getRiri() {
		return Riri;
	}
	public El getFifi() {
		return Fifi;
	}
	public El getLoulou() {
		return Loulou;
	}
	public void affiche() {
		System.out.println(
			"Riri = " + this.Riri + "\n" + 
			"Fifi= " + this.Fifi + "\n" +
			"Loulou= " + this.Loulou
			
		);
	}
	
	public static void main(String args[]) {
		Ducks<Integer> can1= new Ducks<>(4,9,7);
		Ducks<String> can2= new Ducks<>("Bon", "Apres","Midi");
		Ducks<?> can3= new Ducks<>(2,"Hello", 8.4);
		
		can1.affiche();
		can2.affiche();
		can3.affiche();
		
	}

}
