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
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;

/**
 * Classe Server che gestisce la ricezione e l'invio dei dati di gioco.
 * Implementa l'interfaccia Runnable per essere eseguita in un thread separato
 * senza bloccare il gioco principale.
 */
public class Server implements Runnable {

    /** File binario per la persistenza dei dati (salvataggio oggetti serializzati). */
    private static final String SCORE_FILE = "scores.dat"; // cambia estensione per file serializzato
    private final int port;
    private boolean running = true;

    /**
     * Costruttore del Server.
     * @param port porta TCP su cui il server si metterà in ascolto
     */
    public Server(int port) {
        this.port = port;
    }

    /**
     * Logica principale del thread server.
     * Apre il ServerSocket e cicla all'infinito (finché running è true) 
     * in attesa di connessioni dai client.
     * Gestisce due tipi di oggetti in ingresso:
     * - Score: salva il nuovo punteggio.
     * - String "GET": invia la lista dei punteggi al client.
     */
    @Override
    public void run() {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Classifica Server avviato su porta " + port);

            while (running) {
                // Try-with-resources per chiudere automaticamente socket e stream
                try (Socket socket = server.accept();
                     ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                     ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

                    Object obj = in.readObject();

                    // Ricezione di un nuovo punteggio da salvare
                    if (obj instanceof Score) {
                        Score score = (Score) obj;
                        saveScore(score);
                        out.writeObject("OK");
                        
                    // Richiesta della classifica completa
                    } else if (obj instanceof String && obj.equals("GET")) {
                        List<Score> scores = loadScores();
                        out.writeObject(scores);
                    }
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            System.out.println("Errore Server Classifica: " + e.getMessage());
        }
    }

    /**
     * Salva un nuovo punteggio nel file serializzato.
     * @param score l'oggetto punteggio da salvare
     * @throws IOException in caso di errori di scrittura su disco
     */
    private synchronized void saveScore(Score score) throws IOException {
        List<Score> scores = loadScores();
        
        // --- INIZIO LOGICA NOME ANONIMO ---
        String currentName = score.getUsername();

        // Controlliamo se il nome è null o è una stringa vuota/spazi
        if (currentName == null || currentName.trim().isEmpty()) {
            int countAnonimi = 0;
            
            // Contiamo quanti utenti si chiamano già "Player ..." nella classifica
            for (Score s : scores) {
                if (s.getUsername() != null && s.getUsername().startsWith("Player ")) {
                    countAnonimi++;
                }
            }
            
            String nuovoNome = "Player " + (countAnonimi + 1);
            
            // Creiamo un nuovo oggetto Score con il nome generato e il tempo originale
            // (Necessario perché non abbiamo i setter nella classe Score)
            score = new Score(nuovoNome, score.getTimeSeconds());
        }
        
        scores.add(score);
        // Ordina in base al tempo (ordine crescente: chi ci mette meno è primo)
        scores.sort(Comparator.comparingInt(Score::getTimeSeconds));
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SCORE_FILE))) {
            oos.writeObject(scores);
        }
    }

    /**
     * Carica la lista dei punteggi dal file binario.
     * Esegue la deserializzazione del file "scores.dat".
     * @return una lista di oggetti Score, o una lista vuota se il file non esiste
     * @throws IOException in caso di errori di lettura
     */
    @SuppressWarnings("unchecked")
    private synchronized List<Score> loadScores() throws IOException {
        File file = new File(SCORE_FILE);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Score>) ois.readObject();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}