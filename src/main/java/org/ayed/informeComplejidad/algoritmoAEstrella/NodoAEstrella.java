package org.ayed.informeComplejidad.algoritmoAEstrella;

public class NodoAEstrella<T> {
    private final T nodoVertice;
    private NodoAEstrella<T> nodoPadre;
    private int costoDelCamino;
    private int costoTotal;
    private int heuristica;

    NodoAEstrella(T vertice, NodoAEstrella<T> padre, int costoDelCamino, int heuristica) {
        this.nodoVertice = vertice;
        this.nodoPadre = padre;
        this.costoDelCamino = costoDelCamino;
        this.heuristica = heuristica;
        this.costoTotal = costoDelCamino + heuristica;
    }

    public T obtenerVertice() {
        return nodoVertice;
    }

    public NodoAEstrella<T> obtenerPadre() {
        return nodoPadre;
    }

    public int obtenerCostoDelCamino() {
        return costoDelCamino;
    }

    public int obtenerHeuristica() {
        return heuristica;
    }

    public int obtenerCostoTotal() {
        return costoTotal;
    }

    public void cambiarCostoDelCamino(int nuevoCosto) {
        this.costoDelCamino = nuevoCosto;
        this.costoTotal = nuevoCosto + heuristica;
    }

    public void cambiarHeuristica(int nuevaHeuristica) {
        this.heuristica = nuevaHeuristica;
        this.costoTotal = costoDelCamino + nuevaHeuristica;
    }

    public void cambiarPadre(NodoAEstrella<T> nuevoPadre) {
        this.nodoPadre = nuevoPadre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        NodoAEstrella<?> otro = (NodoAEstrella<?>) obj;
        return nodoVertice.equals(otro.nodoVertice);
    }

    @Override
    public int hashCode() {
        return nodoVertice.hashCode();
    }
}
