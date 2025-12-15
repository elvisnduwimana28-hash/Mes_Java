package TD5;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur {
	
	public static void main(String Args[]) {
		try {
			ServerSocket server = new ServerSocket (2000);
			System.out.println("En attente du client");
			int clients=0;
			while (true) {
				Socket socket= server.accept();
				clients++;
				System.out.println("Nouvel utilisateur Connecté");
				System.out.println("Nombre de clients connectés: "+clients);
				
				AcceptClient processus= new AcceptClient(socket,clients);
				processus.start();
				/*PrintWriter out = new PrintWriter(socket.getOutputStream());
				out.println("Salut mon Client");
				out.flush();
				socket.close();
				server.close();*/
				
			}
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}

}
