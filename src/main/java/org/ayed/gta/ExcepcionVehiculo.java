package org.ayed.gta;

import org.ayed.gta.Vehiculo;

public class ExcepcionVehiculo extends RuntimeException {
    /**
     * Constructor de ExcepcionVehiculo.
     * Esta clase es para el uso exclusivo de vehiculo.
     *
     * @param mensaje Mensaje de error.
     * @see Vehiculo
     */
    public ExcepcionVehiculo(String mensaje) {
        super(mensaje);
    }
}