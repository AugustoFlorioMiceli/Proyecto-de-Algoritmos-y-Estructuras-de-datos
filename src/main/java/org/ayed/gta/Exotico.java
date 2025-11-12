package org.ayed.gta;

public class Exotico extends Vehiculo {

    private static final int COSTO_BASE_RUEDA = 10;
    private static final int COSTO_FIJO_KILOMETRAJE = 100;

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

        super(nombre, TipoVehiculo.EXOTICO, precio, capacidadGasolina, velocidadMaxima);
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

    /**
     * Calcula el costo de mantenimiento diario del vehículo exótico.
     *
     * Costo por ruedas: cada rueda cuesta $10 más $10 por cada rueda anterior.
     * Ejemplo con 5 ruedas: $10 + $20 + $30 + $40 + $50 = $150
     *
     * Costo base: costo por ruedas + (1 * capacidad de gasolina)
     * Costo adicional fijo: $100 (no depende del kilometraje, es fijo)
     *
     * @return El costo diario de mantenimiento
     */
    @Override
    public int getCostoDiario() {
        // Calcular costo progresivo por ruedas
        int costoRuedas = 0;
        for (int i = 1; i <= cantidadRuedas; i++) {
            costoRuedas += COSTO_BASE_RUEDA * i;
        }

        int costoBase = costoRuedas + (1 * getCapacidadGasolina());
        return costoBase + COSTO_FIJO_KILOMETRAJE;
    }
}