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

/**
 * Personaggio che ripara la bussola se riceve gli oggetti necessari.
 */
public class Carpentiere extends Personaggio {

    private boolean agoConsegnato = false;
    private boolean bussolaConsegnata = false;
    private AdvObject BussolaRiparata;
    private GameDescription game;

    /**
     * Crea il personaggio carpentiere con nome e descrizione.
     */
    public Carpentiere() {
        super("carpentiere", "un uomo con martello");
    }

    /**
     * Imposta il riferimento al gioco.
     * @param game descrizione del gioco corrente
     */
    public void setGameDescription(GameDescription game) {
        this.game = game;
    }

    /**
     * Imposta la bussola riparata da consegnare al giocatore.
     * @param BussolaRiparata oggetto bussola riparata
     */
    public void setBussolaRiparata(AdvObject BussolaRiparata) {
        this.BussolaRiparata = BussolaRiparata;
    }

    /**
     * Gestisce l'interazione con il giocatore.
     * @param giocatore giocatore che interagisce
     * @return risposta testuale del personaggio
     */
    @Override
    public String interagisci(Player giocatore) {
        return getDialogo();
    }

    /**
     * Restituisce il dialogo in base agli oggetti consegnati.
     * @return testo del dialogo
     */
    @Override
    public String getDialogo() {
        GameRoom stanzaCorrente = game.getCurrentRoom();
        
        if (agoConsegnato && bussolaConsegnata) {
            lasciaBussolaInStanza(stanzaCorrente);
            return "\nGrazie, hai consegnato tutto il necessario! Ora posso sistemare la bussola.\nHo lasciato la bussola riparata sul tavolo.";
        } else if (!agoConsegnato && !bussolaConsegnata) {
            return "Capitano,\" dice alzando lo sguardo, \"posso sistemare la tua bussola, ma dovrai lasciarmela e "
                    + "mi serve un ago sottile per rifare il perno magnetico.";
        } else if (!agoConsegnato) {
            return "\nOra mi serve l'ago.";
        } else {
            return "\nOra mi serve la bussola rotta.";
        }
    }
    
    /**
     * Registra la consegna di un oggetto al personaggio.
     * @param obj oggetto consegnato
     */
    public void riceviOggetto(AdvObject obj) { 
        String nomeOggetto = obj.getName().toLowerCase(); 
        if (nomeOggetto.contains("ago")) { 
            agoConsegnato = true; 
        } else if (nomeOggetto.contains("bussola")) { 
            bussolaConsegnata = true; 
        } 
    }
    
    /**
     * Verifica se un oggetto è già stato consegnato.
     * @param nomeOggetto nome dell'oggetto
     * @return true se l'oggetto è stato consegnato
     */
    public boolean oggettoConsegnato(String nomeOggetto) {
        String nome = nomeOggetto.toLowerCase();
        return (nome.contains("ago") && agoConsegnato) || (nome.contains("bussola") && bussolaConsegnata);
    }

    /**
     * Lascia la bussola riparata nella stanza corrente.
     * @param stanza stanza in cui viene lasciato l'oggetto
     */
    private void lasciaBussolaInStanza(GameRoom stanza) {
        BussolaRiparata.setPickupable(true);
        stanza.getObjects().add(BussolaRiparata);
    }
}
