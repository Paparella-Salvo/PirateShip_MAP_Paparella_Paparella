/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.scenario.Player;
import Game.type.Command;
import Game.type.GameRoom;
import Game.type.Inventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe astratta che definisce la struttura e i dati principali del gioco.
 */
public abstract class GameDescription {
    
    private final List<GameRoom> rooms = new ArrayList<>();
    private final List<Command> commands = new ArrayList<>();
    private final Inventory inventory = new Inventory();
    private GameRoom currentRoom;   
    private Player giocatore;
    
    /**
     * Restituisce la lista delle stanze del gioco.
     * @return rooms
     */
    public List<GameRoom> getRooms() {
        return rooms;
    }

    /**
     * Restituisce la lista dei comandi disponibili.
     * @return commands
     */
    public List<Command> getCommands() {
        return commands;
    }

    /**
     * Restituisce la stanza corrente.
     * @return currentRoom
     */
    public GameRoom getCurrentRoom() {
        return currentRoom;
    }

    /**
     * Imposta la stanza corrente.
     * @param currentRoom
     */
    public void setCurrentRoom(GameRoom currentRoom) {
        this.currentRoom = currentRoom;
    }

    /**
     * Restituisce l'inventario del giocatore.
     * @return inventory
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Imposta il giocatore del gioco.
     * @param giocatore
     */
    public void setGiocatore(Player giocatore) { 
        this.giocatore = giocatore;
    }

    /**
     * Restituisce il giocatore corrente.
     * @return giocatore
     */
    public Player getGiocatore() {
        return giocatore;
    }

    /**
     * Inizializza i dati del gioco.
     * @throws Exception
     */
    public abstract void init() throws Exception;
}
