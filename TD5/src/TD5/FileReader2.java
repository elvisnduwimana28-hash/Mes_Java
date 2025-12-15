package TD5;


import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class FileReader2 {
public static void main (String Args[]) {
	
	
		
		
		try {
			FileInputStream fichier = new FileInputStream(new File("src/TD5/longtext.txt"));
			
		FileChannel trouve = fichier.getChannel();
		
		int size= (int)trouve.size();
		
		
		
		ByteBuffer bBuff=ByteBuffer.allocate(size);
		trouve.read(bBuff);
		bBuff.flip();
		
		String contenu= new String(bBuff.array());
		long startTime = System.currentTimeMillis();
		System.out.println(contenu);
		long endTime = System.currentTimeMillis();
		System.out.println("le temps est " + (endTime -startTime)+ " ms");
		
		fichier.close();
		
			
		}catch(IOException e) {
			e.printStackTrace();
			
		}
		
		
		
		
	}
	

}
