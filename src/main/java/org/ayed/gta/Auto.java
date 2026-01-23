package org.ayed.gta;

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
     */

    public Auto(String nombre, int precio, int capacidadGasolina, int velocidadMaxima) {
        super(nombre, TipoVehiculo.AUTO, precio, capacidadGasolina, velocidadMaxima);
    }

    /**
     * Calcula el costo de mantenimiento diario del auto.
     * Costo base: (costo por rueda * cantidad de ruedas) + (1 * capacidad de gasolina)
     * Incremento por kilometraje: $10 por cada 1000 kilómetros
     *
     * @return El costo diario de mantenimiento
     */
    @Override
    public int getCostoDiario() {
        int costoBase = (COSTO_POR_RUEDA * RUEDAS) + (1 * getCapacidadGasolina());
        int incrementoKilometraje = (int)(getKilometraje() / KM_POR_INCREMENTO) * COSTO_INCREMENTO_KM; //chequear esta cuenta
        return costoBase + incrementoKilometraje;
    }
}