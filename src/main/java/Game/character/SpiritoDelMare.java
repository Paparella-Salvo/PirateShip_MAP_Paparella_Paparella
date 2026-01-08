/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.character;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.GameDescription;
import Game.scenario.Player;
import Game.type.AdvObject;
import Game.type.GameRoom;

import java.util.List;
import java.util.Scanner;

/**
 * Personaggio che propone un enigma per consegnare la mappa del tesoro.
 */
public class SpiritoDelMare extends Personaggio {

    private boolean enigmaRisolto = false;
    private boolean haGiaParlato = false;
    private GameDescription game;
    private AdvObject mappa;

    /**
     * Crea lo Spirito del Mare con nome e descrizione.
     */
    public SpiritoDelMare() {
        super("Spirito del Mare", "una figura misteriosa.");
    }
    
    /**
     * Imposta il riferimento al gioco.
     * @param game descrizione del gioco corrente
     */
    public void setGameDescription(GameDescription game) {
        this.game = game;
    }

    /**
     * Imposta la mappa che lo spirito consegnerà.
     * @param mappa oggetto mappa
     */
    public void setMappa(AdvObject mappa) {
        this.mappa = mappa;
    }

    /**
     * Avvia l'interazione con il giocatore.
     * @param giocatore giocatore che interagisce
     * @return risposta testuale del personaggio
     */
    @Override
    public String interagisci(Player giocatore) {
        return getDialogo();
    }
    
    /**
     * Gestisce il dialogo e l'enigma dello spirito.
     * @return testo del dialogo
     */
    public String getDialogo() {
        if (enigmaRisolto) {
            return "Lo Spirito del Mare è sparito ma ti ha già lasciando la mappa del tesoro";
        }
        System.out.println("Solo chi risponderà al mio enigma potrà ricevere la mappa del tesoro. Ascolta bene, Capitano...");
        GameRoom stanzaCorrente = game.getCurrentRoom();
        List<AdvObject> inventario = game.getInventory().getList();
        interagisciConUtente(stanzaCorrente, inventario);   
        return "";
    }
    
    /**
     * Gestisce l'interazione con il giocatore per risolvere l'enigma.
     * @param stanzaCorrente stanza corrente del gioco
     * @param inventario inventario del giocatore
     */
    public void interagisciConUtente(GameRoom stanzaCorrente, List<AdvObject> inventario){
        Scanner scanner = new Scanner(System.in);

        if (!haGiaParlato) {
            System.out.println("Spirito del mare: Non ha bocca, ma può parlare. Cos'è?");
            haGiaParlato = true;           
            System.out.print("La tua risposta: ");
            String risposta = scanner.nextLine();
            
            while(!risposta.equalsIgnoreCase("eco")){
                haGiaParlato = false;
                System.out.println( "Spirito del Mare: Risposta errata. Pensaci ancora.");
                System.out.print("La tua risposta: ");
                risposta = scanner.nextLine();
            }
            enigmaRisolto = true;
            System.out.println("Lo spirito del mare sparisce, ma lascia cadere una mappa del tesoro sul pavimento");
            lasciaMappaInStanza(stanzaCorrente); 
        }
    }
    
    /**
     * Lascia la mappa nella stanza corrente.
     * @param stanza stanza in cui lasciare la mappa
     */
    private void lasciaMappaInStanza(GameRoom stanza) {
        mappa.setPickupable(true);
        stanza.getObjects().add(mappa);
    }
}
