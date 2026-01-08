/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.socket;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import java.io.*;
import java.net.Socket;
import java.util.List;

/**
 * Classe che gestisce la comunicazione Client-lato con il server dei punteggi.
 * Si occupa di aprire le connessioni Socket e utilizzare ObjectStream per 
 * inviare oggetti complessi (Score) e ricevere la classifica (List).
 */

public class Client {

    private final String host;
    private final int port;

   
    /**
     * Costruttore della classe Client.
     * Inizializza l'indirizzo e la porta del server a cui connettersi.
     * @param host indirizzo IP o hostname del server (es. "localhost")
     * @param port porta su cui il server è in ascolto
     */
    public Client(String host, int port) {
        this.host = host;
        this.port = port;
    }

    /**
     * Invia un oggetto Score al server per il salvataggio.
     * Apre una socket, serializza l'oggetto Score e attende una conferma.
     * @param score l'oggetto contenente il nome del giocatore e il punteggio/tempo
     */
    public void sendScore(Score score) {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject(score);   // invia l'oggetto Score
            Object response = in.readObject();
            if (response instanceof String && response.equals("OK")) {
                System.out.println("Punteggio salvato correttamente.");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore invio punteggio: " + e.getMessage());
        }
    }

    /**
     * Richiede e recupera l'intera classifica dal server.
     * Invia il comando stringa "GET" e attende in risposta una Lista di oggetti Score.
     * @return una lista di oggetti Score contenente la classifica, oppure null in caso di errore
     */
    @SuppressWarnings("unchecked")
    public List<Score> getScores() {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject("GET");  // richiede la classifica
            Object response = in.readObject();
            if (response instanceof List<?>) {
                return (List<Score>) response;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore ricezione classifica: " + e.getMessage());
        }
        return null;
    }
}