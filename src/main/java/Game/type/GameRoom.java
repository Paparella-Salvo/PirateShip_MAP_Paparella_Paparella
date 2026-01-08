/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.type;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.character.Personaggio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Rappresenta una stanza del gioco.
 * Contiene oggetti, personaggi, direzioni e informazioni sulla stanza.
 */
public class GameRoom {

    private final int id;
    private String name;
    private String description;
    private String look;
    private final Map<CommandType, List<AdvObject>> oggettiPerDirezione = new HashMap<>();
    private boolean visible = true;
    private GameRoom south = null;
    private GameRoom north = null;
    private GameRoom east = null;
    private GameRoom west = null;
    private final List<AdvObject> objects = new ArrayList<>();
    private final List<Personaggio> personaggi = new ArrayList<>();
    private final Map<CommandType, String> direzioniBloccate = new HashMap<>();

    /**
     * Costruttore della stanza.
     * @param id id univoco della stanza
     * @param name nome della stanza
     * @param description descrizione della stanza
     */
    public GameRoom(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    /**
     * Restituisce il nome della stanza.
     * @return nome della stanza
     */
    public String getName() {
        return name;
    }

    /**
     * Imposta il nome della stanza.
     * @param name nome della stanza
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Restituisce la descrizione della stanza.
     * @return descrizione della stanza
     */
    public String getDescription() {
        return description;
    }

    /**
     * Imposta la descrizione della stanza.
     * @param description nuova descrizione
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Verifica se la stanza è visibile.
     * @return true se visibile, false altrimenti
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Imposta la visibilità della stanza.
     * @param visible true se la stanza deve essere visibile
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    /**
     * Restituisce la stanza collegata in una direzione.
     * @param dir direzione
     * @return stanza collegata o null se non presente
     */
    public GameRoom getStanzaInDirezione(CommandType dir) {
        return switch (dir) {
            case NORTH -> north;
            case SOUTH -> south;
            case EAST -> east;
            case WEST -> west;
            default -> null;
        };
    }

    /**
     * Imposta una stanza collegata in una direzione.
     * @param dir direzione
     * @param stanza stanza da collegare
     */
    public void setStanzaInDirezione(CommandType dir, GameRoom stanza) {
        switch (dir) {
            case NORTH -> this.north = stanza;
            case SOUTH -> this.south = stanza;
            case EAST -> this.east = stanza;
            case WEST -> this.west = stanza;
            default -> {}
        }
    }

    /**
     * Restituisce gli oggetti presenti nella stanza.
     * @return lista di oggetti
     */
    public List<AdvObject> getObjects() {
        return objects;
    }

    /**
     * Aggiunge un oggetto alla stanza.
     * @param o oggetto da aggiungere
     */
    public void addObjects(AdvObject o) {
        objects.add(o);
    }

    /**
     * Restituisce l'id della stanza.
     * @return id della stanza
     */
    public int getId() {
        return id;
    }

    /**
     * Calcola l'hashcode della stanza.
     * @return hashcode basato sull'id
     */
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 83 * hash + this.id;
        return hash;
    }

    /**
     * Confronta due stanze in base all'id.
     * @param obj oggetto da confrontare
     * @return true se gli id coincidono
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final GameRoom other = (GameRoom) obj;
        return this.id == other.id;
    }

    /**
     * Restituisce il testo da visualizzare quando si osserva la stanza.
     * @return testo della stanza
     */
    public String getLook() {
        return look;
    }

    /**
     * Imposta il testo da visualizzare quando si osserva la stanza.
     * @param look testo da impostare
     */
    public void setLook(String look) {
        this.look = look;
    }

    /**
     * Restituisce un oggetto dalla stanza dato l'id.
     * @param id id dell'oggetto
     * @return oggetto corrispondente o null se non trovato
     */
    public AdvObject getObject(int id) {
        for (AdvObject o : objects) {
            if (o.getID() == id) return o;
        }
        return null;
    }

    /**
     * Restituisce la lista dei personaggi presenti nella stanza.
     * @return lista di personaggi
     */
    public List<Personaggio> getPersonaggi() {
        return personaggi;
    }

    /**
     * Aggiunge un personaggio alla stanza.
     * @param p personaggio da aggiungere
     */
    public void addPersonaggi(Personaggio p) {
        personaggi.add(p);
    }

    /**
     * Aggiunge un oggetto associato a una direzione specifica.
     * @param direzione direzione
     * @param oggetto oggetto da aggiungere
     */
    public void addOggettoInDirezione(CommandType direzione, AdvObject oggetto) {
        oggettiPerDirezione.computeIfAbsent(direzione, k -> new ArrayList<>()).add(oggetto);
    }

    /**
     * Restituisce gli oggetti associati a una direzione.
     * @param direzione direzione
     * @return lista di oggetti
     */
    public List<AdvObject> getOggettiPerDirezione(CommandType direzione) {
        return oggettiPerDirezione.getOrDefault(direzione, new ArrayList<>());
    }

    /**
     * Blocca una direzione con un messaggio.
     * @param direzione direzione da bloccare
     * @param messaggio messaggio da mostrare
     */
    public void setDirezioneBloccata(CommandType direzione, String messaggio) {
        direzioniBloccate.put(direzione, messaggio);
    }

    /**
     * Verifica se una direzione è bloccata.
     * @param direzione direzione da controllare
     * @return true se bloccata
     */
    public boolean haDirezioneBloccata(CommandType direzione) {
        return direzioniBloccate.containsKey(direzione);
    }

    /**
     * Restituisce il messaggio di una direzione bloccata.
     * @param direzione direzione da controllare
     * @return messaggio associato
     */
    public String getMessaggioDirezioneBloccata(CommandType direzione) {
        return direzioniBloccate.get(direzione);
    }
}