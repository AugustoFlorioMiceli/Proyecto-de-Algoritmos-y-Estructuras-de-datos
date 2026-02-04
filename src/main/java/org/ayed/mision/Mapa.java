package org.ayed.mision;

import org.ayed.gta.Vehiculo;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Contructor de Mapa
 */
public class Mapa extends JPanel implements KeyListener
{
    Grafo<String> grafo;
    String[] vertices;
    org.ayed.mision.Temporizador reloj;
    Vehiculo vehiculo;
    boolean recompensa;
    int[] posrecompensa;
    int[] posjugador;
    int[] posdestino;
    int[] possalida;
    char[][] mapa;
    char[][] mapa_original;

    /**
     * verifica que le tiempo no se halla acabado
     * @return true si se acabo el tiempo
     */
    public boolean finTiempo() {return reloj.finDelJuego();}


    /**
     * Verifica si el jugador llego al destino y devuelve si llego o no
     * @return boolean
     */
    public boolean verificarVictoria()
    {
        return posjugador[0] == posdestino[0] && posjugador[1] == posdestino[1];
    }

    /**
     * Verifica si el jugador recogio el bonus
     * @return boolean
     */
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

    /**
     * devuelve true si el vehiculo se quedo sin gasolina
     * @return
     */
    public boolean sinNafta(){return vehiculo.obtenerGasolinaActual() <= 0;}

    /**
     * Modifica con daca movimiento el estado del vehiculo
     * saca gasolina y aumenta los km del vehoculo
     */
    public void modificarEstadoVehiculo(){
        vehiculo.modificarGasolinaActual(vehiculo.obtenerGasolinaActual() - 1);
        vehiculo.aumentarkm(1);
    }

    /**
     * Carga el mapa para modificar
     * <p><b>pre: el mapa debe estar cargado en un archivo
     * @param mapa
     */
    public void cargarMapa(char[][] mapa)
    {
        this.mapa = mapa;
    }

    /**
     * Carga el mapa original
     * <p><b>pre: el mapa debe estar cargado en un archivo
     * @param mapa
     */
    public void cargarMapaOriginal(char[][] mapa)
    {
        this.mapa_original = mapa;
    }

    /**
     * Recarga el gps, borra el camino viejo, dibuja el nuevo
     */
    public void recargarGps()
    {
        org.ayed.mision.Gps gps = new Gps();
        Lista<int[]> camino = gps.calcularGps(grafo, vertices, this);
        borrarCamino();
        dibujarCamino(camino);

    }

    /**
     * mueve si es posible al jugador hacia la izquierda
     * verfica el estado de la celda, si es la celda bonus
     * o si es una com trafico
     * <p><b> Pre: el mapa debe estar cargado
     * <p><b> Post: si es posible mueve el jugador
     */
    public void moverizquierda() {
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];

        if(letra_original == 'j')
            letra_original = 's';

        if (posjugador[1] - 1 < 0)
            return;
        else if (mapa[posjugador[0]][posjugador[1] - 1] == '#')
            return;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[1]--;
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            mapa[posjugador[0]][posjugador[1]] = 'j';
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    /**
     * mueve si es posible al jugador hacia la derecha
     * verfica el estado de la celda, si es la celda bonus
     * o si es una com trafico
     * <p><b> Pre: el mapa debe estar cargado
     * <p><b> Post: si es posible mueve el jugador
     */
    public void moverderecha() {
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];

        if(letra_original == 'j')
            letra_original = 's';

        if (posjugador[1] + 1 >= mapa[0].length)
            return;
        else if (mapa[posjugador[0]][posjugador[1] + 1] == '#')
            return;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[1]++;
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            mapa[posjugador[0]][posjugador[1]] = 'j';
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    /**
     * mueve si es posible al jugador hacia arriba
     * verfica el estado de la celda, si es la celda bonus
     * o si es una com trafico
     * <p><b> Pre: el mapa debe estar cargado
     * <p><b> Post: si es posible mueve el jugador
     */
    public void movearriba() {
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];

        if(letra_original == 'j')
            letra_original = 's';

        if (posjugador[0] - 1 < 0)
            return;
        else if (mapa[posjugador[0] - 1][posjugador[1]] == '#')
            return;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[0]--;
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            mapa[posjugador[0]][posjugador[1]] = 'j';
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    /**
     * mueve si es posible al jugador hacia abajo
     * verfica el estado de la celda, si es la celda bonus
     * o si es una com trafico
     * <p><b> Pre: el mapa debe estar cargado
     * <p><b> Post: si es posible mueve el jugador
     */
    public void moverabajo() {
        char letra_original = mapa_original[posjugador[0]][posjugador[1]];

        if(letra_original == 'j')
            letra_original = 's';

        if (posjugador[0] + 1 >= mapa.length)
            return;
        else if(mapa[posjugador[0] + 1][posjugador[1]] == '#')
            return;
        else {
            mapa[posjugador[0]][posjugador[1]] = letra_original;
            posjugador[0]++;
            reloj.restarTiempo(mapa[posjugador[0]][posjugador[1]] == 'r');
            mapa[posjugador[0]][posjugador[1]] = 'j';
            modificarEstadoVehiculo();
            recargarGps();
        }
        if(mapa_original[posjugador[0]][posjugador[1]] == 'g')
        {
            mapa_original[posjugador[0]][posjugador[1]] = 'b';
            recompensa = true;

        }
    }

    /**
     * Define donde están la salida y el destino,
     * también añade el bonus
     * <p><b>Pre: el mapa tiene que estar cargado
     */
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

    /**
     * Añade a las celdas del mapa aleatoriamente un tráfico demorado
     * <p><b>Pre: el mapa tiene que estar ya cargado
     */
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

    /**
     * Borra el camino hasta el destino
     * <p><b>Pre: tiene que haber un camino ya hecho
     */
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

    /**
     * Crea el grafo que se utiliza para el gps
     * <p><b>Pre: el mapa tiene que estar cargado
     */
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

    /**
     * Encuentra donde está ubicado el jugador en el mapa
     * y devuelve un int[] con las coordenadas
     */
    public int[] posJugador(){
        for(int f = 0; f < mapa.length; f++){
            for(int c = 0; c < mapa[0].length; c++){
                if(mapa[f][c] == 'j'){
                    this.posjugador[0] = f;
                    this.posjugador[1] = c;
                }
            }
        }
        int[] pos = {posjugador[0], posjugador[1], posdestino[0], posdestino[1]};
        return pos;
    }

    /**
     * Dibuja el camino desde el jugador hasta el destino,
     * <p><b> Pre: el camino ya fue calaculado
     * @param camino
     */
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

    /**
     * Determina si ahi que dibujar el camino en una casilla o no
     * @param posfila
     * @param poscol
     * @return true si ahi que dibujar en esa celda
     */
    public boolean dibujar(int posfila, int poscol)
    {
        boolean dibujar = true;
        if(mapa[posfila][poscol] == 'g' || mapa[posfila][poscol] == 'j') dibujar = false;
        if(mapa[posfila][poscol] == 'd' || mapa[posfila][poscol] == 'r') dibujar = false;
        if(mapa[posfila][poscol] == 's') dibujar = false;
        return dibujar;
    }

    /**
     * Dibuja el mapa, dependiendo de que sea cada celda
     * @param g the <code>Graphics</code> object to protect
     */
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
        g.drawString("Gasolina: " + vehiculo.obtenerGasolinaActual(), 50, 52);

    }

    /**
     * Si el apreto una tecla de movimiento,
     * ejecuta las funciones requeridas
     * @param e the event to be processed
     */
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
