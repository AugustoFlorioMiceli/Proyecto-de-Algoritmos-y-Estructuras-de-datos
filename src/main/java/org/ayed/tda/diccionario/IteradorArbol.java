package org.ayed.tda.diccionario;

import org.ayed.tda.iterador.ExcepcionOperacionNoPermitida;
import org.ayed.tda.iterador.Iterador;
import org.ayed.tda.lista.Pila;

public class IteradorArbol<C> implements Iterador<C> {
    private Pila<Nodo<C, ?>> pilaAdelante;
    private Pila<Nodo<C, ?>> pilaAtras;
    private Nodo<C, ?> actual;

    /**
     * Constructor del IteradorArbol.
     * Inicializa el iterador en el primer elemento del recorrido inorden del árbol.
     *
     * @param raiz Nodo raíz del árbol a iterar.
     *             Puede ser nulo si el árbol está vacío.
     */
    public IteradorArbol(Nodo<C, ?> raiz) {
        pilaAdelante = new Pila<>();
        pilaAtras = new Pila<>();

        apilarHijosIzquierdos(raiz);

        actual = null;
    }

    /**
     * Apila todos los nodos del camino más a la izquierda desde el nodo dado.
     * Este método es utilizado para preparar el recorrido inorden.
     *
     * @param nodo Nodo desde el cual comenzar a apilar los hijos izquierdos.
     *             Puede ser nulo.
     */
    public void apilarHijosIzquierdos(Nodo<C, ?> nodo) {
        while (nodo != null) {
            pilaAdelante.agregar(nodo);
            nodo = nodo.hijoIzquierdo;
        }
    }

    /**
     * Verifica si existe un elemento siguiente en el recorrido.
     *
     * @return true si hay un elemento siguiente, false en caso contrario.
     */
    @Override
    public boolean haySiguiente() {
        return !pilaAdelante.vacio();
    }

    /**
     * Verifica si existe un elemento anterior en el recorrido.
     *
     * @return true si hay un elemento anterior, false en caso contrario.
     */
    @Override
    public boolean hayAnterior() {
        return !pilaAtras.vacio();
    }

    /**
     * Obtiene la clave del nodo actual.
     *
     * @return La clave del nodo actual.
     * @throws ExcepcionOperacionNoPermitida si no se ha llamado a siguiente() o anterior() previamente.
     */
    @Override
    public C dato() {
        if (actual == null) {
            throw new ExcepcionOperacionNoPermitida("Debe llamarse a siguiente o anterior.");
        }

        return actual.clave;
    }

    /**
     * Avanza el iterador al siguiente elemento del recorrido inorden.
     * Actualiza la pila de elementos anteriores y avanza en la pila de elementos adelante.

     */
    @Override
    public void siguiente() {
        if (haySiguiente()) {
            if (actual != null) {
                pilaAtras.agregar(actual);
            }

            actual = pilaAdelante.eliminar();

            if (actual.hijoDerecho != null) {
                apilarHijosIzquierdos(actual.hijoDerecho);
            }
        }
    }

    /**
     * Retrocede el iterador al elemento anterior del recorrido.
     * Actualiza la pila de elementos adelante y retrocede en la pila de elementos atrás.
 
     */
    @Override
    public void anterior() {
        if (hayAnterior()) {
            if (actual != null) {
                pilaAdelante.agregar(actual);
            }

            actual = pilaAtras.eliminar();
        }
    }


    @Override
    public void modificarDato(C nuevoDato) {
        throw new ExcepcionOperacionNoPermitida("No está permitido modificar datos en este iterador.");
    }

    @Override
    public void agregar(C dato) {
        throw new ExcepcionOperacionNoPermitida("No está permitido agregar datos en este iterador.");
    }

    @Override
    public C eliminar() {
        throw new ExcepcionOperacionNoPermitida("No está permitido eliminar datos en este iterador.");
    }
}