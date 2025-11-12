package org.ayed.gta;

public class ExcepcionMenu extends RuntimeException {
    /**
     * Constructor de ExcepcionMenu.
     * Esta clase es para el uso exclusivo de Menu.
     *
     * @param mensaje Mensaje de error.
     * @see Menu
     */
    public ExcepcionMenu(String mensaje) {
        super(mensaje);
    }
}