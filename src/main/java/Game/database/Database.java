/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.database;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe per la gestione del database del gioco.
 * Contiene metodi per inizializzare il database e recuperare dati.
 */
public class Database {

    /**
     * Inizializza il database e la tabella cibo se non esistono.
     * Inserisce i cibi predefiniti.
     */
    public static void inizializzaDatabase() {
        String url = "jdbc:h2:~/avventura"; 
        String user = "sa";
        String password = "";

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement()
        ) {
            // Creazione Tabella Cibo
            String creaTabella = "CREATE TABLE IF NOT EXISTS cibo (" +
                                 "id INT PRIMARY KEY AUTO_INCREMENT, " +
                                 "nome VARCHAR(255) UNIQUE NOT NULL);";
            stmt.executeUpdate(creaTabella);

            // Inserimento cibo predefinito
            String[] cibi = {"banana", "biscotti", "cioccolato"};
            for (String cibo : cibi) {
                String inserisci = "MERGE INTO cibo (nome) KEY(nome) VALUES (?);";
                try (PreparedStatement ps = conn.prepareStatement(inserisci)) {
                    ps.setString(1, cibo);
                    ps.executeUpdate();
                }
            }

        } catch (SQLException e) {
            System.err.println("Errore nella creazione del database: " + e.getMessage());
        }
    }
    
    /**
     * Recupera la lista dei cibi presenti nel database.
     * @return lista di nomi di cibi
     */
    public static List<String> getCibiDalDatabase() {
        List<String> cibi = new ArrayList<>();
        String url = "jdbc:h2:~/avventura";
        String user = "sa";
        String password = "";

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT nome FROM cibo");
        ) {
            while (rs.next()) {
                cibi.add(rs.getString("nome"));
            }
        } catch (SQLException e) {
            System.err.println("Errore nel recupero dei cibi: " + e.getMessage());
        }

        return cibi;
    }

}
