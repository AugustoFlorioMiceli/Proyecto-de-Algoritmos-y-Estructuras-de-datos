package org.ayed.gta;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;

public class Auto extends Vehiculo {

    private static final int RUEDAS = 4;
    private static final int COSTO_POR_RUEDA = 50;
    private static final int KM_POR_INCREMENTO = 1000;
    private static final int COSTO_INCREMENTO_KM = 10;

    /**
     * Constructor de la clase Auto.
     *
     * @param nombre El nombre del auto
     * @param precio El precio del auto
     * @param capacidadGasolina La capacidad máxima de gasolina en litros
     * @param velocidadMaxima La velocidad máxima en km/h
     * @param ruedas La cantidad de ruedas del auto
     */
    public Auto(String nombre, int precio, int capacidadGasolina, int velocidadMaxima, int ruedas) {
        super(nombre, TipoVehiculo.AUTO, precio, capacidadGasolina, velocidadMaxima, ruedas);
    }
}