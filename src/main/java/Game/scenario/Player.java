/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.scenario;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.type.Inventory;

/**
 * Classe che rappresenta il giocatore.
 * Contiene il nome del giocatore e il suo inventario.
 */
public class Player {

    private final String nome;
    private final Inventory inventario;

    /**
     * Costruttore del giocatore.
     * @param nome nome del giocatore
     * @param inventario inventario associato al giocatore
     */
    public Player(String nome, Inventory inventario) {
        this.nome = nome;
        this.inventario = inventario; 
    }

    /**
     * Restituisce il nome del giocatore.
     * @return nome del giocatore
     */
    public String getNome() {
        return nome;
    }
    
    /**
     * Restituisce l'inventario del giocatore.
     * @return inventario del giocatore
     */
    public Inventory getInventario() {
        return inventario;
    }
}