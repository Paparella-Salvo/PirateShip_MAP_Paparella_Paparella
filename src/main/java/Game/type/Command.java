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
import java.util.Objects;
import java.util.Set;

/**
 * Rappresenta i comandi del gioco.
 * Contiene il tipo del comando, il nome principale e possibili alias.
 */
public class Command {

    private final CommandType type;
    private final String name;
    private Set<String> alias = new HashSet<>();

    /**
     * Costruttore del comando.
     * @param type tipo del comando
     * @param name nome principale del comando
     */
    public Command(CommandType type, String name) {
        this.type = type;
        this.name = name;
        this.alias = new HashSet<>();
        this.alias.add(name.toLowerCase());
    }

    /**
     * Restituisce il nome principale del comando.
     * @return nome del comando
     */
    public String getName() {
        return name;
    }

    /**
     * Restituisce il tipo del comando.
     * @return tipo del comando
     */
    public CommandType getType() {
        return type;
    }

    /**
     * Restituisce gli alias del comando.
     * @return set di alias
     */
    public Set<String> getAlias() {
        return alias;
    }

    /**
     * Imposta gli alias del comando a partire da un array di stringhe.
     * @param alias array di alias
     */
    public void setAlias(String[] alias) {
        this.alias = new HashSet<>(Arrays.asList(alias));
    }

    /**
     * Restituisce l'hashcode del comando basato sul tipo.
     * @return hashcode del comando
     */
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 97 * hash + Objects.hashCode(this.type);
        return hash;
    }

    /**
     * Confronta due comandi in base al tipo.
     * @param obj oggetto da confrontare
     * @return true se i comandi hanno lo stesso tipo
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        final Command other = (Command) obj;
        return this.type == other.type;
    }
}



