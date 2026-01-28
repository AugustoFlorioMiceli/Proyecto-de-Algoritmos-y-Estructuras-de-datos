package org.ayed.tda.conjunto;

import org.ayed.tda.conjunto.Conjunto;

public class ExcepcionConjunto extends RuntimeException {
    /**
     * Constructor de ExcepcionConjunto.
     * Esta clase es para el uso exclusivo de Conjunto.
     *
     * @param mensaje Mensaje de error.
     * @see Conjunto
     */
    public ExcepcionConjunto(String mensaje) {
        super(mensaje);
    }
}
