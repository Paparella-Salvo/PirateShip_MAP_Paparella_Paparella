/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.socket;

/**
 *
 * @author salva
 */
import java.io.Serializable;

/**
 * Rappresenta un punteggio della classifica basato sul tempo di completamento
 * dell'avventura. La classe è serializzabile per consentire l'invio tramite Client–Server
 * e il salvataggio persistente.
 */
public class Score implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;  // nome del giocatore
    private int timeSeconds;  // tempo impiegato in secondi

    /**
     * Costruttore del punteggio.
     * @param username nome del giocatore
     * @param timeSeconds tempo impiegato in secondi
     */
    public Score(String username, int timeSeconds){
        this.username = username;
        this.timeSeconds = timeSeconds;
    }

    /** Restituisce il nome del giocatore */
    public String getUsername() {
        return username;
    }

    /** Restituisce il tempo impiegato in secondi */
    public int getTimeSeconds() {
        return timeSeconds;
    }
}
