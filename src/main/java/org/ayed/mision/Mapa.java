package org.ayed.mision;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.mision.Gps;
import org.ayed.mision.Temporizador;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import org.ayed.tda.lista.Cola;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Mapa extends JPanel implements KeyListener
{
    org.ayed.mision.Gps gps = new Gps();
    Grafo<String> grafo;
    String[] vertices;
    int tiempo;
    org.ayed.mision.Temporizador reloj;
    Vehiculo vehiculo;
    boolean recompensa;
    int[] posrecompensa;
    int[] posjugador;
    int[] posdestino;
    int[] possalida;
    char[][] mapa;
    char[][] mapa_original;

    public boolean finTiempo() {return reloj.finDelJuego();}

    public void cambiarTiempo(int tiempo){reloj.cambiarTiempo(tiempo);}

    public void cambiarVehiculo(Vehiculo vehiculo){this.vehiculo=vehiculo;}

    public boolean verificarVictoria()
    {
        return posjugador[0] == posdestino[0] && posjugador[1] == posdestino[1];
    }

    public boolean verificarRecompensa() {return recompensa;}

    public Mapa(Vehiculo vehiculo, int tiempojuego)
    {
        recompensa = false;
        this.vehiculo = vehiculo;
        reloj = new Temporizador(tiempojuego, (float) 100 /vehiculo.obtenerVelocidad() );
        grafo = new Grafo<>();
        vertices = new String[21 * 42];
        posrecompensa = new int[2];
        posdestino = new int[2];
        possalida = new int[2];
        posjugador = new int[2];
        setFocusable(true);
        addKeyListener(this);
    }

    public boolean sinNafta(){return vehiculo.obtenerGasolinActual() <= 0;}

    public void modificarEstadoVehiculo(){
        vehiculo.modificarGasolinaActual(vehiculo.obtenerGasolinActual() - 1);
        vehiculo.aumentarkm(1);
    }
    public void cargarMapa(char[][] mapa)
    {
        this.mapa = mapa;
    }
    public void cargarMapaOriginal(char[][] mapa)
    {
        this.mapa_original = mapa;
    }
    public void recargarGps()
    {
        Lista<int[]> camino = gps.calcularGps(grafo, vertices, this);
        borrarCamino();
        dibujarCamino(camino);

    }
    public void moverizquierda() {
        boolean mover = true;
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];
        if(letra_original == 'j') letra_original = 's';
        if (posjugador[1] - 1 < 0) mover = false;
        else if (mapa[posjugador[0]][posjugador[1] - 1] == '#') mover = false;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[1]--;
            mapa[posjugador[0]][posjugador[1]] = 'j';
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }

    }
    public void moverderecha() {
        boolean mover = true;
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];
        if(letra_original == 'j') letra_original = 's';
        if (posjugador[1] + 1 >= mapa[0].length) mover = false;
        else if (mapa[posjugador[0]][posjugador[1] + 1] == '#') mover = false;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[1]++;
            mapa[posjugador[0]][posjugador[1]] = 'j';
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }
    public void movearriba() {
        boolean mover = true;
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];
        if(letra_original == 'j') letra_original = 's';
        if (posjugador[0] - 1 < 0) mover = false;
        else if (mapa[posjugador[0] - 1][posjugador[1]] == '#') mover = false;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[0]--;
            mapa[posjugador[0]][posjugador[1]] = 'j';
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    public void moverabajo() {
        boolean mover = true;
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];
        if(letra_original == 'j') letra_original = 's';
        if (posjugador[0] + 1 >= mapa.length) mover = false;
        else if(mapa[posjugador[0] + 1][posjugador[1]] == '#') mover = false;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[0]++;
            mapa[posjugador[0]][posjugador[1]] = 'j';
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    public void caminoMision()
    {
        int alto = mapa.length;
        int largo = mapa[0].length;
        boolean fin = false;
        while(!fin) {
            posrecompensa[0] = (int) (Math.random() * (alto - 1));;
            posrecompensa[1] = (int) (Math.random() * (largo - 1));
            posdestino[0] = (int) (Math.random() * (alto - 1));
            posdestino[1] = (int) (Math.random() * (largo - 1));
            possalida[0] = (int) (Math.random() * (alto - 1));
            possalida[1] = (int) (Math.random() * (largo - 1));
            if (posdestino[0] != possalida[0] && posdestino[1]  != possalida[1]) {fin = true;}
            char destino = mapa_original[posdestino[0]][posdestino[1]];
            char salida = mapa_original[possalida[0]][possalida[1]];
            char rec = mapa_original[posrecompensa[0]][posrecompensa[1]];
            if (posrecompensa[0] != possalida[0] && posrecompensa[1]  != possalida[1]) {fin = true;}
            if (posrecompensa[0] != posdestino[0] && posrecompensa[1]  != posdestino[1]) {fin = true;}
            if(destino == '#' || salida == '#' || rec == '#')  {fin = false;}
        }
        mapa_original[posrecompensa[0]][posrecompensa[1]] = 'g';
        mapa_original[posdestino[0]][posdestino[1]] = 'd';
        mapa_original[possalida[0]][possalida[1]] = 'j';
        mapa[posrecompensa[0]][posrecompensa[1]] = 'g';
        mapa[posdestino[0]][posdestino[1]] = 'd';
        mapa[possalida[0]][possalida[1]] = 'j';
    }

    public void traficoDemorado()
    {
        int numaleatorio;
        for (int i = 0; i < mapa.length; i++)
        {
            for (int j = 0; j < mapa[0].length; j++)
            {
                numaleatorio = (int) (Math.random() * (15));
                if (numaleatorio < 2 && mapa_original[i][j] != '#' )
                {
                    mapa[i][j] = 'r';
                    mapa_original[i][j] = 'r';
                }
            }
        }
    }

    public void borrarCamino()
    {
        for (int f = 0; f < mapa.length; f++)
        {
            for (int c = 0; c < mapa[0].length; c++)
            {
                if(mapa[f][c] == 'y')
                {
                    mapa[f][c] = 'b';
                }
            }
        }
    }
    public void crearGrafo()
    {
        String anterior;
        boolean celda = true;
        int i = 0;
        for (int f= 0; f < mapa.length; f++)
        {
            anterior = null;
            for(int c = 0; c < mapa[0].length; c++)
            {
                String vertice;
                String verticearriba;
                if (mapa[f][c] == '#') celda = false;
                else celda = true;
                vertice = f + "," + c;
                if ( celda) {
                    vertices[i] = vertice;
                    this.grafo.agregarVertice(vertice);
                    i++;
                }
                if( anterior != null && celda){
                    this.grafo.agregarArista(anterior, vertice, 1);
                    anterior = vertice;
                }
                else if (celda) anterior = vertice;
                else anterior = null;
                if (f > 0 && (mapa[f - 1][c] != '#'&& celda))
                {
                    verticearriba = (f - 1) + "," + c;
                    this.grafo.agregarArista(verticearriba, vertice, 1);
                }

            }
        }
    }
    public void posJugador(){
        for(int f = 0; f < mapa.length; f++){
            for(int c = 0; c < mapa[0].length; c++){
                if(mapa[f][c] == 'j'){
                    this.posjugador[0] = f;
                    this.posjugador[1] = c;
                }
            }
        }
    }

    public int[] posiciones()
    {
        posJugador();
        int[] pos = {posjugador[0], posjugador[1], posdestino[0], posdestino[1]};
        return pos;
    }

    public void dibujarCamino(Lista<int[]> camino)
    {
        char celda;
        int[] pos;
        int posfila;
        int poscol;
        for (int i = 0; i < camino.tamanio(); i++)
        {
            pos = camino.dato(i);
            posfila = pos[0];
            poscol = pos[1];
            if(dibujar(posfila, poscol)) {
                mapa[posfila][poscol] = 'y';
            }
        }
    }

    public boolean dibujar(int posfila, int poscol)
    {
        boolean dibujar = true;
        if(mapa[posfila][poscol] == 'g' || mapa[posfila][poscol] == 'j') dibujar = false;
        if(mapa[posfila][poscol] == 'd' || mapa[posfila][poscol] == 'r') dibujar = false;
        if(mapa[posfila][poscol] == 's') dibujar = false;
        return dibujar;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < mapa.length; i++)
        {
            for (int j = 0; j < mapa[0].length; j++)
            {
               switch (mapa[i][j])
               {
                   case '#': g.setColor (Color.black); break;
                   case 'b': g.setColor (Color.white); break;
                   case 'r': g.setColor (Color.red); break;
                   case 's': g.setColor (Color.blue); break;
                   case 'd': g.setColor (Color.green); break;
                   case 'y': g.setColor (Color.yellow); break;
                   case 'j': g.setColor (Color.ORANGE); break;
                   case 'g': g.setColor(Color.MAGENTA); break;
               }
               g.fillRect(j * 50, i * 50, 50, 50);
               g.setColor(Color.gray);
               g.drawRect(j * 50, i * 50, 50, 50 );
            }
        }
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Tiempo: " + reloj.tiempo, 50, 28);
        g.drawString("Gasolina: " + vehiculo.obtenerGasolinActual(), 50, 52);

    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        switch (e.getKeyCode()){
            case (KeyEvent.VK_A): moverizquierda(); break;
            case (KeyEvent.VK_D): moverderecha();break;
            case (KeyEvent.VK_W): movearriba();break;
            case (KeyEvent.VK_S): moverabajo();break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
