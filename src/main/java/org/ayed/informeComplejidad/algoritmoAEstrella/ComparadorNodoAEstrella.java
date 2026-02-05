package org.ayed.informeComplejidad.algoritmoAEstrella;

import org.ayed.tda.comparador.Comparador;

public class ComparadorNodoAEstrella implements Comparador<NodoAEstrella<Celda>> {
    @Override
    public int comparar(NodoAEstrella<Celda> nodoA, NodoAEstrella<Celda> nodoB) {
        int resultado = 0;

        int compararCelda = nodoA.obtenerVertice().compareTo(nodoB.obtenerVertice());

        if (compararCelda == 0) {
            resultado = 0;
        }
        else {
            int compararCostoTotal = Integer.compare(nodoA.obtenerCostoTotal(), nodoB.obtenerCostoTotal());

            if (compararCostoTotal != 0) {
                resultado = compararCostoTotal;
            }
            else {
                resultado = compararCelda;
            }
        }

        return resultado;
    }
}
