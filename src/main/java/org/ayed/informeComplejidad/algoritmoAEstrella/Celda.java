package org.ayed.informeComplejidad.algoritmoAEstrella;

import java.util.Objects;

import org.ayed.informeComplejidad.TipoDeCeldas;

public class Celda implements Comparable<Celda> {
    private int fila;
    private int columna;
    private TipoDeCeldas tipoDeCelda;

    public Celda(int fila, int columna, TipoDeCeldas tipoDeCelda) {
        this.fila = fila;
        this.columna = columna;
        this.tipoDeCelda = tipoDeCelda;
    }

    public int obtenerFila() {
        return fila;
    }

    public int obtenerColumna() {
        return columna;
    }

    public TipoDeCeldas obtenerTipoDeCelda() {
        return tipoDeCelda;
    }

    public int costo() {
        return tipoDeCelda.obtenerCosto();
    }

    public void cambiarTipoDeCelda(TipoDeCeldas nuevoTipo) {
        this.tipoDeCelda = nuevoTipo;
    }

    @Override
    public String toString() {
        return "Celda(" + fila + ", " + columna + ", " + tipoDeCelda + ")";
    }

    @Override
    public boolean equals(Object obj) {
        boolean esIgual = false;

        if (this == obj) {
            esIgual = true;
        }

        else if (obj != null && getClass() == obj.getClass()) {
            Celda otraCelda = (Celda) obj;
            esIgual = (fila == otraCelda.fila && columna == otraCelda.columna && tipoDeCelda == otraCelda.tipoDeCelda);
        }

        return esIgual;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fila, columna, tipoDeCelda);
    }

    @Override
    public int compareTo(Celda otraCelda) {
        int comparar = Integer.compare(this.fila, otraCelda.fila);

        return (comparar != 0) ? comparar : Integer.compare(this.columna, otraCelda.columna);
    }
}