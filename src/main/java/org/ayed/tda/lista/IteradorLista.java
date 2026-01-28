package org.ayed.tda.lista;

import org.ayed.tda.iterador.ExcepcionNoHayDato;
import org.ayed.tda.iterador.Iterador;
import org.ayed.tda.lista.ExcepcionLista;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.lista.Nodo;

class IteradorLista<T> implements Iterador<T> {
    private org.ayed.tda.lista.Lista<T> lista;
    private org.ayed.tda.lista.Nodo<T> cursor;
    private int indice;

    /**
     * Constructor de Iter.
     *
     * @param lista Lista a iterar.
     */
    IteradorLista(org.ayed.tda.lista.Lista<T> lista) {
        this.lista = lista;
        this.cursor = lista.primero;
        this.indice = 0;
    }

    /**
     * Constructor de Iter.
     *
     * @param lista  Lista a iterar.
     * @param indice Índice inicial del iterador.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @throws org.ayed.tda.lista.ExcepcionLista si la lista está vacía.
     *                        si el índice no es válido.
     */
    IteradorLista(Lista<T> lista, int indice) {
        if (lista == null) {
            throw new org.ayed.tda.lista.ExcepcionLista("No se puede iterar sobre una lista vacía...");
        }

        if (indice < 0 || indice > lista.tamanio()) {
            throw new ExcepcionLista("Índice fuera de rango...");
        }

        this.lista = lista;

        if (indice == lista.tamanio()) {
            this.cursor = lista.ultimo;
            this.indice = lista.tamanio() - 1;
            return;
        }

        this.cursor = lista.primero;
        for (int i = 0; i < indice; i++) {
            this.cursor = this.cursor.obtenerSiguiente();
        }

        this.indice = indice;
    }

    /**
     * Obtiene el dato del cursor.
     *
     * @return el dato.
     * @throws ExcepcionNoHayDato si la lista está vacía.
     */
    @Override
    public T dato() {
        if (lista.vacio() || cursor == null) {
            throw new ExcepcionNoHayDato("La lista se encuentra vacía...");
        }

        return cursor.obtenerDato();
    }

    /**
     * Evaluá si existe un nodo siguiente al cursor.
     *
     * @return true si hay un nodo siguiente.
     */
    @Override
    public boolean haySiguiente() {
        return (cursor.obtenerSiguiente() != null);
    }

    /**
     * Cambia al nodo siguiente del cursor.
     */
    @Override
    public void siguiente() {
        if (!haySiguiente()) {
            cursor = null;
            indice = lista.tamanio();
            throw new ExcepcionNoHayDato("No hay un elemento siguiente en la lista...");
        }

        cursor = cursor.obtenerSiguiente();
        indice++;
    }

    /**
     * Evalúa si existe un nodo anterior al cursor.
     *
     * @return true si hay un nodo anterior.
     */
    @Override
    public boolean hayAnterior() {
        return lista != null && !lista.vacio() &&
                ((cursor == null && lista.ultimo != null) ||
                        (cursor != null && cursor.obtenerAnterior() != null));
    }

    /**
     * Cambia al nodo anterior del cursor.
     *
     * @throws ExcepcionNoHayDato si la lista está vacía.
     *                            si no hay un elemento anterior al cursor.
     */
    @Override
    public void anterior() {
        if (cursor == null) {
            if (lista.tamanio() == 0) {
                throw new ExcepcionNoHayDato("No hay elementos en la lista...");
            }

            cursor = lista.ultimo;
            indice = lista.tamanio() - 1;
            return;
        }

        cursor = cursor.obtenerAnterior();
        indice--;
    }

    /**
     * Agrega un dato.
     */
    @Override
    public void agregar(T dato) {
        org.ayed.tda.lista.Nodo<T> nuevo = new org.ayed.tda.lista.Nodo<T>(dato);

        if (lista.vacio()) {
            lista.primero = lista.ultimo = nuevo;
            cursor = nuevo;
            indice = 0;
        }
        else if (cursor == null) {
            nuevo.cambiarAnterior(lista.ultimo);
            lista.ultimo.cambiarSiguiente(nuevo);
            lista.ultimo = nuevo;
            cursor = nuevo;
            indice = lista.tamanio();
        }
        // else if (cursor == lista.primero) {
        //     nuevo.cambiarSiguiente(lista.primero);
        //     lista.primero.cambiarAnterior(nuevo);
        //     lista.primero = nuevo;
        //     cursor = nuevo;
        //     indice = 0;
        // }
        else {
            org.ayed.tda.lista.Nodo<T> siguiente = cursor.obtenerSiguiente();

            nuevo.cambiarAnterior(cursor);
            nuevo.cambiarSiguiente(siguiente);
            cursor.cambiarSiguiente(nuevo);

            if (siguiente != null) {
                siguiente.cambiarAnterior(nuevo);
            }
            else {
                lista.ultimo = nuevo;
            }

            cursor = nuevo;
            indice++;
        }

        lista.cantidadDatos++;
    }

    /**
     * Modifica el dato del cursor.
     *
     * @throws ExcepcionNoHayDato si la lista está vacía.
     *                            si el cursor está al final de la lista.
     */
    @Override
    public void modificarDato(T dato) {
        if (lista.vacio()) {
            throw new ExcepcionNoHayDato("La lista se encuentra vacía...");
        }

        if (cursor == null) {
            throw new ExcepcionNoHayDato("No se puede modificar, el cursor está al final de la lista...");
        }

        cursor.cambiarDato(dato);
    }

    /** Elimina el dato del cursor.
     *
     * @return el dato eliminado.
     * @throws ExcepcionNoHayDato si el cursor no apunta a un dato válido.
     */
    @Override
    public T eliminar() {
        if (cursor == null) {
            throw new ExcepcionNoHayDato("No se puede eliminar, el cursor no apunta a un dato válido...");
        }

        T datoEliminado = cursor.obtenerDato();
        org.ayed.tda.lista.Nodo<T> anterior = cursor.obtenerAnterior();
        org.ayed.tda.lista.Nodo<T> siguiente = cursor.obtenerSiguiente();

        if (anterior == null && siguiente == null) {
            lista.primero = lista.ultimo = null;
            cursor = null;
            indice = -1;
        }
        else if (anterior == null) {
            lista.primero = siguiente;
            siguiente.cambiarAnterior(null);
            cursor = siguiente;
        }
        else if (siguiente == null) {
            lista.ultimo = anterior;
            anterior.cambiarSiguiente(null);
            cursor = anterior;
            indice--;
        }
        else {
            anterior.cambiarSiguiente(siguiente);
            siguiente.cambiarAnterior(anterior);
            cursor = anterior;
            indice--;
        }

        lista.cantidadDatos--;
        return datoEliminado;
    }
}