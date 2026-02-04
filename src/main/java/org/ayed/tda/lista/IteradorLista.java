package org.ayed.tda.lista;

import org.ayed.tda.iterador.ExcepcionNoHayDato;
import org.ayed.tda.iterador.Iterador;

class IteradorLista<T> implements Iterador<T> {
    private Lista<T> lista;
    private Nodo<T> cursor;
    private int indice;

    /**
     * Constructor de Iter.
     *
     * @param lista Lista a iterar.
     */
    IteradorLista(Lista<T> lista) {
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
     * @throws ExcepcionLista si la lista está vacía.
     *                        si el índice no es válido.
     */
    IteradorLista(Lista<T> lista, int indice) {
        if (lista == null) {
            throw new ExcepcionLista("No se puede iterar sobre una lista vacía...");
        }

        if (indice < 0 || indice > lista.tamanio()) {
            throw new ExcepcionLista("Índice fuera de rango...");
        }

        this.lista = lista;

        if (indice == lista.tamanio()) {
            this.cursor = null;  // Cursor al final de la lista
            this.indice = lista.tamanio();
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
     * @throws ExcepcionNoHayDato si la lista está vacía o el cursor está al final.
     */
    @Override
    public T dato() {
        if (lista.vacio() || cursor == null) {
            throw new ExcepcionNoHayDato("No hay dato en la posición actual...");
        }

        return cursor.obtenerDato();
    }

    /**
     * Evalúa si existe un nodo siguiente al cursor.
     *
     * @return true si hay un nodo siguiente.
     */
    @Override
    public boolean haySiguiente() {
        // Simplemente verificamos si el cursor actual apunta a algo
        return cursor != null;
    }

    /**
     * Cambia al nodo siguiente del cursor.
     *
     * @throws ExcepcionNoHayDato si no hay elemento siguiente.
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
        if (lista == null || lista.vacio()) {
            return false;
        }
        
        // Si cursor es null, estamos al final, hay anterior si la lista no está vacía
        if (cursor == null) {
            return lista.ultimo != null;
        }
        
        // Si cursor no es null, hay anterior si tiene nodo anterior
        return cursor.obtenerAnterior() != null;
    }

    /**
     * Cambia al nodo anterior del cursor.
     *
     * @throws ExcepcionNoHayDato si la lista está vacía
     *                            o no hay un elemento anterior al cursor.
     */
    @Override
    public void anterior() {
        if (!hayAnterior()) {
            throw new ExcepcionNoHayDato("No hay un elemento anterior en la lista...");
        }
        
        if (cursor == null) {
            // Estamos al final, volver al último
            cursor = lista.ultimo;
            indice = lista.tamanio() - 1;
            return;
        }

        cursor = cursor.obtenerAnterior();
        indice--;
    }

    /**
     * Agrega un dato ANTES de la posición actual del iterador.
     * El iterador queda posicionado en la posición siguiente (el nodo original).
     */
    @Override
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);

        if (lista.vacio()) {
            // Lista vacía: el nuevo nodo es primero y último
            lista.primero = lista.ultimo = nuevo;
            cursor = null;  // Cursor queda al final
            indice = 1;
        }
        else if (cursor == null) {
            // Cursor al final: agregar al final de la lista
            nuevo.cambiarAnterior(lista.ultimo);
            lista.ultimo.cambiarSiguiente(nuevo);
            lista.ultimo = nuevo;
            // El cursor permanece null (al final)
            indice = lista.tamanio() + 1;
        }
        else if (cursor == lista.primero) {
            // Agregar antes del primero
            nuevo.cambiarSiguiente(cursor);
            cursor.cambiarAnterior(nuevo);
            lista.primero = nuevo;
            // El cursor permanece en el nodo original
            indice++;
        }
        else {
            // Agregar en medio: antes del cursor actual
            Nodo<T> anterior = cursor.obtenerAnterior();
            
            nuevo.cambiarAnterior(anterior);
            nuevo.cambiarSiguiente(cursor);
            anterior.cambiarSiguiente(nuevo);
            cursor.cambiarAnterior(nuevo);
            // El cursor permanece en el nodo original
            indice++;
        }

        lista.cantidadDatos++;
    }

    /**
     * Modifica el dato del cursor.
     *
     * @throws ExcepcionNoHayDato si la lista está vacía
     *                            o el cursor está al final de la lista.
     */
    @Override
    public void modificarDato(T dato) {
        if (lista.vacio() || cursor == null) {
            throw new ExcepcionNoHayDato("No se puede modificar, no hay dato en la posición actual...");
        }

        cursor.cambiarDato(dato);
    }

    /**
     * Elimina el dato del cursor.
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
        Nodo<T> anterior = cursor.obtenerAnterior();
        Nodo<T> siguiente = cursor.obtenerSiguiente();

        if (anterior == null && siguiente == null) {
            // Único elemento
            lista.primero = lista.ultimo = null;
            cursor = null;
            indice = 0;
        }
        else if (anterior == null) {
            // Primer elemento
            lista.primero = siguiente;
            siguiente.cambiarAnterior(null);
            cursor = siguiente;
        }
        else if (siguiente == null) {
            // Último elemento
            lista.ultimo = anterior;
            anterior.cambiarSiguiente(null);
            cursor = null;  // Cursor queda al final
            indice = lista.tamanio();
        }
        else {
            // Elemento intermedio
            anterior.cambiarSiguiente(siguiente);
            siguiente.cambiarAnterior(anterior);
            cursor = siguiente;
        }

        lista.cantidadDatos--;
        return datoEliminado;
    }
}