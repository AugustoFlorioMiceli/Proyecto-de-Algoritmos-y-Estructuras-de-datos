package org.ayed.tda.colaPrioridad;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.vector.Vector;

public class ColaPrioridad<T> {
    // NOTA: Implementar el vector con factor-of-two
    // para tener complejidades logarítmicas.
    private Vector<T> datos;
    private Comparador<T> comparador;

    /**
     * Constructor de ColaPrioridad.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionColaPrioridad si el comparador es nulo.
     */
    public ColaPrioridad(Comparador<T> comparador) {
        if (comparador == null) {
            throw new ExcepcionColaPrioridad("El comparador no puede ser nulo");
        }
        this.comparador = comparador;
        this.datos = new Vector<>();
    }

    /**
     * Constructor de copia de ColaPrioridad.
     *
     * @param colaPrioridad Cola a copiar.
     *                      No puede ser nula.
     * @throws ExcepcionColaPrioridad si la cola es nula.
     */
    public ColaPrioridad(ColaPrioridad<T> colaPrioridad) {
        if (colaPrioridad == null) {
            throw new ExcepcionColaPrioridad("La cola de prioridad no puede ser nula");
        }
        this.comparador = colaPrioridad.comparador;
        this.datos = new Vector<>(colaPrioridad.datos);
    }

    /**
     * Obtiene el índice del padre de un nodo en el heap.
     *
     * @param indice Índice del nodo hijo.
     * @return el índice del padre.
     */
    private int indicePadre(int indice) {
        return (indice - 1) / 2;
    }

    /**
     * Obtiene el índice del hijo izquierdo de un nodo en el heap.
     *
     * @param indice Índice del nodo padre.
     * @return el índice del hijo izquierdo.
     */
    private int indiceHijoIzquierdo(int indice) {
        return 2 * indice + 1;
    }

    /**
     * Obtiene el índice del hijo derecho de un nodo en el heap.
     *
     * @param indice Índice del nodo padre.
     * @return el índice del hijo derecho.
     */
    private int indiceHijoDerecho(int indice) {
        return 2 * indice + 2;
    }

    /**
     * Intercambia dos elementos en el vector.
     *
     * @param i Índice del primer elemento.
     * @param j Índice del segundo elemento.
     */
    private void intercambiar(int i, int j) {
        T temp = datos.dato(i);
        datos.modificarDato(datos.dato(j), i);
        datos.modificarDato(temp, j);
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia arriba, comparando el dato actual
     * con su padre, hasta cumplir con el invariante.
     * Inicia en el último dato del vector.
     */
    private void heapificarHaciaArriba() {
        int indice = datos.tamanio() - 1;
        
        while (indice > 0) {
            int indicePadre = indicePadre(indice);
            
            // Si el hijo tiene mayor prioridad que el padre, intercambiar
            if (comparador.comparar(datos.dato(indice), datos.dato(indicePadre)) > 0) {
                intercambiar(indice, indicePadre);
                indice = indicePadre;
            } else {
                break;
            }
        }
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia abajo, comparando el dato actual
     * con el hijo con mayor prioridad, hasta cumplir con el
     * invariante. Inicia en el primer dato del vector.
     */
    private void heapificarHaciaAbajo() {
        int indice = 0;
        int tamanio = datos.tamanio();
        
        while (indiceHijoIzquierdo(indice) < tamanio) {
            int indiceHijoMayor = indiceHijoIzquierdo(indice);
            int indiceHijoDer = indiceHijoDerecho(indice);
            
            // Determinar cuál hijo tiene mayor prioridad
            if (indiceHijoDer < tamanio && 
                comparador.comparar(datos.dato(indiceHijoDer), datos.dato(indiceHijoMayor)) > 0) {
                indiceHijoMayor = indiceHijoDer;
            }
            
            // Si el hijo tiene mayor prioridad que el padre, intercambiar
            if (comparador.comparar(datos.dato(indiceHijoMayor), datos.dato(indice)) > 0) {
                intercambiar(indice, indiceHijoMayor);
                indice = indiceHijoMayor;
            } else {
                break;
            }
        }
    }

    /**
     * Agrega el dato a la cola, manteniendo el invariante
     * del Heap.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        datos.agregar(dato);
        heapificarHaciaArriba();
    }

    /**
     * Elimina el siguiente dato de la cola (mayor prioridad),
     * manteniendo el invariante del Heap.
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T eliminar() {
        if (vacio()) {
            throw new ExcepcionColaPrioridad("La cola de prioridad está vacía");
        }
        
        T datoEliminado = datos.dato(0);
        
        // Mover el último elemento a la raíz
        datos.modificarDato(datos.dato(datos.tamanio() - 1), 0);
        datos.eliminar();
        
        // Reordenar el heap si no quedó vacío
        if (!vacio()) {
            heapificarHaciaAbajo();
        }
        
        return datoEliminado;
    }

    /**
     * Obtiene el siguiente dato de la cola (mayor prioridad).
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T siguiente() {
        if (vacio()) {
            throw new ExcepcionColaPrioridad("La cola de prioridad está vacía");
        }
        return datos.dato(0);
    }

    /**
     * Obtiene el tamaño de la cola.
     *
     * @return el tamaño de la cola.
     */
    public int tamanio() {
        return datos.tamanio();
    }

    /**
     * Evalúa si la cola está vacía.
     *
     * @return true si la cola está vacía.
     */
    public boolean vacio() {
        return datos.vacio();
    }
}