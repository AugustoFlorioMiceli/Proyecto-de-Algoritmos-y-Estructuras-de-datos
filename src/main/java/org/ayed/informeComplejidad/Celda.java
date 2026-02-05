package org.ayed.informeComplejidad;

public class Celda implements Comparable<Celda> {
    private int fila;
    private int columna;
    private TipoDeCeldas tipo;

    public Celda(int fila, int columna, TipoDeCeldas tipoDeCelda) {
        this.fila = fila;
        this.columna = columna;
        this.tipo = tipoDeCelda;
    }

    public int obtenerFila() {
        return fila;
    }

    public int obtenerColumna() {
        return columna;
    }

    public TipoDeCeldas obtenerTipoDeCelda() {
        return tipo;
    }

    public void cambiarTipoDeCelda(TipoDeCeldas tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Celda(" + fila + ", " + columna + ")";
    }

    @Override
    public boolean equals(Object obj) {
        boolean esIgual = false;

        if (this == obj) {
            esIgual = true;
        }

        else if (obj != null && getClass() == obj.getClass()) {
            Celda otraCelda = (Celda) obj;
            esIgual = (fila == otraCelda.fila && columna == otraCelda.columna);
        }

        return esIgual;
    }

    @Override
    public int hashCode() {
        int resultado = 17;

        resultado = (31 * resultado) + fila;
        resultado = (31 * resultado) + columna;

        return resultado;
    }

    @Override
    public int compareTo(Celda otra) {
        if (this.fila != otra.fila) {
            return Integer.compare(this.fila, otra.fila);
        }
        return Integer.compare(this.columna, otra.columna);
    }
}
