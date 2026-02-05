package org.ayed.informeComplejidad.algoritmoDIjkstra;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.grafo.Grafo;

public interface AlgoritmoDijsktraInterfaz {
    Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin);
}
