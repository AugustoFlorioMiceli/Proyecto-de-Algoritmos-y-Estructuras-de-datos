package org.ayed.informeComplejidad;

import org.ayed.tda.lista.Lista;

public class Resultado {
    private Lista<Celda> camino;
    private int nodosExpandidos;
    private int costoTotal;
    private long tiempoMilisegundos;
    private boolean existeCamino;

    public Resultado(Lista<Celda> camino, int nodosExpandidos, int costoTotal, long tiempoMilisegundos, boolean existeCamino) {
        this.camino = camino;
        this.nodosExpandidos = nodosExpandidos;
        this.costoTotal = costoTotal;
        this.tiempoMilisegundos = tiempoMilisegundos;
        this.existeCamino = existeCamino;
    }

    public Lista<Celda> obtenerCamino() {
        return camino;
    }

    public int obtenerNodosExpandidos() {
        return nodosExpandidos;
    }

    public int obtenerCostoTotal() {
        return costoTotal;
    }

    public long obtenerTiempoMS() {
        return tiempoMilisegundos;
    }

    public boolean existeCamino() {
        return existeCamino;
    }

    public void cambiarCamino(Lista<Celda> nuevoCamino) {
        this.camino = nuevoCamino;
    }

    public void cambiarNodosExpandidos(int nodosExpandidos) {
        this.nodosExpandidos = nodosExpandidos;
    }

    public void cambiarCostoTotal(int costoTotal) {
        this.costoTotal = costoTotal;
    }

    public void cambiarTiempoMS(long tiempoMS) {
        this.tiempoMilisegundos = tiempoMS;
    }
}
