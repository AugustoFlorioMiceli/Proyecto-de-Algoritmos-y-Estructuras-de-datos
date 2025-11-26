package org.ayed.mision;

public class Temporizador
{
    double tiempo;
    double costomovimiento;

    public Temporizador(double tiempo, double costomovimiento)
    {
        this.tiempo = tiempo;
        this.costomovimiento = costomovimiento;
    }

    public void restarTiempo(boolean trafico)
    {
        if(trafico)
        {
            this.tiempo = this.tiempo - (this.costomovimiento*5);
        }
        tiempo = this.tiempo - this.costomovimiento;
    }
    public void cambiarTiempo(int tiempo) {this.tiempo = tiempo ;}
    public boolean finDelJuego()
    {
        return tiempo <= 0;
    }
}
