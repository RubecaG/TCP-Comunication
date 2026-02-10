import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Client {

  private Socket socket;
  private DataInputStream in;
  private DataOutputStream out;

  // Connessione al server
  public void connetti(String host, int porta) throws IOException {
    socket = new Socket(host, porta);
    in = new DataInputStream(socket.getInputStream());
    out = new DataOutputStream(socket.getOutputStream());
  }

  // Invio di un messaggio al server
  public void scrivi(String messaggio) throws IOException {
    out.writeUTF(messaggio);
  }

  // Lettura della risposta del server
  public String leggi() throws IOException {
    return in.readUTF();
  }

  // Chiusura della connessione
  public void chiudi() throws IOException {
    socket.close();
  }
}


