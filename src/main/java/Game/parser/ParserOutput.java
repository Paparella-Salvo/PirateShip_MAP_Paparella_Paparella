/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.parser;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */

import Game.character.Personaggio;
import Game.type.AdvObject;
import Game.type.Command;

/**
 * Classe che rappresenta l'output del parser.
 * Contiene il comando riconosciuto, gli oggetti coinvolti e il personaggio target.
 */
public class ParserOutput {

    private final Command comando;
    private final AdvObject oggStanza;
    private final AdvObject oggInventario;
    private final Personaggio personaggioTarget;

    /**
     * Costruttore dell'output del parser.
     * @param comando comando riconosciuto
     * @param oggStanza oggetto presente nella stanza (se presente)
     * @param oggInventario oggetto presente nell'inventario (se presente)
     * @param personaggioTarget personaggio target del comando (se presente)
     */
    public ParserOutput(Command comando, AdvObject oggStanza, AdvObject oggInventario, Personaggio personaggioTarget) {
        this.comando = comando;
        this.oggStanza = oggStanza;
        this.oggInventario = oggInventario;
        this.personaggioTarget = personaggioTarget;
    }

    /**
     * Restituisce il comando riconosciuto.
     * @return comando
     */
    public Command getComando() {
        return comando;
    }

    /**
     * Restituisce l'oggetto presente nella stanza.
     * @return oggetto stanza o null
     */
    public AdvObject getOggettoStanza() {
        return oggStanza;
    }

    /**
     * Restituisce l'oggetto presente nell'inventario.
     * @return oggetto inventario o null
     */
    public AdvObject getOggettoInventario() {
        return oggInventario;
    }

    /**
     * Restituisce il personaggio target del comando.
     * @return personaggio target o null
     */
    public Personaggio getPersonaggioTarget() {
        return personaggioTarget;
    }

    /**
     * Controlla se il parser ha riconosciuto un comando valido.
     * @return true se il comando è valido, false altrimenti
     */
    public boolean isValid() {
        return comando != null;
    }
}
