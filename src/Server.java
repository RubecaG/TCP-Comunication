import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;
    private Socket socket;

    public Server(int porta) throws IOException {
        serverSocket = new ServerSocket(porta);
        System.out.println("Server avviato sulla porta " + porta);
    }

    public Socket attendi() {
        try {
            socket = serverSocket.accept();
            System.out.println("Client connesso");
            return socket;
        } catch (IOException e) {
            return null;
        }
    }
}

