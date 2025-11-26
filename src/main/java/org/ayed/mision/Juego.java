package org.ayed.mision;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Vehiculo;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Cola;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;

import javax.swing.*;
import java.awt.*;


public class Juego
{
    JFrame ventana;
    Mapa mapa;
    Archivos archivos;
    int tiempo;
    boolean victoria;
    boolean recompensaextra;

    public Juego(int tiempo, Vehiculo vehiculo)
    {
        ventana = new JFrame();
        mapa = new Mapa(vehiculo, tiempo);
        archivos = new Archivos();
        this.tiempo = tiempo;
        archivos.cargarmapa(this.mapa);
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
        ventana.setSize(1020,590);
        ventana.setVisible(true);
    }

    public void jugar(){
        mapa.traficoDemorado();
        mapa.caminoMision();
        mapa.recargarGps();
        ventana();
        victoria = true;
        boolean fin = false;
        while (!fin){
            if(mapa.finTiempo() || mapa.sinNafta())
            {
                victoria = false;
                fin = true;
            }
            if(mapa.verificarVictoria()) fin = true;
            if(mapa.verificarRecompensa()) recompensaextra = true;
            mapa.repaint();
        }
        ventana.dispose();
    }
    public boolean verificarVictoria() {return victoria;}

    public boolean verificarRecompensa() {return recompensaextra;}
}
