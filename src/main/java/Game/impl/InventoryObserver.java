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
import Game.GameObserver;
import Game.parser.ParserOutput;
import Game.type.AdvObject;
import Game.type.CommandType;
import Game.type.Inventory;

/**
 * Osservatore che gestisce il comando INVENTORY.
 * Mostra gli oggetti presenti nell'inventario del giocatore.
 */
public class InventoryObserver implements GameObserver {

    /**
     * Risponde al comando INVENTORY mostrando il contenuto dell'inventario.
     * @param description stato corrente del gioco
     * @param parserOutput risultato del parsing del comando
     * @return messaggio con la lista degli oggetti nell'inventario o avviso se vuoto
     */
    @Override
    public String update(GameDescription description, ParserOutput parserOutput) {

        StringBuilder msg = new StringBuilder();

        if (parserOutput.getComando().getType() == CommandType.INVENTORY) {

            Inventory inventory = description.getInventory();

            if (inventory.getList().isEmpty()) {
                msg.append("Il tuo inventario è vuoto!");
            } else {
                msg.append("Nel tuo inventario ci sono:\n");
                for (AdvObject o : inventory.getList()) {
                    msg.append("- ").append(o.getName()).append("\n");
                }
            }
        }

        return msg.toString();
    }

}
