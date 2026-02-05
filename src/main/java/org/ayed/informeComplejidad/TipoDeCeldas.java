package org.ayed.informeComplejidad;

public enum TipoDeCeldas {
    CALLE(1),
    EDIFICIO(Integer.MAX_VALUE),
    CONGESTION(5),
    SALIDA(1),
    DESTINO(1),
    RECOMPENSA(1);

    private final int costo;

    TipoDeCeldas(int costo) {
        this.costo = costo;
    }

    public int obtenerCosto() {
        return costo;
    }
}