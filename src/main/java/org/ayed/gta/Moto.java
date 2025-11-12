package org.ayed.gta;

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
     */
    public Moto(String nombre, int precio, int capacidadGasolina, int velocidadMaxima) {
        super(nombre, TipoVehiculo.MOTO, precio, capacidadGasolina, velocidadMaxima);
    }

    /**
     * Calcula el costo de mantenimiento diario de la moto.
     * Costo base: (costo por rueda * cantidad de ruedas) + (1 * capacidad de gasolina)
     * Incremento por kilometraje: $10 por cada 500 kilómetros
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