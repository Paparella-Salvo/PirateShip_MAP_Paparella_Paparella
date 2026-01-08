/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Game.thread;

/**
 *
 * @author Salvatore Paparella & Sara Paparella
 */

/**
 * Classe Timer che estende Thread per contare il tempo in secondi.
 * Può essere avviato, fermato e restituisce il tempo trascorso in secondi o in formato mm:ss.
 */
public class Timer extends Thread {

    private boolean running = true; // flag per il ciclo del timer
    private int seconds = 0;        // tempo trascorso in secondi

    /**
     * Esecuzione del timer. Incrementa i secondi ogni secondo finché il timer è attivo.
     */
    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(1000); // attende 1 secondo
                seconds++;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Ferma il timer.
     */
    public void stopTimer() {
        running = false;
    }

    /**
     * Restituisce il tempo trascorso in secondi.
     * @return numero di secondi trascorsi
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * Restituisce il tempo trascorso in formato mm:ss.
     * @return stringa formattata del tempo trascorso
     */
    public static String formatSeconds(long totalSeconds) {
        long minuti = totalSeconds / 60;
        long secondi = totalSeconds % 60;
        return String.format("%02d:%02d", minuti, secondi);
    }
}