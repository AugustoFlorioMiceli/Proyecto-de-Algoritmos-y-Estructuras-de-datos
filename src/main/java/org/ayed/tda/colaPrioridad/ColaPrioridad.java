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
        this.datos = new Vector<>();

        for (int i = 0; i < colaPrioridad.datos.tamanio(); i++) {
            this.datos.agregar(colaPrioridad.datos.dato(i));
        }

    }


    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia arriba, comparando el dato actual
     * con su padre, hasta cumplir con el invariante.
     * Inicia en el último dato del vector.
     */


    private void heapificarHaciaArriba() {

        int indiceActual = datos.tamanio() - 1; // Último elemento insertado

        while (indiceActual > 0) {

            int indicePadre = (indiceActual - 1) / 2;

            // Si el hijo tiene mayor prioridad que el padre, intercambiar
            if (comparador.comparar(datos.dato(indiceActual), datos.dato(indicePadre)) > 0) {

                // Intercambiar
                T temp = datos.dato(indiceActual);
                datos.agregar(datos.dato(indicePadre), indiceActual);
                datos.agregar(temp, indicePadre);

                // Subir al índice del padre
                indiceActual = indicePadre;
            } else {
                // Forzar salida del while
                indiceActual = 0;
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

        int indiceActual = 0; // Comienza en la raíz
        int tamanio = datos.tamanio();
        boolean continuar = true;

        while (continuar && (2 * indiceActual + 1) < tamanio) {

            int indiceHijoIzq = 2 * indiceActual + 1;
            int indiceHijoDer = 2 * indiceActual + 2;
            int indiceMayorPrioridad = indiceActual;

            // Verificar si el hijo izquierdo tiene mayor prioridad
            if (comparador.comparar(datos.dato(indiceHijoIzq), datos.dato(indiceMayorPrioridad)) > 0) {
                indiceMayorPrioridad = indiceHijoIzq;
            }

            // Verificar si el hijo derecho existe y tiene mayor prioridad
            if (indiceHijoDer < tamanio &&
                    comparador.comparar(datos.dato(indiceHijoDer), datos.dato(indiceMayorPrioridad)) > 0) {
                indiceMayorPrioridad = indiceHijoDer;
            }

            // Si el nodo actual ya tiene la mayor prioridad, terminar
            if (indiceMayorPrioridad == indiceActual) {
                continuar = false;
            } else {

                // Intercambiar con el hijo de mayor prioridad
                T temp = datos.dato(indiceActual);
                datos.agregar(datos.dato(indiceMayorPrioridad), indiceActual);
                datos.agregar(temp, indiceMayorPrioridad);

                // Bajar al índice del hijo
                indiceActual = indiceMayorPrioridad;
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

        datos.agregar(dato); // Agregar al final del vector
        heapificarHaciaArriba(); // Reordenar para mantener el invariante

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
            throw new ExcepcionColaPrioridad("La cola está vacía");
        }

        T datoMaximo = datos.dato(0); // Guardar la raiz (mayor prioridad)
        T ultimoDato = datos.eliminar(datos.tamanio() - 1); // Quitar el último elemento

        // Si quedan elementos, poner el último en la raíz y reordenar
        if (!vacio()) {

            datos.agregar(ultimoDato,0 );
            heapificarHaciaAbajo();

        }

        return datoMaximo;

    }



    /**
     * Obtiene el siguiente dato de la cola (mayor prioridad).
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */

    public T siguiente() {

        if (vacio()) {
            throw new ExcepcionColaPrioridad("La cola está vacía");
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
