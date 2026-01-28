package org.ayed.gta;

public class Jugador {

    private String nombre;
    private double dinero;
    private int creditos;

    public Jugador(String nombre, double dinero, int creditos){
        this.nombre = nombre;
        this.dinero = dinero;
        this.creditos = creditos;
    }

    public String obtenerNombre(){
        return nombre;
    }

    public double obtenerDinero(){
        return dinero;
    }

    public int obtenerCreditos(){
        return creditos;
    }

    public boolean tieneDinero(){
        return dinero >= 0;
    }

    public void ganarDinero(double monto){
        this.dinero += monto;
    }

    public void gastarDinero(double monto){
        this.dinero -= monto;
    }

    public void sumarCreditos(int creditos){
        this.creditos += creditos;
    }

    public boolean gastarCreditos(int creditos) {
        if (this.creditos < creditos) return false;
        this.creditos -= creditos;
        return true;
    }
}
