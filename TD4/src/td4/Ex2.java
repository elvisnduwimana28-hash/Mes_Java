package td4;

import java.util.ArrayList;
import java.util.Random;

public class Ex2 {
	public static void main(String Args[]) {
		
		ArrayList<Integer> numbers= new ArrayList<>();
		Random gen = new Random();
		
		for(int i=0; i< 5; i++) {
			int nombres = gen.nextInt(1001);
			numbers.add(nombres);
			
		}
		for(int i=0; i<numbers.size();i++) {
			System.out.println(numbers.get(i));
			
		}
	}

}
