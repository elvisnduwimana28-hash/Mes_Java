package td4;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;

public class Ex3 {
	public static void main(String Args[]) {
		
		Queue<Integer> numbers= new PriorityQueue<>();
		Random gen = new Random();
		
		for(int i=0; i< 100; i++) {
			int nombres = gen.nextInt(1000);
			numbers.add(nombres);
			
		}
		
		for(int i=0; i<numbers.size();i++) {
			System.out.println(numbers.poll());
			
		}
			
		
	}

}
