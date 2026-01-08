/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.type;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import java.util.ArrayList;
import java.util.List;

/**
 * Rappresenta l'inventario del giocatore.
 * Contiene gli oggetti raccolti durante il gioco.
 */
public class Inventory {

    private List<AdvObject> list = new ArrayList<>();

    /**
     * Restituisce la lista di oggetti presenti nell'inventario.
     * @return lista di oggetti
     */
    public List<AdvObject> getList() {
        return list;
    }

    /**
     * Imposta la lista di oggetti dell'inventario.
     * @param list nuova lista di oggetti
     */
    public void setList(List<AdvObject> list) {
        this.list = list;
    }

    /**
     * Aggiunge un oggetto all'inventario.
     * @param o oggetto da aggiungere
     */
    public void add(AdvObject o) {
        list.add(o);
    }

    /**
     * Rimuove un oggetto dall'inventario.
     * @param o oggetto da rimuovere
     */
    public void remove(AdvObject o) {
        list.remove(o);
    }

    /**
     * Verifica se nell'inventario è presente un oggetto con un determinato id.
     * @param id id dell'oggetto
     * @return true se l'oggetto è presente
     */
    public boolean containsById(int id) {
        return list.stream().anyMatch(o -> o.getID() == id);
    }

    /**
     * Verifica se nell'inventario è presente un oggetto con un determinato nome.
     * @param name nome dell'oggetto
     * @return true se l'oggetto è presente
     */
    public boolean containsByName(String name) {
        return list.stream().anyMatch(o -> o.getName().equalsIgnoreCase(name));
    }
}