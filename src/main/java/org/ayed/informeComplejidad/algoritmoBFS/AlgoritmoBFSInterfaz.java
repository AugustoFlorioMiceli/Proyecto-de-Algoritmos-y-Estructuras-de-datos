package org.ayed.informeComplejidad.algoritmoBFS;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.grafo.Grafo;

public interface AlgoritmoBFSInterfaz {
    Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin);
}
