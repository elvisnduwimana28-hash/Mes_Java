package TD5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReader1 {
	public static void main (String Args[]) {
		
		
		try {
			BufferedReader lecture = new BufferedReader(new FileReader(new File("src/TD5/texte.txt")) );
			String i;
			long startTime = System.currentTimeMillis();
			while((i=lecture.readLine())!=null) {
				
				System.out.println(i);
				
			}
			long endTime = System.currentTimeMillis();
			System.out.println("le temps est " + (endTime -startTime)+ " ms");
			lecture.close();
			
		}catch(IOException e) {
			e.printStackTrace();
			
		}
		
		
	}

}
