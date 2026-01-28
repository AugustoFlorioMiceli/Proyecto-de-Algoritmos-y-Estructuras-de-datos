package org.ayed.mision;

public class Temporizador {
    float tiempo;
    float costomovimiento;

    public Temporizador(float tiempo, float costomovimiento) {
        this.tiempo = tiempo;
        this.costomovimiento = costomovimiento;
    }

    public void restarTiempo(boolean trafico) {
        if (trafico) {
            this.tiempo = this.tiempo - (this.costomovimiento * 5);
        } else {
            this.tiempo = this.tiempo - this.costomovimiento;
        }
    }

    public void cambiarTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public boolean finDelJuego() {
        return tiempo <= 0;
    }
}
