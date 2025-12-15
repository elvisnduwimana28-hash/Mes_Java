package POO;

public class Strawberry extends Fruit {

	public Strawberry() {
		super("Fraise");
		// TODO Auto-generated constructor stub
	}

	@Override
	public void taste() {
		System.out.println("La fraise a un gout sucre");

	}

	@Override
	public int getSize() {
		return 1;
	}

	@Override
	public boolean hasSeed() {
		return false;
	}

}
