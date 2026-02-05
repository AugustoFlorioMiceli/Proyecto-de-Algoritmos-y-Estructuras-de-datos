package org.ayed.informeComplejidad;

public class NodoUnificado<T> {
    private T nodoVertice;
    private NodoUnificado<T> nodoPadre;
    private int costoDelCamino;
    private int heuristica;

    public NodoUnificado(T vertice, NodoUnificado<T> padre, int costoDelCamino, int heuristica) {
        this.nodoVertice = vertice;
        this.nodoPadre = padre;
        this.costoDelCamino = costoDelCamino;
        this.heuristica = heuristica;
    }

    public T obtenerVertice() {
        return nodoVertice;
    }

    public NodoUnificado<T> obtenerPadre() {
        return nodoPadre;
    }

    public int obtenerCostoDelCamino() {
        return costoDelCamino;
    }

    public int obtenerHeuristica() {
        return heuristica;
    }

    public int obtenerCostoTotal() {
        return costoDelCamino + heuristica;
    }

    public void cambiarCostoDelCamino(int nuevoCosto) {
        this.costoDelCamino = nuevoCosto;
    }

    public void cambiarHeuristica(int nuevaHeuristica) {
        this.heuristica = nuevaHeuristica;
    }

    public void cambiarPadre(NodoUnificado<T> nuevoPadre) {
        this.nodoPadre = nuevoPadre;
    }

    @Override
    public boolean equals(Object obj) {
        boolean esIgual;

        if (this == obj) {
            esIgual = true;
        }
        else if (obj == null) {
            esIgual = false;
        }
        else if (getClass() != obj.getClass()) {
            esIgual = false;
        }
        else {
            NodoUnificado<?> otroNodo = (NodoUnificado<?>) obj;
            esIgual = nodoVertice.equals(otroNodo.obtenerVertice());
        }

        return esIgual;
    }

    @Override
    public int hashCode() {
        return nodoVertice.hashCode();
    }
}
