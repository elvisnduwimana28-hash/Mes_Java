package TD3;

public class Racine {
	public static double calculer(double a) throws ValeurNegativeException {
		if (a<0) {
			throw new ValeurNegativeException("La valeur " +a+ " est negative");
		}
		return Math.sqrt(a);
		
	}
	public static void main (String args[])  {
		
		try {
			double a=9;
			double b=16;
			double c= -16;
			System.out.println("La racine carré est egale à: " + calculer(a));
			System.out.println("La racine carré est egale à: " + calculer(b));
			System.out.println("La racine carré est egale à: " + calculer(c));
		}catch(ValeurNegativeException e) {
			System.err.println(e.getMessage());
		}
	}

}
