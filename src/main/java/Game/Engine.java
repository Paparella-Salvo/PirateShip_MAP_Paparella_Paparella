/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Game;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */

import Game.thread.Timer;
import Game.character.Personaggio;
import Game.impl.GatherCommand;
import Game.impl.GiveCommand;
import Game.impl.InventoryObserver;
import Game.impl.SpeakCommand;
import Game.parser.Parser;
import Game.parser.ParserOutput;
import Game.scenario.Player;
import Game.socket.Client;
import Game.socket.Score;
import Game.socket.Server;
import Game.swing.Interfaccia;
import Game.swing.Classifica;
import Game.type.CommandType;
import Game.type.GameRoom;
import Game.type.Inventory;
import Game.type.AdvObject;
import Game.swing.Mappa;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * Classe principale che gestisce il motore di gioco.
 * Si occupa dell'avvio del server, del timer, del flusso di gioco,
 * dell'input dell'utente e della gestione delle stanze.
 */
public class Engine {

    private static GameRoom stanzaCorrente;
    private static GameData game; 
    private static boolean portaCorridoioSbloccata = false;
    
    private static final int PORT = 7777; 
    private static final String HOST = "localhost";
    
    /**
    * Avvio del server, timer e l'esecuzione principale del gioco.
    * @param args argomenti da linea di comando
    */
    public static void main(String[] args) {
        Thread serverThread = new Thread(new Server(PORT));
        serverThread.setDaemon(true); 
        serverThread.start();
        
        Timer timer = new Timer();
        timer.start(); 

        eseguiGioco();

        timer.stopTimer(); 
    }
    
    /**
    * Gestione dell'intero flusso di gioco.
    */
    public static void eseguiGioco() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Attendo input dal menu grafico...");
        Interfaccia gui = new Interfaccia();
        gui.setVisible(true);

