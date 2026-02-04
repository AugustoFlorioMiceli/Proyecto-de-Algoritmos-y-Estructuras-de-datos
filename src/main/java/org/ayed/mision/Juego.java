package org.ayed.mision;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Vehiculo;
import org.ayed.mision.Mapa;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Cola;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import java.util.Random;


import javax.swing.*;
import java.awt.*;


public class Juego
{
    JFrame ventana;
    org.ayed.mision.Mapa mapa;
    Archivos archivos;
    boolean victoria;
    boolean recompensaextra;
    private volatile boolean juegoCancelado = false;

    /**
     * Constructor de Juego
     * @param tiempo
     * @param vehiculo
     */
    public Juego(int tiempo, Vehiculo vehiculo)
    {
        ventana = new JFrame();
        mapa = new Mapa(vehiculo, tiempo);
        archivos = new Archivos();
        archivos.cargarmapa(this.mapa);
        if (this.mapa == null || this.mapa.mapa == null) {
            throw new IllegalStateException("No se pudo cargar el mapa de la misión (falta Mapa.csv)");
        }
        mapa.crearGrafo();
    }

    /**
     * crea la ventana donde se vera el mapa
     */
    public void ventana()
    {
        ventana.add(mapa);
        ventana.setSize(1920, 2080);
        ventana.setLocationRelativeTo(null); // Centrar

        ventana.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        ventana.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                juegoCancelado = true;
            }
        });

        ventana.setVisible(true);
    }

    /**
     * Comienza el juego, define aleatoriamente las calles demoradas, la salida y el destino
     * termina el juego cuando se acabe el temp, la nafta o se cierre el juego
     */
    public void jugar(){
        mapa.traficoDemorado();
        mapa.caminoMision();
        mapa.recargarGps();
        ventana();
        victoria = true;
        boolean fin = false;
        juegoCancelado = false;
        while (!fin && !juegoCancelado){
            if(mapa.finTiempo() || mapa.sinNafta())
            {
                victoria = false;
                fin = true;
            }
            if(mapa.verificarVictoria()) fin = true;
            if(mapa.verificarRecompensa()) recompensaextra = true;
            mapa.repaint();

            try {
                Thread.sleep(16); // Controla la velocidad de actualización del juego para que no se cuelgue
            } catch (InterruptedException e) {
                break;
            }
            if (juegoCancelado) {
                victoria = false;
            }
        }
        SwingUtilities.invokeLater(() -> ventana.dispose());
    }

    /**
     * devuelve si se gano el juego
     * <p><b> Pre: el juego se tiene que haber jugado
     * @return true si gano la mision
     */
    public boolean verificarVictoria() {return victoria;}


    /**
     * devuelve si se gano el bonus
     * <p><b> Pre: el juego se tiene que haber jugado
     * @return true si recogio la recompensa
     */
    public boolean verificarRecompensa() {return recompensaextra;}
}
