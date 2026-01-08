/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Game;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.parser.ParserOutput;

/**
 * Interfaccia per la gestione degli osservatori del gioco.
 */
public interface GameObserver {
    
    /**
     * Aggiorna lo stato del gioco in base al comando analizzato.
     * 
     * @param description stato corrente del gioco
     * @param parserOutput risultato del parsing del comando
     * @return risposta testuale generata dall'osservatore
     */
    public String update(GameDescription description, ParserOutput parserOutput);
}
