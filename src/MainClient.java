public class MainClient {

    public static void main(String[] args) {

        try {
            // Creazione del client
            Client client = new Client();

            // Connessione al server
            client.connetti("localhost", 5000);

            // Invio di un messaggio
            client.scrivi("Ciao dal client");

            // Ricezione della risposta
            String risposta = client.leggi();
            System.out.println("Server dice: " + risposta);

            // Chiusura della connessione
            client.chiudi();

        } catch (Exception e) {
            System.out.println("Errore nel client");
        }
    }
}



