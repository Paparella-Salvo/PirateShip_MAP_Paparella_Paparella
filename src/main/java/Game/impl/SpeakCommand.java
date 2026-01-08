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
import Game.character.Personaggio;
import Game.parser.ParserOutput;
import Game.scenario.Player;
import Game.type.CommandType;
import Game.type.GameRoom;

import java.util.List;

/**
 * Classe che gestisce il comando di parlare con i personaggi (TALK).
 */
public class SpeakCommand {

    /**
     * Esegue l'interazione con il primo personaggio presente nella stanza.
     * @param description stato corrente del gioco
     * @param parserOutput risultato del parsing del comando
     * @return dialogo del personaggio o messaggio se la stanza è vuota
     */
    public String update(GameDescription description, ParserOutput parserOutput) {
        if (parserOutput.getComando().getType() != CommandType.TALK) {
            return "Comando non valido per Comando_Parla.";
        }
        
        GameRoom stanza = description.getCurrentRoom();
        List<Personaggio> personaggi = stanza.getPersonaggi();
      
        if (personaggi != null && !personaggi.isEmpty()) {
            Personaggio character = personaggi.get(0); 
            Player giocatore = description.getGiocatore();
            return character.interagisci(giocatore);
        } else {
            return "Non c'è nessuno nella stanza.";
        } 
    }
}
