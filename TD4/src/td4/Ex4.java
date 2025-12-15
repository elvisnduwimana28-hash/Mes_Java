package td4;


import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class Ex4 {
public static void main(String Args[]) {
		
		Set<Integer> numbers= new TreeSet<>();
		Random gen = new Random();
		
		for(int i=0; i< 9; i++) {
			int nombres = gen.nextInt(10);
			numbers.add(nombres);
			
		}
		System.out.println(numbers);
		
		
			
		
	}

}