        while (!gui.isConfermato()) {
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        String nomeGiocatore = gui.getNomeGiocatore();
        System.out.println("Benvenuto, " + nomeGiocatore + "!");
        Introduction(); 
        long startMillis = System.currentTimeMillis();
        game = new GameData(); 
        Inventory inv = new Inventory();
        Player player = new Player(nomeGiocatore, inv);
        
        try {
            game.init();
            game.addObserver(new InventoryObserver());
            game.setGiocatore(player);
        } catch (Exception e) {
            e.printStackTrace();
        }

        stanzaCorrente = game.getRooms().get(0);
        stampaDescrizioneStanza(); // Chiamata iniziale: stampa solo una volta all'avvio

       Set<String> stopwords = new HashSet<>();
        try {
            stopwords = new HashSet<>(Files.readAllLines(Paths.get("stopwords.txt")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Parser parser = new Parser(stopwords);
        
        boolean haVinto = false;
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim().toLowerCase();

            ParserOutput output = parser.parserOut(
                input,
                game.getCommands(),
                stanzaCorrente.getObjects(),
                game.getInventory().getList(),
                new ArrayList<>()
            );

            if (output == null || !output.isValid()) {
                System.out.println("Comando non valido. Riprova.");
                continue;
            }
            if (output.getComando().getType() == CommandType.END) {

                    System.out.println("Hai terminato il gioco.");
                    break;
                }
                String risposta = game.notifyObservers(output);
                    if (!risposta.isEmpty()) {
                        System.out.println(risposta);
                }
                   
                if (output.getComando() != null) {
                    //comandoRiconosciuto = true; // Comando trovato!
                    if (output.getComando().getType() == CommandType.PICK_UP) {
                        GatherCommand raccogli = new GatherCommand();
                        String msg = raccogli.update(game, output);
                        System.out.println(msg);
                        
                        boolean haMappa = game.getInventory().containsById(3);
                        boolean haBussola = game.getInventory().containsById(4);
                        if (haMappa && haBussola) {
                            stampaFinale(); 
                            haVinto = true;
                            break; 
                        }
                    } else if (output.getComando().getType() == CommandType.GIVE) {
                        GiveCommand dare = new GiveCommand();
                        String msg = dare.update(game, output);
                        System.out.println(msg);
                        //aggiunta apertura Mappa
                    } else if (output.getComando().getType() == CommandType.SHOW_MAP) {
                        java.awt.EventQueue.invokeLater(() -> {
                            Mappa mappaFrame = new Mappa();
                            // DISPOSE_ON_CLOSE permette di chiudere la mappa senza chiudere il gioco
                            mappaFrame.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
                            mappaFrame.setLocationRelativeTo(null); 
                            mappaFrame.setVisible(true);
                        });
                        System.out.println("Apertura della mappa in corso...");
                    }
                }
                // Parser Personaggi
                if (output.getComando() != null && output.getComando().getType() == CommandType.TALK) {
                    SpeakCommand parla = new SpeakCommand();
                    String msg = parla.update(game, output);
                    if (!msg.isEmpty()) {
                        System.out.println(msg);
                    }
                }
            // Gestione Movimenti
            gestisciMovimento(output);
        }
        
        // Gestione Salvataggio e Classifica 
        long endMillis = System.currentTimeMillis();
        int durataSecondi = (int)((endMillis - startMillis) / 1000);
        
        System.out.println("\n SALVATAGGIO PUNTEGGIO: ");
        Client client = new Client(HOST, PORT);
        
        if (haVinto){
            System.out.println("\n Tempo salvato: ");
            Score score = new Score(nomeGiocatore, durataSecondi);
            client.sendScore(score);
        } else {
            System.out.println("\n Partita interrotta - Punteggio non salvato");
        }
        
        List<Score> classifica = client.getScores();
        System.out.println("Apertura classifica...");
        Classifica finestraClassifica = new Classifica();
        finestraClassifica.setLocationRelativeTo(null);
        finestraClassifica.riempiTabella(classifica);
        finestraClassifica.setVisible(true);
        
        scanner.close();
    }
    
    /**
    * Stampa la descrizione della stanza corrente e i personaggi presenti.
    */
    private static void stampaDescrizioneStanza() {
        System.out.println("\n-------------------------------------------");
        System.out.println("Ti trovi in: " + stanzaCorrente.getName());
        System.out.println(stanzaCorrente.getDescription());
        
        if (!stanzaCorrente.getPersonaggi().isEmpty()) {
            for (Personaggio p : stanzaCorrente.getPersonaggi()) {
                System.out.println("\nPersonaggio presente: " + p.getNome() + ", " + p.getDescrizione());
            }
        }
        System.out.println("-------------------------------------------\n");
    }
    
    /**
    * Gestisce i comandi di movimento del giocatore tra le stanze.
    * @param output risultato del parsing del comando inserito dall'utente
    */
    private static void gestisciMovimento(ParserOutput output) {
        if (output.getComando() == null) return;

        CommandType tipo = output.getComando().getType();

        if (tipo == CommandType.NORTH) {
            muoviVerso(CommandType.NORTH, stanzaCorrente.getStanzaInDirezione(CommandType.NORTH));
        } else if (tipo == CommandType.SOUTH) {
            muoviVerso(CommandType.SOUTH, stanzaCorrente.getStanzaInDirezione(CommandType.SOUTH));
        } else if (tipo == CommandType.EAST) {
            if (stanzaCorrente.getName().equalsIgnoreCase("Corridoio") && !portaCorridoioSbloccata) {
                System.out.println("La porta è chiusa. Forse c'è un modo per aprirla dall'altra parte...");
            } else {
                muoviVerso(CommandType.EAST, stanzaCorrente.getStanzaInDirezione(CommandType.EAST));
            }
        } else if (tipo == CommandType.WEST) {
            if (stanzaCorrente.getName().equalsIgnoreCase("Ponte") && !portaCorridoioSbloccata) {
                boolean haChiave = game.getInventory().containsByName("chiave");
                if (haChiave) {
                    portaCorridoioSbloccata = true;
                    System.out.println("\n-------------------------------------------");
                    System.out.println("Con la chiave la porta si è aperta. Ora è sbloccata!");
                    GameRoom corridoio = stanzaCorrente.getStanzaInDirezione(CommandType.WEST);
                    if (corridoio != null) {
                        stanzaCorrente.setDirezioneBloccata(CommandType.WEST, null);
                        corridoio.setDirezioneBloccata(CommandType.EAST, null);
                    }
                    muoviVerso(CommandType.WEST, stanzaCorrente.getStanzaInDirezione(CommandType.WEST));
                } else {
                    System.out.println("La porta è chiusa. Serve una chiave.");
                }
            } else {
                muoviVerso(CommandType.WEST, stanzaCorrente.getStanzaInDirezione(CommandType.WEST));
            }
        }
    }

    /**
    * Esegue lo spostamento verso una direzione se la stanza è accessibile.
    * @param dir direzione del movimento (NORTH, SOUTH, EAST, WEST)
    * @param nextRoom stanza di destinazione
    */
    private static void muoviVerso(CommandType dir, GameRoom nextRoom) {
        mostraOggettiDirezione(dir);
        if (nextRoom != null) {
            stanzaCorrente = nextRoom;
            game.setCurrentRoom(stanzaCorrente);
            System.out.println("Ti sposti verso " + dir.name().toLowerCase());
            stampaDescrizioneStanza(); 
        } else {
            String msg = stanzaCorrente.getMessaggioDirezioneBloccata(dir);
            if (msg != null) System.out.println(msg);
        }
    }

    /**
    * Stampa il testo introduttivo del gioco leggendo da file.
    */
    public static void Introduction() {
        System.out.println("================================");
        System.out.println("* La Nave Pirata *");
        System.out.println("================================");
        try (BufferedReader reader = new BufferedReader(new FileReader("introduzione.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
        }
    }
    
    /**
    * Stampa il finale del gioco quando il giocatore vince.
    */
    public static void stampaFinale() {
        System.out.println("\n------------------------------------------------");
        try (BufferedReader reader = new BufferedReader(new FileReader("finale.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Errore nel finale");
        }
        System.out.println("------------------------------------------------\n");
    }
    
    /**
    * Mostra e aggiunge gli oggetti che diventano visibili muovendosi in una direzione.
    * @param direzione direzione in cui il giocatore si sta muovendo
    */
    private static void mostraOggettiDirezione(CommandType direzione) {
        if (stanzaCorrente == null) return;
        List<AdvObject> nuoviOggetti = stanzaCorrente.getOggettiPerDirezione(direzione);
        for (AdvObject o : nuoviOggetti) {
            System.out.println(o.getDescription());
            if (!stanzaCorrente.getObjects().contains(o)) {
                stanzaCorrente.getObjects().add(o);
            }
        }
    }
}
