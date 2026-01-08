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
import Game.database.Database;
import Game.scenario.Player;
import Game.type.AdvObject;
import Game.type.GameRoom;

import java.util.Scanner;
import java.util.List;

/**
 * Personaggio che offre cibo al giocatore tramite una scelta da database.
 */
public class Cuoca extends Personaggio {

    private static final Scanner scannerCondiviso = new Scanner(System.in);
    private GameDescription game;
    
    /**
     * Crea il personaggio cuoca con nome e descrizione.
     */
    public Cuoca() {
        super("Cuoca", "una donna energica con un mestolo in mano.");
    }
    
    /**
     * Imposta il riferimento al gioco.
     * @param game descrizione del gioco corrente
     */
    public void setGameDescription(GameDescription game) {
        this.game = game;
    }
    
    /**
     * Gestisce l'interazione con il giocatore e la scelta del cibo.
     * @param giocatore giocatore che interagisce
     * @return stringa di risposta del personaggio
     */
    @Override
    public String interagisci(Player giocatore) {
        Database.inizializzaDatabase(); 
        GameRoom stanzaCorrente = game.getCurrentRoom();
        int scelta = -1;
        List<String> listaCibi = Database.getCibiDalDatabase();

        if (listaCibi.isEmpty()) {
            return "La cuoca non ha cibo da offrirti.";
        }

        System.out.println("cuoca: cosa vuoi mangiare?");
        for (int i = 0; i < listaCibi.size(); i++) {
            System.out.println((i + 1) + ". " + listaCibi.get(i));
        }

        while (true) {
            System.out.print("Inserisci il numero della tua scelta: ");
            String input = scannerCondiviso.nextLine().trim();

            try {
                scelta = Integer.parseInt(input);

                if (scelta >= 1 && scelta <= listaCibi.size()) {
                    break;
                } else {
                    System.out.println("Scelta non valida. Riprova.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido.");
            }
        }

        String ciboScelto = listaCibi.get(scelta - 1);
        AdvObject ciboSelezionato = new AdvObject(scelta + 4, ciboScelto, "");
        ciboSelezionato.setPickupable(true);
        stanzaCorrente.getObjects().add(ciboSelezionato);

        System.out.println("La cuoca ti appoggia sul tavolo " + ciboSelezionato.getName());

        return "";
    } 
}
