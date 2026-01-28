package org.ayed.tda.lista;

import org.ayed.tda.iterador.Iterador;

public class Lista<T> {
    org.ayed.tda.lista.Nodo<T> primero;
    org.ayed.tda.lista.Nodo<T> ultimo;
    int cantidadDatos;

    /**
     * Constructor de Lista.
     */
    public Lista() {
        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de copia de Lista.
     *
     * @param lista Lista a copiar.
     *              No puede ser nula.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista es nula.
     */
    public Lista(Lista<T> lista) {
        if (lista == null) {
            throw new org.ayed.tda.lista.ExcepcionLista("No se puede copiar una lista nula");
        }

        this.primero = null;
        this.ultimo = null;
        this.cantidadDatos = 0;

        org.ayed.tda.lista.Nodo<T> actual = lista.primero;

        while (actual != null) {
            this.agregar(actual.obtenerDato());
            actual = actual.obtenerSiguiente();
        }
    }

    /**
     * Agrega un dato al final de la lista.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        org.ayed.tda.lista.Nodo<T> nuevo = new org.ayed.tda.lista.Nodo<T>(dato);

        if (vacio()) {
            primero = ultimo = nuevo;
        } else {
            ultimo.cambiarSiguiente(nuevo);
            nuevo.cambiarAnterior(ultimo);
            ultimo = nuevo;
        }

        cantidadDatos++;
    }

    /**
     * Agrega un dato a la lista en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * agregar(4, 1);
     * >> 0 -> 4 -> 1 -> 5 -> 3
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño de la lista.
     * @throws org.ayed.tda.lista.ExcepcionLista si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > cantidadDatos) {
            throw new org.ayed.tda.lista.ExcepcionLista("El índice no está dentro del rango permitido...");
        }

        org.ayed.tda.lista.Nodo<T> nuevo = new org.ayed.tda.lista.Nodo<T>(dato);

        if (vacio()) {
            primero = ultimo = nuevo;
        }
        else if (indice == 0) {
            nuevo.cambiarSiguiente(primero);
            primero.cambiarAnterior(nuevo);
            primero = nuevo;
        }
        else if (indice == cantidadDatos) {
            ultimo.cambiarSiguiente(nuevo);
            nuevo.cambiarAnterior(ultimo);
            ultimo = nuevo;
        }
        else {
            org.ayed.tda.lista.Nodo<T> actual = primero;

            for (int i = 0; i < indice; i++) {
                actual = actual.obtenerSiguiente();
            }

            org.ayed.tda.lista.Nodo<T> anterior = actual.obtenerAnterior();

            nuevo.cambiarSiguiente(actual);
            nuevo.cambiarAnterior(anterior);

            anterior.cambiarSiguiente(nuevo);
            actual.cambiarAnterior(nuevo);
        }

        cantidadDatos++;
    }

    /**
     * Elimina el último dato de la lista
     *
     * @return el dato eliminado.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista está vacía.
     */
    public T eliminar() {
        if (vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La lista se encuentra vacía...");
        }

        T dato = ultimo.obtenerDato();
        ultimo = ultimo.obtenerAnterior();

        if (ultimo != null) {
            ultimo.cambiarSiguiente(null);
        } else {
            primero = null;
        }
        cantidadDatos--;

        return dato;
    }

    /**
     * Elimina el dato de la lista en el índice indicado por parámetro.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * eliminar(1);
     * >> 0 -> 5 -> 3
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @return el dato eliminado.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista está vacía.
     *                        si el índice está fuera del rango permitido.
     */
    public T eliminar(int indice) {
        if (vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La lista se encuentra vacía...");
        }

        if (indice < 0 || indice >= cantidadDatos) {
            throw new org.ayed.tda.lista.ExcepcionLista("El índice no está dentro del rango permitido...");
        }

        org.ayed.tda.lista.Nodo<T> actual;

        if (indice < cantidadDatos / 2) {
            actual = primero;

            for (int i = 0; i < indice; i++) {
                actual = actual.obtenerSiguiente();
            }
        } else {
            actual = ultimo;

            for (int i = cantidadDatos - 1; i > indice; i--) {
                actual = actual.obtenerAnterior();
            }
        }

        T datoEliminado = actual.obtenerDato();

        if (actual == primero) {
            primero = actual.obtenerSiguiente();

            if (primero != null) {
                primero.cambiarAnterior(null);
            } else {
                ultimo = null;
            }
        }

        else if (actual == ultimo) {
            ultimo = ultimo.obtenerAnterior();

            if (ultimo != null) {
                ultimo.cambiarSiguiente(null);
            } else {
                primero = null;
            }
        }

        else {
            org.ayed.tda.lista.Nodo<T> anterior = actual.obtenerAnterior();
            org.ayed.tda.lista.Nodo<T> siguiente = actual.obtenerSiguiente();

            anterior.cambiarSiguiente(siguiente);
            siguiente.cambiarAnterior(anterior);
        }

        cantidadDatos--;

        return datoEliminado;
    }

    /**
     * Obtiene el dato de la lista en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @return el dato en el índice indicado.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista está vacía.
     *                        si el índice no es válido
     */
    public T dato(int indice) {
        if (vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La lista se encuentra vacía...");
        }

        if (indice < 0 || indice >= cantidadDatos) {
            throw new org.ayed.tda.lista.ExcepcionLista("El índice no está dentro del rango permitido...");
        }

        org.ayed.tda.lista.Nodo<T> actual;

        if (indice < cantidadDatos / 2) {
            actual = primero;

            for (int i = 0; i < indice; i++) {
                actual = actual.obtenerSiguiente();
            }
        }

        else {
            actual = ultimo;

            for (int i = cantidadDatos - 1; i > indice; i--) {
                actual = actual.obtenerAnterior();
            }
        }

        return actual.obtenerDato();
    }

    /**
     * Modifica el dato de la lista en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista está vacía.
     *                        si el índice no es válido
     */
    public void modificarDato(T dato, int indice) {
        if (vacio()) {
            throw new org.ayed.tda.lista.ExcepcionLista("La lista se encuentra vacía...");
        }

        if (indice < 0 || indice >= cantidadDatos) {
            throw new org.ayed.tda.lista.ExcepcionLista("El índice no está dentro del rango permitido...");
        }

        org.ayed.tda.lista.Nodo<T> actual;

        if (indice < cantidadDatos / 2) {
            actual = primero;

            for (int i = 0; i < indice; i++) {
                actual = actual.obtenerSiguiente();
            }
        }

        else {
            actual = ultimo;

            for (int i = cantidadDatos - 1; i > indice; i--) {
                actual = actual.obtenerAnterior();
            }
        }

        actual.cambiarDato(dato);
    }

    /**
     * Obtiene el tamaño de la lista.
     *
     * @return el tamaño de la lista.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la lista está vacía.
     *
     * @return true si la lista está vacía.
     */
    public boolean vacio() {
        return (primero == null && ultimo == null);
    }

    /**
     * Obtiene un iterador bidireccional posicionado
     * en el primer dato de la lista.
     *
     * @return el iterador.
     * @see Iterador
     */
    public Iterador<T> iterador() {
        return new org.ayed.tda.lista.IteradorLista<>(this);
    }

    /**
     * Obtiene un iterador bidireccional posicionado
     * en el índice indicado por parámetro.
     *
     * @param indice Índice del nodo inicial del iterador.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño de la lista.
     * @return el iterador.
     * @throws ExcepcionLista si el índice no es válido.
     * @see Iterador
     */
    public Iterador<T> iterador(int indice) {
        return new org.ayed.tda.lista.IteradorLista<>(this, indice);
    }
}