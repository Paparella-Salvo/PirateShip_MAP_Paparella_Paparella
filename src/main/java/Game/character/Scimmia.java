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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Personaggio che propone un enigma o uno scambio per ottenere un oggetto.
 */
public class Scimmia extends Personaggio{
    
    private static final Scanner scannerCondiviso = new Scanner(System.in);
    private boolean enigmaRisolto = false;
    private boolean haGiaParlato = false;
    private boolean haRicevutoBanana = false;
    private GameDescription game;
    
    private AdvObject ago;

    /**
     * Crea il personaggio scimmia con nome e descrizione.
     */
    public Scimmia() {
        super("Scimmia", "Abu, la creaturina pelosa parlante che avete adottato in una delle vostre missioni. Ha il vizio di rubare tutto ciò che luccica.");
    }

    /**
     * Imposta l'oggetto ago da consegnare.
     * @param ago oggetto ago
     */
    public void setAgo(AdvObject ago) { 
        this.ago = ago;
    }

    /**
     * Imposta il riferimento al gioco.
     * @param game descrizione del gioco corrente
     */
    public void setGameDescription(GameDescription game) {
        this.game = game;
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
     * Gestisce il dialogo e le scelte del giocatore.
     * @return testo del dialogo
     */
    public String getDialogo() {
        if (enigmaRisolto) {
            return "Scimmia: Ti ho già dato l'ago!";
        }
        int scelta = -1;
        
        System.out.println(
                "Scimmia: Ti do due opzioni:\n" +
                "1. Se mi dai una banana ti consegnerò quel che vuoi\n" +
                "2. Risolvi il mio enigma, potrei darti quello che cerchi...\n" +
                "Cosa scegli?"
            );
        while (true) {
            System.out.print("> ");
            String input = scannerCondiviso.nextLine().trim();
            try {
                scelta = Integer.parseInt(input);
                if (scelta == 1 || scelta == 2) {
                    break;
                }
                System.out.println("Scelta non valida. Inserisci 1 o 2.");
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido (1 o 2).");
            }
        }

        GameRoom stanzaCorrente = game.getCurrentRoom();
        List<AdvObject> inventario = game.getInventory().getList();
        final int idBanana = 5;

        switch (scelta) {
            case 1:
                AdvObject banana = cercaOggettoNellInventario(idBanana);
                if (banana != null) {
                    System.out.println("Stai consegnando " + banana.getName());
                    LasciaBanana(stanzaCorrente, inventario);
                } else {
                    System.out.println("Scimmia: Non hai ciò che voglio... ma puoi provare con l'enigma!");
                    interagisciConUtente(stanzaCorrente, inventario);
                }
                break;
            case 2:
                interagisciConUtente(stanzaCorrente, inventario);
                break;
        }
        return "";
    }

    /**
     * Gestisce la risoluzione dell'enigma.
     * @param stanzaCorrente stanza corrente del gioco
     * @param inventario inventario del giocatore
     */
    public void interagisciConUtente(GameRoom stanzaCorrente, List<AdvObject> inventario) {
        
        if (!haGiaParlato) {
            System.out.println("ENIGMA");
            System.out.println("Scimmia: Più sono alta, più sono giovane...");
            haGiaParlato = true;           
        }

        Map<String, Runnable> reazioni = new HashMap<>();
        reazioni.put("candela", () -> {
            lasciaAgoInStanza(stanzaCorrente);
            enigmaRisolto = true;
            System.out.println("Scimmia: Giusto! Ho lasciato cadere qualcosa...");
        });
        
        boolean rispostaCorretta = false;
        
        while(!rispostaCorretta){
            System.out.print("La tua risposta: ");
            String risposta = scannerCondiviso.nextLine().toLowerCase().trim();
            
            if (risposta.equalsIgnoreCase("indietro")) {
                System.out.println("Scimmia: Torna quando avrai la risposta.");
                haGiaParlato = false; 
                return;
            }
            
            if(reazioni.containsKey(risposta)){
                reazioni.get(risposta).run();
                rispostaCorretta = true;
            } else {
                System.out.println("Scimmia: Risposta sbagliata!");
                haGiaParlato = false;
            }
        }
    }

    /**
     * Gestisce la consegna della banana alla scimmia.
     * @param stanzaCorrente stanza corrente
     * @param inventario inventario del giocatore
     */
    public void LasciaBanana(GameRoom stanzaCorrente, List<AdvObject> inventario){
        int idBanana = 5;
        AdvObject banana = cercaOggettoNellInventario(idBanana);
        banana.setDeliverable(true);
        inventario.remove(banana); 
        haRicevutoBanana = true;
        enigmaRisolto = true;
        lasciaAgoInStanza(stanzaCorrente);
        System.out.println("Scimmia: Oooh! Banana!Ho lasciato cadere qualcosa...");
    }
        
    /**
     * Lascia l'ago nella stanza corrente.
     * @param stanza stanza in cui lasciare l'oggetto
     */
    private void lasciaAgoInStanza(GameRoom stanza) {
        ago.setPickupable(true);
        stanza.getObjects().add(ago);
        ago.setDeliverable(true);
    }
    
    /**
     * Cerca un oggetto nell'inventario tramite ID.
     * @param idOggetto identificativo dell'oggetto
     * @return oggetto trovato o null
     */
    private AdvObject cercaOggettoNellInventario(int idOggetto) {
        for (AdvObject o : game.getInventory().getList()) {
            if (o.getID() == idOggetto) {
                return o;
            }
        }
        return null;
    }  
}
