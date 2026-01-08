/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.type;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Rappresenta un oggetto presente nel gioco.
 * Contiene informazioni su nome, descrizione, alias, possibilità di essere raccolto o consegnato
 * e destinazione/target per la consegna.
 */
public class AdvObject {

    private final int id;
    private String name;
    private String description;
    private Set<String> alias;
    private String NamePersonaggio;
    private boolean pickupable = true;
    private boolean deliverable = false;
    private String destinatario;
    private String stanzaDestinazione;

    /**
     * Costruttore principale di AdvObject.
     * @param id identificativo univoco dell'oggetto
     * @param name nome dell'oggetto
     * @param description descrizione dell'oggetto
     */
    public AdvObject(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.alias = new HashSet<>();
    }

    /**
     * Costruttore con riferimento al personaggio associato.
     * @param id identificativo univoco dell'oggetto
     * @param name nome dell'oggetto
     * @param description descrizione dell'oggetto
     * @param NamePersonaggi nome del personaggio legato all'oggetto
     */
    public AdvObject(int id, String name, String description, String NamePersonaggi) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.NamePersonaggio = NamePersonaggio;
    }

    /**
     * Restituisce l'ID dell'oggetto.
     * @return id univoco dell'oggetto
     */
    public int getID() {
        return id;
    }

    /**
     * Restituisce il nome dell'oggetto.
     * @return nome dell'oggetto
     */
    public String getName() {
        return name;
    }

    /**
     * Imposta il nome dell'oggetto.
     * @param name nuovo nome
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Restituisce la descrizione dell'oggetto.
     * @return descrizione
     */
    public String getDescription() {
        return description;
    }

    /**
     * Imposta la descrizione dell'oggetto.
     * @param description nuova descrizione
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Restituisce il nome del personaggio legato all'oggetto.
     * @return nome del personaggio associato
     */
    public String getNamePersonaggi() {
        return NamePersonaggio;
    }

    /**
     * Controlla se l'oggetto può essere raccolto.
     * @return true se può essere raccolto
     */
    public boolean isPickupable() {
        return pickupable;
    }

    /**
     * Imposta se l'oggetto può essere raccolto.
     * @param pickupable true se raccolgibile
     */
    public void setPickupable(boolean pickupable) {
        this.pickupable = pickupable;
    }

    /**
     * Controlla se l'oggetto può essere consegnato.
     * @return true se consegnabile
     */
    public boolean isDeliverable() {
        return deliverable;
    }

    /**
     * Imposta se l'oggetto può essere consegnato.
     * @param deliverable true se consegnabile
     */
    public void setDeliverable(boolean deliverable) {
        this.deliverable = deliverable;
    }

    /**
     * Restituisce gli alias dell'oggetto.
     * @return set di alias
     */
    public Set<String> getAlias() {
        return alias;
    }

    /**
     * Imposta gli alias dell'oggetto.
     * @param alias set di alias
     */
    public void setAlias(Set<String> alias) {
        this.alias = alias;
    }

    /**
     * Imposta gli alias a partire da un array di stringhe.
     * @param alias array di alias
     */
    public void setAlias(String[] alias) {
        this.alias = new HashSet<>(Arrays.asList(alias));
    }

    /**
     * Restituisce il destinatario dell'oggetto.
     * @return nome del destinatario
     */
    public String getDestinatario() {
        return destinatario;
    }

    /**
     * Imposta il destinatario dell'oggetto.
     * @param destinatario nome del destinatario
     */
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    /**
     * Restituisce la stanza in cui l'oggetto deve essere consegnato.
     * @return nome della stanza destinazione
     */
    public String getStanzaDestinazione() {
        return stanzaDestinazione;
    }

    /**
     * Imposta la stanza destinazione per la consegna dell'oggetto.
     * @param stanzaDestinazione nome della stanza
     */
    public void setStanzaDestinazione(String stanzaDestinazione) {
        this.stanzaDestinazione = stanzaDestinazione;
    }

    /**
     * Verifica se l'oggetto può essere consegnato al personaggio specificato nella stanza specificata.
     * @param nomePersonaggio nome del personaggio target
     * @param nomeStanza nome della stanza corrente
     * @return true se l'oggetto è consegnabile
     */
    public boolean canBeDeliveredTo(String nomePersonaggio, String nomeStanza) {
        if (!deliverable) return false;
        if (destinatario != null && !destinatario.equalsIgnoreCase(nomePersonaggio)) return false;
        if (stanzaDestinazione != null && !stanzaDestinazione.equalsIgnoreCase(nomeStanza)) return false;
        return true;
    }

    /**
     * Restituisce l'hashcode dell'oggetto basato sull'ID.
     * @return hashcode
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + this.id;
        return hash;
    }

    /**
     * Verifica se due oggetti sono uguali confrontando l'ID.
     * @param obj oggetto da confrontare
     * @return true se sono lo stesso oggetto
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final AdvObject other = (AdvObject) obj;
        return this.id == other.id;
    }
}
