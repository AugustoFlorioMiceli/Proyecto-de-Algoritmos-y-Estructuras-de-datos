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
    int tiempo;
    boolean victoria;
    boolean recompensaextra;
    private volatile boolean juegoCancelado = false;

    public Juego(int tiempo, Vehiculo vehiculo)
    {
        ventana = new JFrame();
        mapa = new Mapa(vehiculo, tiempo);
        archivos = new Archivos();
        this.tiempo = tiempo;
        archivos.cargarmapa(this.mapa);
        // Verificar que el mapa fue cargado por Archivos.cargarmapa antes de crear el grafo
        if (this.mapa == null || this.mapa.mapa == null) {
            throw new IllegalStateException("No se pudo cargar el mapa de la misión (falta Mapa.csv)");
        }
        mapa.crearGrafo();
    }

    public void cambiarVehiculo(Vehiculo vehiculo) { mapa.cambiarVehiculo(vehiculo);}

    public void reiniciarJuego(int tiempo)
    {
        victoria = false;
        recompensaextra = false;
        mapa.cambiarTiempo(tiempo);
        archivos.cargarmapa(this.mapa);
    }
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
            // Esta validacion se hace para forzar la derrota si se cierra la ventana.
            if (juegoCancelado) {
                victoria = false; // ¡FUERZAS LA DERROTA!
            }
        }
        SwingUtilities.invokeLater(() -> ventana.dispose());
    }

    public boolean verificarVictoria() {return victoria;}

    public boolean verificarRecompensa() {return recompensaextra;}
}
