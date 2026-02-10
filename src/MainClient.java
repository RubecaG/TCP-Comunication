public class MainClient {

    public static void main(String[] args) {

        Client client = new Client();

        client.connetti("localhost", 1234);

        client.scrivi("Ciao server");

        String risposta = client.leggi();
        System.out.println("Server: " + risposta);

        client.chiudi();
    }
}


