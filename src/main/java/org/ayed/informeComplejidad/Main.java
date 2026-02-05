package org.ayed.informeComplejidad;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;

import org.ayed.informeComplejidad.algoritmoAEstrella.AlgoritmoA;
import org.ayed.informeComplejidad.algoritmoBFS.AlgoritmoBFS;
import org.ayed.informeComplejidad.algoritmoDIjkstra.AlgoritmoDijkstra;
import org.ayed.tda.grafo.Grafo;

public class Main {
    public static void main(String[] args) {

        int filas = 20;
        int columnas = 40;
        long semilla = 12345;

        Random random = new Random(semilla);
        MatrizMapa mapa = new MatrizMapa(filas, columnas);

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                if ((fila == 0) && (columna == 0) || (fila == filas - 1 && columna == columna - 1)) {

                }
                else {
                    double valor = random.nextDouble();
                    TipoDeCeldas tipo;

                    if (valor < 0.1) tipo = TipoDeCeldas.EDIFICIO;
                    else if (valor < 0.25) tipo = TipoDeCeldas.CONGESTION;
                    else tipo = TipoDeCeldas.CALLE;

                    mapa.cambiarCelda(fila, columna, tipo);
                }
            }
        }

        Celda inicio = mapa.obtenerCeldaComoObjeto(0, 0);
        Celda fin = mapa.obtenerCeldaComoObjeto(filas - 1, columnas - 1);
        System.out.println(fin.obtenerTipoDeCelda());

        Grafo<Celda> grafo = GeneradorGrafo.generarGrafo(mapa);

        System.out.println(inicio == mapa.obtenerCeldaComoObjeto(0, 0));

        AlgoritmoDijkstra algoritmo = new AlgoritmoDijkstra(200);
        Resultado resultadoDijkstra = algoritmo.correrResultado(grafo, inicio, fin);

        AlgoritmoA algoritmoA = new AlgoritmoA(200);
        Resultado resultadoAEstrella = algoritmoA.correrResultado(grafo, inicio, fin);

        AlgoritmoBFS algoritmoBFS = new AlgoritmoBFS(200);
        Resultado resultadoBFS = algoritmoBFS.correrResultado(grafo, inicio, fin);

        imprimirResultado("Dijkstra", resultadoDijkstra);
        imprimirResultado("A*", resultadoAEstrella);
        imprimirResultado("BFS", resultadoBFS);

        PrintWriter pw;
        try {
            pw = new PrintWriter("resultados.csv");
            pw.println("Algoritmo,Costo,NodosExpandidos,TiempoMS");

            pw.println("Dijkstra," + resultadoDijkstra.obtenerCostoTotal() + "," + resultadoDijkstra.obtenerNodosExpandidos() + "," + resultadoDijkstra.obtenerTiempoMS());

            pw.println("A*," + resultadoAEstrella.obtenerCostoTotal() + "," + resultadoAEstrella.obtenerNodosExpandidos() + "," + resultadoAEstrella.obtenerTiempoMS());

            pw.println("BFS," + resultadoBFS.obtenerCostoTotal() + "," + resultadoBFS.obtenerNodosExpandidos() + "," + resultadoBFS.obtenerTiempoMS());

            pw.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado...");
        }
    }

    private static void imprimirResultado(String nombre, Resultado resultado) {
        System.out.println("\nEjecución del Algoritmo: " + nombre + " sobre el grafo:\n");
        System.out.println("Costo total: " + resultado.obtenerCostoTotal());
        System.out.println("Nodos expandidos: " + resultado.obtenerNodosExpandidos());
        System.out.println("Camino: " + resultado.obtenerCamino());
        System.out.println("Tiempo MS: " + resultado.obtenerTiempoMS());
        System.out.println("");
    }
}
