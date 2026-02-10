import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MainServer {

    public static void main(String[] args) {

        try {
            Server server = new Server(1234);

            Socket socket = server.attendi();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String messaggio = in.readLine();
            System.out.println("Client: " + messaggio);

            out.println("Ciao client!");

            socket.close();

        } catch (Exception e) {
            System.out.println("Errore server");
        }
    }
}

