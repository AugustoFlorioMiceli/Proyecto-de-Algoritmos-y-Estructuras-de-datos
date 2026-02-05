package org.ayed.informeComplejidad;

import org.ayed.tda.comparador.Comparador;

public class ComparadorNodoUnificado<T> implements Comparador<NodoUnificado<T>> {
    private final CriterioComparacion modo;

    public ComparadorNodoUnificado(CriterioComparacion modo) {
        this.modo = modo;
    }

    @Override
    public int comparar(NodoUnificado<T> nodoA, NodoUnificado<T> nodoB) {
        int valorA = 0;
        int valorB = 0;

        if (modo == CriterioComparacion.BFS) {
            valorA = 0;
            valorB = 0;
        }
        else if (modo == CriterioComparacion.DIJKSTRA) {
            valorA = nodoB.obtenerCostoDelCamino(); // Invierto para MAX-HEAP
            valorB = nodoA.obtenerCostoDelCamino();
        }
        else if (modo == CriterioComparacion.AESTRELLA) {
            valorA = nodoB.obtenerCostoTotal(); // Invierto para MAX-HEAP
            valorB = nodoA.obtenerCostoTotal();
        }
        else {
            System.out.println("Modo no válido");
        }

        return Integer.compare(valorA, valorB);
    }
}
