package org.ayed.gta;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;

public class Moto extends Vehiculo {

    private static final int RUEDAS = 2;
    private static final int COSTO_POR_RUEDA = 30;
    private static final int KM_POR_INCREMENTO = 500;
    private static final int COSTO_INCREMENTO_KM = 10;

    /**
     * Constructor de la clase Moto.
     *
     * @param nombre El nombre de la moto
     * @param precio El precio de la moto
     * @param capacidadGasolina La capacidad máxima de gasolina en litros
     * @param velocidadMaxima La velocidad máxima en km/h
     * @param ruedas La cantidad de ruedas de la moto
     */
    public Moto(String nombre, int precio, int capacidadGasolina, int velocidadMaxima, int ruedas) {
        super(nombre, TipoVehiculo.MOTO, precio, capacidadGasolina, velocidadMaxima, ruedas);
    }
}