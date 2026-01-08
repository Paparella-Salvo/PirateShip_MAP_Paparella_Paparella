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
import Game.character.Carpentiere;
import Game.character.Personaggio;
import Game.parser.ParserOutput;
import Game.type.AdvObject;
import java.util.List;

/**
 * Classe che gestisce il comando di consegna oggetti (GIVE).
 * Permette di dare un oggetto a un personaggio nella stanza corrente.
 */
public class GiveCommand {

    /**
     * Esegue l'azione di consegnare un oggetto a un personaggio.
     * @param description stato corrente del gioco
     * @param parserOutput risultato del parsing del comando
     * @return messaggio con il risultato dell'azione
     */
    public String update(GameDescription description, ParserOutput parserOutput) {
        StringBuilder msg = new StringBuilder();

        AdvObject obj = parserOutput.getOggettoStanza();

        if (obj == null) {
            return "Cosa vuoi dare?";
        }

        List<AdvObject> inventario = description.getInventory().getList();
        String stanzaCorrente = description.getCurrentRoom().getName();
        List<Personaggio> personaggi = description.getCurrentRoom().getPersonaggi();

        for (Personaggio p : personaggi) {
            if (obj.canBeDeliveredTo(p.getNome(), stanzaCorrente)) {

                inventario.remove(obj);
                obj.setDeliverable(false);
                
                msg.append("Hai consegnato: ").append(obj.getName());

                // Controlla se il destinatario è un carpentiere e aggiorna il dialogo
                for (Personaggio personaggio : description.getCurrentRoom().getPersonaggi()) {
                    if (personaggio instanceof Carpentiere) {
                        ((Carpentiere) personaggio).riceviOggetto(obj);
                        msg.append(((Carpentiere) personaggio).getDialogo());
                    }
                }
                
                return msg.toString();
            }
        }
        
        return "Non puoi consegnare " + obj.getName() + " qui.";
    }
}
