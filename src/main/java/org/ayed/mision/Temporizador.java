package org.ayed.mision;

public class Temporizador {
    float tiempo;
    float costomovimiento;

    /**
     * Contructor de Temporizador
     */
    public Temporizador(float tiempo, float costomovimiento) {
        this.tiempo = tiempo;
        this.costomovimiento = costomovimiento;
    }

    /**
     * Resta al tiempo el costo de movimiento
     * quita por 5 su en la casilla ahi trafico
     * <p><b>Pre: timepo tiene que estar inicializada
     * <p><b>post: resta el tiempo
     * @param trafico
     */
    public void restarTiempo(boolean trafico) {
        if (trafico) {
            this.tiempo = this.tiempo - (this.costomovimiento * 5);
        } else {
            this.tiempo = this.tiempo - this.costomovimiento;
        }
    }

    /**
     * devuelve true si el tiempo es menor o igual a 0
     * <p><b>Pre: el tiempo debe estar inicializado
     * <p><b>post: devuelve true o false
     * @return true si el tiempo se acabó
     */
    public boolean finDelJuego() {
        return tiempo <= 0;
    }
}
