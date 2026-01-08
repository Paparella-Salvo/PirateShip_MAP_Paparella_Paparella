/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.character;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.scenario.Player;

/**
 * Classe astratta che rappresenta un personaggio del gioco.
 */
public abstract class Personaggio {
 
    protected String nome;
    protected String descrizione;
    protected String dialogo;
    
    /**
     * Crea un personaggio con nome e descrizione.
     * @param nome nome del personaggio
     * @param descrizione descrizione del personaggio
     */
    public Personaggio(String nome, String descrizione) {
        this.nome = nome;
        this.descrizione = descrizione;
    }

    /**
     * Restituisce il nome del personaggio.
     * @return nome del personaggio
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce la descrizione del personaggio.
     * @return descrizione del personaggio
     */
    public String getDescrizione() {
        return descrizione;
    }
    
    /**
     * Restituisce il dialogo del personaggio.
     * @return dialogo del personaggio
     */
    public String getDialogo(){
        return dialogo;
    }

    /**
     * Gestisce l'interazione con il giocatore.
     * @param giocatore giocatore che interagisce
     * @return risposta testuale del personaggio
     */
    public abstract String interagisci(Player giocatore); 
}
