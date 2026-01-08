/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.impl;
/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.GameDescription;
import Game.type.Command;
import Game.type.CommandType;

/**
 * Classe che inizializza i comandi standard di sistema.
 * Aggiunge comandi di movimento, interazione, inventario e gestione del gioco.
 */
public class SystemCommands {
    private GameDescription game;

    /**
     * Costruttore che riceve la descrizione del gioco.
     * @param game stato corrente del gioco
     */
    public SystemCommands(GameDescription game) {
        this.game = game;
    }
    
    /**
     * Aggiunge i comandi standard al gioco con i rispettivi alias.
     */
    public void Comandi() {
        // Comandi di movimento
        Command nord = new Command(CommandType.NORTH, "nord");
        nord.setAlias(new String[]{"n", "su", "north"});
        game.getCommands().add(nord);

        Command sud = new Command(CommandType.SOUTH, "sud");
        sud.setAlias(new String[]{"s", "giu", "south"});
        game.getCommands().add(sud);

        Command est = new Command(CommandType.EAST, "est");
        est.setAlias(new String[]{"e", "destra", "east"});
        game.getCommands().add(est);

        Command ovest = new Command(CommandType.WEST, "ovest");
        ovest.setAlias(new String[]{"o", "sinistra", "west"});
        game.getCommands().add(ovest);

        // Comando inventario
        Command inventory = new Command(CommandType.INVENTORY, "inventario");
        inventory.setAlias(new String[]{"inv", "apri inventario"});
        game.getCommands().add(inventory);

        // Comando termina gioco
        Command end = new Command(CommandType.END, "end");
        end.setAlias(new String[]{ "fine", "esci", "muori", "exit", "basta"});
        game.getCommands().add(end);

        // Comando raccogli oggetti
        Command pickup = new Command(CommandType.PICK_UP, "raccogli");
        pickup.setAlias(new String[]{"prendi","prendo", "prendilo", "prendila", "raccoglilo", "raccoglila"});
        game.getCommands().add(pickup);

        // Comando dai oggetti a personaggi
        Command give = new Command(CommandType.GIVE, "dai");
        give.setAlias(new String[]{"porgi", "porgo", "consegna", "consegno", "lascio", "lascia"});
        game.getCommands().add(give);

        // Comando parla con personaggi
        Command talk = new Command(CommandType.TALK, "parla");
        talk.setAlias(new String[]{"dialoga", "chiedi", "parlo"});
        game.getCommands().add(talk);
        
        // Comando mostra mappa
        Command apriMappa = new Command(CommandType.SHOW_MAP, "mappa");
        apriMappa.setAlias(new String[]{"mostra", "visualizza"}); 
        game.getCommands().add(apriMappa);
    }
}
