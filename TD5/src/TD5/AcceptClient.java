package TD5;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class AcceptClient extends Thread {
	private Socket socketClient;
    private int numeroClient; 


    public AcceptClient(Socket socket, int numero) {
        this.socketClient = socket;
        this.numeroClient = numero;
    }

   
    @Override
    public void run() {
        try {
            
            PrintWriter out = new PrintWriter(socketClient.getOutputStream());
            
            out.println("Salut mon Client numéro " + numeroClient);
            out.flush();
            
            
            socketClient.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
