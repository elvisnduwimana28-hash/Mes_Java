package TD5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
	public static void main(String Args[]){
		
		try {
			Socket socket = new Socket(InetAddress.getLocalHost(),2000);
			System.out.println("Connexion Reussie");
			BufferedReader message = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			System.out.println(message.readLine());
			socket.close();
			
			Socket sockete = new Socket(InetAddress.getLocalHost(),2000);
			System.out.println("Connexion Reussie");
			BufferedReader messagee = new BufferedReader(new InputStreamReader(sockete.getInputStream()));
			System.out.println(messagee.readLine());
			sockete.close();
			
			Socket socketee = new Socket(InetAddress.getLocalHost(),2000);
			System.out.println("Connexion Reussie");
			BufferedReader messageee = new BufferedReader(new InputStreamReader(socketee.getInputStream()));
			System.out.println(messageee.readLine());
			socketee.close();
		}catch(UnknownHostException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}
		

	}

}
