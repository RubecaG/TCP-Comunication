import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;

    // Costruttore: avvia il server sulla porta indicata
    public Server(int porta) throws IOException {
        serverSocket = new ServerSocket(porta);
        System.out.println("Server avviato sulla porta " + porta);
    }

    // Metodo che mette il server in attesa di un client
    public Socket attendiClient() throws IOException {
        return serverSocket.accept(); // attesa bloccante
    }
}


