package org.ayed.tda.lista;

public class Pila<T> {
    private org.ayed.tda.lista.Nodo<T> ultimo;
    private int cantidadDatos;

    /**
     * Constructor de Pila.
     */
    public Pila() {
        this.ultimo = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de copia de Pila.
     *
     * @param pila Pila a copiar.
     *             No puede ser nula.
     * @throws org.ayed.tda.lista.ExcepcionLista si la pila es nula.
     */
    public Pila(Pila<T> pila) {
        if (pila == null) {
            throw new org.ayed.tda.lista.ExcepcionLista("No se puede copiar una pila nula...");
        }

        this.ultimo = null;
        this.cantidadDatos = 0;

        Pila<T> auxiliar = new Pila<T>();
        org.ayed.tda.lista.Nodo<T> actual = pila.ultimo;

        while (actual != null) {
            auxiliar.agregar(actual.obtenerDato());
            actual = actual.obtenerAnterior();
        }

        while (!auxiliar.vacio()) {
            this.agregar(auxiliar.eliminar());
        }
    }

    /**
     * Agrega el dato al final de la pila.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        org.ayed.tda.lista.Nodo<T> nuevo = new org.ayed.tda.lista.Nodo<T>(dato);

        if (vacio()) {
            ultimo = nuevo;
        } else {
            nuevo.cambiarAnterior(ultimo);
            ultimo = nuevo;
        }

        cantidadDatos++;
    }

    /**
     * Elimina el siguiente dato de la pila (LIFO).
     *
     * @return el siguiente dato de la pila.
     * @throws org.ayed.tda.lista.ExcepcionLista si la pila está vacía.
     */
    public T eliminar() {
        if (vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La pila está vacía, no hay elementos a eliminar...");
        }

        T dato = ultimo.obtenerDato();
        ultimo = ultimo.obtenerAnterior();
        cantidadDatos--;

        return dato;
    }

    /**
     * Obtiene el siguiente dato de la pila (LIFO).
     *
     * @return el siguiente dato de la pila.
     * @throws org.ayed.tda.lista.ExcepcionLista si la pila está vacía.
     */
    public T siguiente() {
        if (vacio()) {
            throw new ExcepcionLista("La pila está vacía, no hay elementos en la cima...");
        }

        return ultimo.obtenerDato();
    }

    /**
     * Obtiene el tamaño de la pila.
     *
     * @return el tamaño de la pila.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la pila está vacía.
     *
     * @return true si la pila está vacía.
     */
    public boolean vacio() {
        return (ultimo == null);
    }
}