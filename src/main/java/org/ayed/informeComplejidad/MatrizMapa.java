package org.ayed.informeComplejidad;

public class MatrizMapa {
    private final int filas;
    private final int columnas;
    private final Celda[][] celdas;

    public MatrizMapa(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        celdas = new Celda[filas][columnas];

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                celdas[fila][columna] = new Celda(fila, columna, TipoDeCeldas.CALLE);
            }
        }
    }

    public Celda obtenerCeldaComoObjeto(int fila, int columna) {
        return celdas[fila][columna];
    }

    public void cambiarCelda(int fila, int columna, TipoDeCeldas nuevoTipo) {
        celdas[fila][columna].cambiarTipoDeCelda(nuevoTipo);
    }

    public int obtenerFilas() {
        return filas;
    }

    public int obtenerColumnas() {
        return columnas;
    }

    public boolean esValida(int fila, int columna) {
        return (fila >= 0 && fila < filas && columna >= 0 && columna < columnas);
    }
}
