package org.ayed.gta;

public class Jugador {

    private String nombre;
    private double dinero;
    private int creditos;

    /**
     * Construcot de Jugador
     * @param nombre
     * @param dinero
     * @param creditos
     */
    public Jugador(String nombre, double dinero, int creditos){
        this.nombre = nombre;
        this.dinero = dinero;
        this.creditos = creditos;
    }

    /**
     * devuelve el nombre
     * <p><b> Pre: nombre debe estar inicializada
     * @return el nombre del jugador
     */
    public String obtenerNombre(){
        return nombre;
    }

    /**
     * devuelve el dinero
     * <p><b> Pre: dinero debe estar inicializada
     * @return el dinero del jugador
     */
    public double obtenerDinero(){
        return dinero;
    }

    /**
     * Carga el nombre del jugador
     * <p><b> Post: carga el nombre del jugador
     */
    public void cargarNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    /**
     * devuelve si el jugador tiene plata
     * <p><b> Pre: dinero debe estar inicializada
     * <p><b> Post: devuelve si el jugador posee dinero
     * @return true si tiene plata
     */
    public boolean tieneDinero(){
        return dinero >= 0;
    }

    /**
     * Le agrega dinero al jugador
     * <p><b> Pre: dinero debe estar inicializada
     * <p><b> Post: agrega la plata al jugador
     * @param  monto
     */
    public void ganarDinero(double monto){
        this.dinero += monto;
    }

    /**
     * Le resta dinero al jugador
     * <p><b> Pre: dinero debe estar inicializada
     * <p><b> Post: le saca la plata al jugador
     * @param  monto
     */
    public void gastarDinero(double monto){
        this.dinero -= monto;
    }
}
