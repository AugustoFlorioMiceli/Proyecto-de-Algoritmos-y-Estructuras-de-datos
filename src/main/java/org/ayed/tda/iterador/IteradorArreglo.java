package org.ayed.tda.iterador;

import org.ayed.tda.lista.Lista;

public class IteradorArreglo<T> implements Iterador<T> {
    private final Lista<T> lista;
    private int indice;

    /**
     * Constructor del IteradorArreglo.
     * Inicializa el iterador en la posición inicial (índice 0).
     *
     * @param lista Lista a iterar.
     *              No puede ser nula.
     */
    public IteradorArreglo(Lista<T> lista) {
        this.lista = lista;
        this.indice = 0;
    }

    /**
     * Obtiene el dato en la posición actual del iterador.
     *
     * @return El dato en la posición actual.
     * @throws ExcepcionNoHayDato si el índice está fuera de los límites de la lista.
     */
    @Override
    public T dato() {
        if (indice < 0 || indice >= lista.tamanio()) {
            throw new ExcepcionNoHayDato("No hay dato en la posición actual.");
        }

        return lista.dato(indice);
    }

    /**
     * Verifica si existe un elemento siguiente en la lista.
     *
     * @return true si hay un elemento siguiente, false en caso contrario.
     */
    @Override
    public boolean haySiguiente() {
        return indice < lista.tamanio();
    }

    /**
     * Avanza el iterador a la siguiente posición.
     *
     * @throws ExcepcionNoHayDato si no hay un elemento siguiente.
     */
    @Override
    public void siguiente() {
        if (!haySiguiente()) {
            throw new ExcepcionNoHayDato("No hay un elemento siguiente.");
        }
        indice++;
    }

    /**
     * Verifica si existe un elemento anterior en la lista.
     *
     * @return true si hay un elemento anterior, false en caso contrario.
     */
    @Override
    public boolean hayAnterior() {
        return indice > 0;
    }

    /**
     * Retrocede el iterador a la posición anterior.
     *
     * @throws ExcepcionNoHayDato si no hay un elemento anterior.
     */
    @Override
    public void anterior() {
        if (!hayAnterior()) {
            throw new ExcepcionNoHayDato("No hay un elemento anterior.");
        }
        indice--;
    }

    /**
     * Agrega un dato en la posición actual del iterador.
     * Esta operación no está permitida en este iterador.
     *
     * @param dato Dato a agregar.
     * @throws ExcepcionOperacionNoPermitida siempre, ya que la operación no está permitida.
     */
    @Override
    public void agregar(T dato) {
        throw new ExcepcionOperacionNoPermitida("No está permitido agregar datos en este iterador.");
    }

    /**
     * Modifica el dato en la posición actual del iterador.
     *
     * @param dato Nuevo dato a asignar.
     * @throws ExcepcionNoHayDato si el índice está fuera de los límites de la lista.
     */
    @Override
    public void modificarDato(T dato) {
        if (indice < 0 || indice >= lista.tamanio()) {
            throw new ExcepcionNoHayDato("No hay dato para modificar.");
        }
        lista.modificarDato(dato, indice);
    }

    /**
     * Elimina el elemento en la posición actual del iterador.
     * Si el elemento eliminado es el último, retrocede el índice.
     *
     * @return El dato eliminado.
     * @throws ExcepcionNoHayDato si el índice está fuera de los límites de la lista.
     */
    @Override
    public T eliminar() {
        if (indice < 0 || indice >= lista.tamanio()) {
            throw new ExcepcionNoHayDato("No hay dato para eliminar.");
        }

        T eliminado = lista.eliminar(indice);

        if (indice == lista.tamanio() && indice > 0) {
            indice--;
        }

        return eliminado;
    }
}