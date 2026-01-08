/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.scenario;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */

import Game.GameDescription;
import Game.character.Carpentiere;
import Game.character.Cuoca;
import Game.character.Scimmia;
import Game.character.SpiritoDelMare;
import Game.parser.Parser;
import Game.type.AdvObject;
import Game.type.CommandType;
import Game.type.GameRoom;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/**
 * Classe per l'inizializzazione della nave e del gioco.
 * Si occupa di creare le stanze, collegarle tra loro e popolare la nave con oggetti e personaggi.
 */
public class ShipSetup {

    private GameDescription game;
    Map<String, GameRoom> byName = new HashMap<>();
    Map<Integer, GameRoom> byId = new HashMap<>();

    /**
     * Costruttore della classe ShipSetup.
     * @param game istanza di GameDescription su cui operare
     */
    public ShipSetup(GameDescription game) {
        this.game = game;
    }

    /**
     * Configura le stanze della nave.
     * Carica le stanze da file, le crea e collega le uscite.
     */
    public void ShipSetting() {
        // Caricamento stanze da file
        Parser parser = new Parser(new HashSet<>());
        List<Parser.DatiStanza> listaStanze;

        try {
            listaStanze = parser.parserStanze("Descrizione_Stanze.txt");
        } catch (Exception e) {
            System.err.println("Errore nel caricamento del file delle stanze: " + e.getMessage());
            return;
        }

        // Creazione stanze
        for (Parser.DatiStanza ds : listaStanze) {
            GameRoom stanza = new GameRoom(ds.id, ds.nome, ds.descrizione);
            game.getRooms().add(stanza);
            byName.put(ds.nome, stanza);
            byId.put(ds.id, stanza);
        }

        // Collegamento stanze e direzioni bloccate
        for (Parser.DatiStanza ds : listaStanze) {
            GameRoom stanzaCorrente = byId.get(ds.id);

            for (Map.Entry<CommandType, String> entry : ds.uscite.entrySet()) {
                CommandType direzione = entry.getKey();
                String valore = entry.getValue();

                if (valore == null || valore.isBlank()) continue;

                if (byName.containsKey(valore)) {
                    GameRoom stanzaDestinazione = byName.get(valore);
                    stanzaCorrente.setStanzaInDirezione(direzione, stanzaDestinazione);
                } else {
                    stanzaCorrente.setDirezioneBloccata(direzione, valore);
                }
            }
        }
    }

    /**
     * Popola la nave con oggetti e personaggi.
     * Aggiunge oggetti nelle stanze e personaggi con interazioni specifiche.
     */
    public void PopulationShip() {

        // Aggiunta oggetti
        GameRoom Cabina = byName.get("Cabina");
        AdvObject bussola_rotta = new AdvObject(0, "bussola_rotta",
                "Sotto il tavolo davanti a te, scopri che la tua bussola è rotta ...", "Carpentiere");
        bussola_rotta.setAlias(new String[]{"bussola", "bussola rotta"});
        bussola_rotta.setDeliverable(true);
        bussola_rotta.setDestinatario("Carpentiere");
        bussola_rotta.setStanzaDestinazione("Corridoio");
        Cabina.addOggettoInDirezione(CommandType.NORTH, bussola_rotta);

        GameRoom Stiva = byName.get("Stiva");
        AdvObject chiave = new AdvObject(1, "chiave",
                "Mentre rovisti nelle casse, noti una chiave ...");
        chiave.setAlias(new String[]{"chiavi"});
        Stiva.addOggettoInDirezione(CommandType.SOUTH, chiave);

        GameRoom Ponte = byName.get("Ponte");
        AdvObject ago = new AdvObject(2, "ago", "Un pezzo di metallo sottile e luccicante.");
        ago.setAlias(new String[]{"aghi"});
        ago.setDeliverable(true);
        ago.setDestinatario("Carpentiere");
        ago.setStanzaDestinazione("Corridoio");

        GameRoom Timone = byName.get("Timone");
        AdvObject mappa = new AdvObject(3, "mappa", "Mappa del tesoro");
        mappa.setAlias(new String[]{"cartina"});

        GameRoom Corridoio = byName.get("Corridoio");
        AdvObject BussolaRiparata = new AdvObject(4, "bussola", "Una bussola perfettamente riparata");
        BussolaRiparata.setAlias(new String[]{"bussola aggiustata", "bussola riparata"});

        // Aggiunta personaggi
        Carpentiere carpentiere = new Carpentiere();
        carpentiere.setGameDescription(game);
        Corridoio.addPersonaggi(carpentiere);
        carpentiere.setBussolaRiparata(BussolaRiparata);

        GameRoom Cambusa = byName.get("Cambusa");
        Cuoca cuoca = new Cuoca();
        cuoca.setGameDescription(game);
        Cambusa.addPersonaggi(cuoca);

        Scimmia scimmia = new Scimmia();
        scimmia.setGameDescription(game);
        Ponte.addPersonaggi(scimmia);
        scimmia.setAgo(ago);

        SpiritoDelMare spirito = new SpiritoDelMare();
        spirito.setGameDescription(game);
        Timone.addPersonaggi(spirito);
        spirito.setMappa(mappa);
    }
}

