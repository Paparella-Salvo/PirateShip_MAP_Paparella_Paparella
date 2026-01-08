/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.impl.SystemCommands;
import Game.parser.ParserOutput;
import Game.scenario.ShipSetup;

import java.util.ArrayList;
import java.util.List;


/**
 * Gestisce i dati principali del gioco, l'inizializzazione
 * dell'ambientazione e la comunicazione con gli osservatori.
 */
public class GameData extends GameDescription {
    
    private final List<GameObserver> observers = new ArrayList<>();
    
    /**
    * Aggiunge un osservatore alla lista degli observer del gioco.
    * @param observer l'osservatore da aggiungere, che verrà notificato
    * ad ogni aggiornamento del gioco
    */
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }
    
    /**
    * Notifica tutti gli osservatori eseguendo l'update e restituisce la risposta.
    * @param parserOutput risultato del parsing del comando inserito dal giocatore
    * @return una stringa contenente la concatenazione delle risposte
    * di tutti gli osservatori notificati
    */
    public String notifyObservers(ParserOutput parserOutput) {
        StringBuilder response = new StringBuilder();
        for (GameObserver o : observers) {
            response.append(o.update(this, parserOutput));
        }
        return response.toString();
    }
    
    /**
    * Inizializza l'ambiente di gioco, i comandi e la stanza iniziale.
    * @throws Exception se si verifica un errore durante
    * l'inizializzazione dell'ambiente di gioco
    */
   @Override
    public void init() throws Exception {
        // Inizializzazione Ambientazione
        ShipSetup nave = new ShipSetup(this);
        nave.ShipSetting();
        nave.PopulationShip();
        
        SystemCommands systemCommands = new SystemCommands(this);
        systemCommands.Comandi();
        
        setCurrentRoom(getRooms().get(0));
    }
}