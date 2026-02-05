package org.ayed.informeComplejidad.algoritmoAEstrella;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.grafo.Grafo;

public interface AlgoritmoAEstrellaInterfaz {
    Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin);
}
