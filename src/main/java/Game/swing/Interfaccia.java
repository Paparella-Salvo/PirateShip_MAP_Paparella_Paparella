/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Game.swing;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */
import Game.socket.Client;
import Game.socket.Score;

import java.util.List;
import javax.swing.JOptionPane;

/**
 * Classe che gestisce il Menu Principale (GUI) del gioco.
 * È il punto di ingresso grafico per l'utente
 */
public class Interfaccia extends javax.swing.JFrame {
    
    // Variabili per passare i dati al gioco
    private String nomeGiocatore = "Anonimo";
    private boolean confermato = false; // Diventa true quando premi Gioca
    
    /**
     * Costruttore del Menu Principale.
     * Inizializza i componenti grafici
     */
    public Interfaccia() {
        initComponents();
        this.setLocationRelativeTo(null);
        jTextField2.setOpaque(false);
        jTextField2.setBackground(new java.awt.Color(0,0,0,0));
        jTextField2.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        jTextField2.setEditable(false); // Impedisce di cancellare il titolo
        jTextField2.setFocusable(false);
    }
    
    /**
     * Restituisce il nome inserito dall'utente.
     * Utilizzato dall'Engine per creare l'oggetto Player.
     * @return il nickname scelto o "Anonimo" di default.
     */
    public String getNomeGiocatore() {
        return nomeGiocatore;
    }
    
     /**
     * Verifica se l'utente ha confermato l'inizio della partita.
     * Utilizzato nel ciclo di attesa (loop) dell'Engine.
     * @return true se il pulsante "Gioca" è stato premuto, false altrimenti.
     */
    public boolean isConfermato() {
        return confermato;
    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jDialog1 = new javax.swing.JDialog();
        jPanel1 = new javax.swing.JPanel();
        jTextField2 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setToolTipText("");
        jPanel1.setLayout(null);

        jTextField2.setFont(new java.awt.Font("Blackadder ITC", 0, 36)); // NOI18N
        jTextField2.setText("Pirate Ship");
        jTextField2.setBorder(null);
        jPanel1.add(jTextField2);
        jTextField2.setBounds(380, 280, 150, 60);

        jLabel1.setFont(new java.awt.Font("Berlin Sans FB", 0, 12)); // NOI18N
        jLabel1.setText("Username");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(430, 340, 61, 14);

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField1);
        jTextField1.setBounds(370, 360, 170, 20);

        jButton1.setFont(new java.awt.Font("Berlin Sans FB", 0, 12)); // NOI18N
        jButton1.setText("Gioca");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(250, 470, 72, 21);

        jButton2.setFont(new java.awt.Font("Berlin Sans FB", 0, 12)); // NOI18N
        jButton2.setText("Classifica");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(580, 470, 85, 21);

        jLabel3.setIcon(new javax.swing.ImageIcon("C:\\Users\\salva\\Desktop\\Uni\\Metodi Avanzati di Programmazione\\PirateShip\\pirata_sfondo.jpg")); // NOI18N
        jLabel3.setText("jLabel3");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(230, 90, 450, 430);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(50, 0, 1010, 660);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed

    }//GEN-LAST:event_jTextField1ActionPerformed
    
    /**
     * Gestisce il click sul pulsante "Gioca".
     * @param evt evento del click
     */
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        String testo = jTextField1.getText().trim();
        if(!testo.isEmpty()){
            this.nomeGiocatore = testo;
        } else {
            this.nomeGiocatore = "";
        }
        // Segnala che siamo pronti
        this.confermato = true;
        // Chiudi la finestra
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed
    
    /**
     * Gestisce il click sul pulsante "Classifica".
     * Tenta di connettersi al Server per recuperare i punteggi e aprire la finestra dedicata.
     * In caso di server spento o errori di rete, mostra un popup di errore.
     * @param evt evento del click
     */
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            // Configurazione connessione (identica a quella in Avventura.java)
            String host = "localhost";
            int port = 7777;
            
            // Creiamo il client per chiedere i punteggi
            Client client = new Client(host, port);
            List<Score> classificaDati = client.getScores();
            
            // Creiamo la finestra della classifica
            Classifica finestraClassifica = new Classifica();
            
            // Impostiamo che chiudendo la classifica NON si chiuda tutto il gioco
            finestraClassifica.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
            
            // Centriamo la finestra
            finestraClassifica.setLocationRelativeTo(null);
            
            // Riempiamo la tabella e mostriamo la finestra
            finestraClassifica.riempiTabella(classificaDati);
            finestraClassifica.setVisible(true);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Impossibile recuperare la classifica. Il server è attivo?", 
                "Errore di Connessione", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    
    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
