package org.ayed.informeComplejidad;

import org.ayed.tda.grafo.Grafo;

public class GeneradorGrafo {

    /**
     * Genera un grafo a partir de una MatrizMapa.
     * Cada celda es un vértice que se conecta con sus vecinos.
     * adyacentes (arriba, abajo, izquierda, derecha) que no sean de tipo EDIFICIO.
     */
    public static Grafo<Celda> generarGrafo(MatrizMapa mapa) {
        Grafo<Celda> grafo = new Grafo<>();

        int filas = mapa.obtenerFilas();
        int columnas = mapa.obtenerColumnas();

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                Celda celda = mapa.obtenerCeldaComoObjeto(fila, columna);
                grafo.agregarVertice(celda);
            }
        }

        int[][] movimientos = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                Celda celdaActual = mapa.obtenerCeldaComoObjeto(fila, columna);

                if (celdaActual.obtenerTipoDeCelda() != TipoDeCeldas.EDIFICIO) {
                    for (int[] mov : movimientos) {
                        int nuevaFila = fila + mov[0];
                        int nuevaColumna = columna + mov[1];

                        if (mapa.esValida(nuevaFila, nuevaColumna)) {
                            Celda vecino = mapa.obtenerCeldaComoObjeto(nuevaFila, nuevaColumna);

                            if (vecino.obtenerTipoDeCelda() != TipoDeCeldas.EDIFICIO) {
                                int peso = vecino.obtenerTipoDeCelda().obtenerCosto();
                                
                                if (!grafo.obtenerAdyacentes(celdaActual).containsKey(vecino)) {
                                    grafo.agregarArista(celdaActual, vecino, peso);
                                }
                            }
                        }
                    }
                }
            }
        }

        return grafo;
    }
}
