
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;

public class Client  {

  private Socket socket;
  private BufferedReader in;
  private PrintWriter out;

  // Connessione al server
  public void connetti(String server, int porta) {
    try {
      socket = new Socket(server, porta);
      in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      out = new PrintWriter(socket.getOutputStream(), true);
      System.out.println("Connesso al server");
    } catch (IOException e) {
      System.out.println("Errore di connessione");
    }
  }

  // Invia un messaggio
  public void scrivi(String messaggio) {
    out.println(messaggio);
  }

  // Riceve un messaggio
  public String leggi() {
    try {
      return in.readLine();
    } catch (IOException e) {
      return null;
    }
  }

  // Chiude la connessione
  public void chiudi() {
    try {
      socket.close();
    } catch (IOException e) {
      System.out.println("Errore nella chiusura");
    }
  }
}
