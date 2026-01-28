package org.ayed.tda.lista;

public class Cola<T> {
    private org.ayed.tda.lista.Nodo<T> primero;
    private org.ayed.tda.lista.Nodo<T> ultimo;
    private int cantidadDatos;

    /**
     * Constructor de Cola.
     */
    public Cola() {
        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;

    }

    /**
     * Constructor de copia de Cola.
     *
     * @param cola Cola a copiar.
     *             No puede ser nula.
     * @throws org.ayed.tda.lista.ExcepcionLista si la cola es nula.
     */
    public Cola(Cola<T> cola) {


        if (cola == null) {
            throw new org.ayed.tda.lista.ExcepcionLista("La cola no puede ser nula");
        }

        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;

        if (cola.vacio()) {
            return;
        }

        // Copiar todos los elementos manteniendo el orden first in first out
        org.ayed.tda.lista.Nodo<T> actual = cola.primero;
        while (actual != null) {
            this.agregar(actual.dato);
            actual = actual.siguiente;
        }

    }

    /**
     * Agrega el dato al final de la cola.
     *
     * @param dato Dato a agregar.
     */

    public void agregar(T dato) {

        org.ayed.tda.lista.Nodo<T> nuevoNodo = new org.ayed.tda.lista.Nodo<>(dato);

        if (this.vacio()) {
            // Cola vacía: el nuevo nodo es tanto primero como último
            this.primero = nuevoNodo;
            this.ultimo = nuevoNodo;
        } else {
            // Agregar al final
            nuevoNodo.anterior = this.ultimo;
            this.ultimo.siguiente = nuevoNodo;
            this.ultimo = nuevoNodo;
        }

        this.cantidadDatos++;
    }

    /**
     * Elimina el siguiente dato de la cola (FIFO).
     *
     * @return el siguiente dato de la cola.
     * @throws org.ayed.tda.lista.ExcepcionLista si la cola está vacía.
     */
    public T eliminar() {

        if (this.vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La cola está vacía");
        }

        T dato = this.primero.dato;
        this.primero = this.primero.siguiente;

        if (this.primero == null) {
            // La cola quedo vacía
            this.ultimo = null;
        } else {
            // Desenlazar el nodo anterior
            this.primero.anterior = null;
        }

        this.cantidadDatos--;
        return dato;
    }



    /**
     * Obtiene el siguiente dato de la cola (FIFO).
     *
     * @return el siguiente dato de la cola.
     * @throws org.ayed.tda.lista.ExcepcionLista si la cola está vacía.
     */
    public T siguiente() {
        if (vacio()) {
            throw new ExcepcionLista("La cola está vacía, no hay elementos a devolver...");
        }

        return primero.obtenerDato();
    }

    /**
     * Obtiene el tamaño de la cola.
     *
     * @return el tamaño de la cola.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la cola está vacía.
     *
     * @return true si la cola está vacía.
     */
    public boolean vacio() {
        return (primero == null && ultimo == null);
    }
}