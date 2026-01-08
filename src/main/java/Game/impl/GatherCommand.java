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
import Game.parser.ParserOutput;
import Game.type.CommandType;
import Game.type.AdvObject;

/**
 * Classe che gestisce il comando di raccolta oggetti (PICK_UP).
 */
public class GatherCommand {
    
    /**
     * Esegue l'azione di raccogliere un oggetto nella stanza.
     * Se non viene specificato un oggetto, prende il primo disponibile.
     *
     * @param description stato corrente del gioco
     * @param parserOutput risultato del parsing del comando
     * @return messaggio con il risultato dell'azione
     */
    public String update(GameDescription description, ParserOutput parserOutput) {

        if (parserOutput.getComando().getType() != CommandType.PICK_UP) {
            return "";
        }

        StringBuilder msg = new StringBuilder();
        AdvObject obj = parserOutput.getOggettoStanza();

        // Se non è stato specificato un oggetto, prendo il primo della stanza
        if (obj == null && !description.getCurrentRoom().getObjects().isEmpty()) {
            obj = description.getCurrentRoom().getObjects().get(0);
        }

        if (obj == null) {
            return "Non c'è niente da raccogliere qui.";
        }

        if (!obj.isPickupable() || !description.getCurrentRoom().getObjects().contains(obj)) {
            return "Hai già raccolto quest'oggetto";
        }
       
        description.getInventory().add(obj);
        description.getCurrentRoom().getObjects().remove(obj);
        obj.setPickupable(false);
        msg.append("Hai raccolto: ").append(obj.getName());

        return msg.toString();
    }
}


