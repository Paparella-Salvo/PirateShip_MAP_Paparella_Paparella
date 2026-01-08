/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.scenario;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.type.AdvObject;
import Game.type.CommandType;
import java.util.List;
import java.util.Map;

/**
 * Classe che rappresenta i dati di una stanza.
 * Contiene nome, descrizione, oggetti presenti, uscite e stanze collegate.
 */
public class RoomData {

    private final String nome;
    private final String descrizione;
    private final List<AdvObject> oggetti;
    private final Map<String, String> uscite; 
    private Map<CommandType, RoomData> usciteCollegate;

    /**
     * Costruttore della stanza.
     * @param nome nome della stanza
     * @param descrizione descrizione della stanza
     * @param oggetti lista di oggetti presenti nella stanza
     * @param uscite mappa delle uscite come stringhe
     */
    public RoomData(String nome, String descrizione, List<AdvObject> oggetti, Map<String, String> uscite) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.oggetti = oggetti;
        this.uscite = uscite;
    }

    /**
     * Restituisce il nome della stanza.
     * @return nome della stanza
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce la descrizione della stanza.
     * @return descrizione della stanza
     */
    public String getDescrizione() {
        return descrizione;
    }

    /**
     * Restituisce gli oggetti presenti nella stanza.
     * @return lista di oggetti
     */
    public List<AdvObject> getOggetti() {
        return oggetti;
    }

    /**
     * Restituisce le uscite della stanza come mappa di stringhe.
     * @return mappa delle uscite
     */
    public Map<String, String> getUscite() {
        return uscite;
    }

    /**
     * Imposta le stanze collegate a questa stanza tramite CommandType.
     * @param usciteCollegate mappa delle uscite collegate
     */
    public void setUsciteCollegate(Map<CommandType, RoomData> usciteCollegate) {
        this.usciteCollegate = usciteCollegate;
    }

    /**
     * Restituisce la stanza collegata in una determinata direzione.
     * @param direzione direzione in cui muoversi
     * @return stanza collegata o null se non esiste
     */
    public RoomData getStanzaInDirezione(String direzione) {
        if (usciteCollegate != null) {
            return usciteCollegate.get(direzione);
        }
        return null;
    }
}
