package org.ayed.gta;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;

public class Exotico extends Vehiculo {

    private static final int COSTO_BASE_RUEDA = 1;
    private static final int COSTO_FIJO_KILOMETRAJE = 0;

    private int cantidadRuedas;

    /**
     * Constructor de la clase Exotico.
     *
     * @param nombre El nombre del vehículo exótico
     * @param precio El precio del vehículo exótico
     * @param capacidadGasolina La capacidad máxima de gasolina en litros
     * @param velocidadMaxima La velocidad máxima en km/h
     * @param cantidadRuedas La cantidad de ruedas del vehículo exótico
     */
    public Exotico(String nombre, int precio, int capacidadGasolina, int velocidadMaxima, int cantidadRuedas) {

        super(nombre, TipoVehiculo.EXOTICO, precio, capacidadGasolina, velocidadMaxima, cantidadRuedas);
        this.cantidadRuedas = cantidadRuedas;
    }

    /**
     * Obtiene la cantidad de ruedas del vehículo exótico.
     *
     * @return La cantidad de ruedas
     */
    public int getCantidadRuedas() {
        return cantidadRuedas;
    }
}