/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.parser;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.Utils;
import Game.character.Personaggio;
import Game.type.AdvObject;
import Game.type.CommandType;
import Game.type.Command;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Classe Parser che gestisce l'interpretazione dei comandi e la lettura dei dati delle stanze.
 * Filtra le stopwords, identifica comandi, oggetti e personaggi dai token dell'input.
 */
public class Parser {

    private final Set<String> stopwords;

    /**
     * Costruttore del parser.
     * @param stopwords insieme di parole da ignorare durante il parsing
     */
    public Parser(Set<String> stopwords) {
        this.stopwords = stopwords;
    }
    
    /**
     * Classe interna per rappresentare i dati di una stanza.
     */
    public static class DatiStanza {
        public int id;
        public String nome;
        public String descrizione;
        public Map<CommandType, String> uscite = new HashMap<>();
    }

    /**
     * Legge un file di definizione delle stanze e crea gli oggetti DatiStanza.
     * @param path percorso del file delle stanze
     * @return lista di DatiStanza lette dal file
     * @throws IOException se il file non può essere letto
     */
    public List<DatiStanza> parserStanze(String path) throws IOException {

        List<DatiStanza> stanze = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;
        DatiStanza stanza = null;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            if (line.startsWith("# ID:")) {
                stanza = new DatiStanza();
                stanza.id = Integer.parseInt(line.split(":")[1].trim());
                stanze.add(stanza);
            }
            else if (line.startsWith("NOME:")) {
                stanza.nome = line.substring(5).trim();
            }
            else if (line.startsWith("DESCRIZIONE:")) {
                String nuovaParte = line.substring(12).trim();
                if (stanza.descrizione == null || stanza.descrizione.isEmpty()) {
                    stanza.descrizione = nuovaParte;
                } else {
                    stanza.descrizione += "\n" + nuovaParte;
                }
            }
            else if (line.startsWith("USCITA_")) {
                String[] parts = line.split(":", 2);
                String dir = parts[0].replace("USCITA_", "").trim();
                String value = parts.length > 1 ? parts[1].trim() : "";

                // Converte la direzione in CommandType
                CommandType ct = CommandType.valueOf(dir);
                stanza.uscite.put(ct, value);
            }
        }
        br.close();
        return stanze;
    }

    /**
     * Trova l'indice di un comando nella lista dei comandi dato un token.
     * @param token parola da cercare
     * @param comandi lista di comandi disponibili
     * @return indice del comando se trovato, -1 altrimenti
     */
    private int trovaComando(String token, List<Command> comandi) {
        for (int i = 0; i < comandi.size(); i++) {
            Command cmd = comandi.get(i);
            if (cmd.getName().equalsIgnoreCase(token) || 
                (cmd.getAlias() != null && cmd.getAlias().contains(token))) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Trova l'indice di un oggetto nella lista degli oggetti dato un token.
     * @param token parola da cercare
     * @param oggetti lista di oggetti disponibili
     * @return indice dell'oggetto se trovato, -1 altrimenti
     */
    private int trovaOggetto(String token, List<AdvObject> oggetti) {
        for (int i = 0; i < oggetti.size(); i++) {
            AdvObject obj = oggetti.get(i);
            if (obj.getName().equalsIgnoreCase(token) || 
                (obj.getAlias() != null && obj.getAlias().contains(token))) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Analizza l'input del giocatore e restituisce un oggetto ParserOutput
     * contenente il comando, oggetti e personaggio coinvolti.
     * @param input input del giocatore
     * @param comandi lista di comandi disponibili
     * @param oggetti lista di oggetti presenti nella stanza
     * @param inventario lista di oggetti presenti nell'inventario
     * @param personaggi lista di personaggi presenti nella stanza
     * @return ParserOutput contenente il comando e gli oggetti/personaggi identificati
     */
    public ParserOutput parserOut(String input, List<Command> comandi, List<AdvObject> oggetti, List<AdvObject> inventario, List<Personaggio> personaggi) {
        List<String> tokens = Utils.parseString(input, stopwords);
        if (tokens.isEmpty()) return null;

        int iComando = trovaComando(tokens.get(0), comandi);
        if (iComando == -1) return new ParserOutput(null, null, null, null);

        AdvObject oggStanza = null; 
        AdvObject oggInventario = null; 
        Personaggio personaggioTarget = null;

        for (int i = 1; i < tokens.size(); i++) {
            String token = tokens.get(i);

            // Cerca tra i personaggi
            for (Personaggio p : personaggi) {
                if (p.getNome().toLowerCase().contains(token.toLowerCase())) {
                    personaggioTarget = p;
                    break;
                }
            }
            if (personaggioTarget != null) continue;

            // Cerca oggetti nella stanza
            int idx = trovaOggetto(token, oggetti);
            if (idx != -1) {
                if (oggStanza == null) oggStanza = oggetti.get(idx);
                else if (oggInventario == null) oggInventario = oggetti.get(idx);
                continue;
            }

            // Cerca oggetti nell'inventario
            idx = trovaOggetto(token, inventario);
            if (idx != -1) {
                if (oggStanza == null) oggStanza = inventario.get(idx);
                else if (oggInventario == null) oggInventario = inventario.get(idx);
            }
        }
        
        return new ParserOutput(comandi.get(iComando), oggStanza, oggInventario, personaggioTarget);
    }
}


