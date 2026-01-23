package org.ayed.tda.vector;

public class VectorEstatico<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector Estático.
     *
     * @param tamanio Tamaño físico del vector.
     *                No puede ser negativo.
     * @throws ExcepcionVector si el tamaño físico es negativo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(int tamanio) {

        if (tamanio < 0) {
            throw new ExcepcionVector("El tamanio debe ser mayor o igual a 0");
        }

        this.tamanioFisico = tamanio;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[tamanioFisico];
    }

    /**
     * Constructor de copia de Vector Estático.
     *
     * @param vectorEstatico Vector a copiar.
     *                       No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(VectorEstatico<T> vectorEstatico) {
        if (vectorEstatico == null) {
            throw new ExcepcionVector("El vector es nulo");
        }

        this.tamanioFisico = vectorEstatico.tamanioFisico;
        this.tamanioLogico = vectorEstatico.tamanioLogico;
        this.datos = (T[]) new Object[tamanioFisico];

        for (int i = 0; i < tamanioLogico; i++) {
            this.datos[i] = vectorEstatico.datos[i];
        }
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     * @throws ExcepcionVector si el vector está lleno.
     */
    public void agregar(T dato) {
        if (tamanioFisico == tamanioLogico) {
            throw new ExcepcionVector("El vector esta lleno");
        }

        this.datos[tamanioLogico] = dato;
        this.tamanioLogico++;
    }

    /**
     * Agrega un dato al vector en el índice indicado.
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     * @throws ExcepcionVector si el vector está lleno o el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (tamanioLogico == tamanioFisico || indice < 0 || indice > tamanioLogico) {
            throw new ExcepcionVector("El vector esta lleno o el indice es invalido");
        }

        for (int i = tamanioLogico - 1; i >= indice; i--) {
            datos[i + 1] = datos[i];
        }

        datos[indice] = dato;
        this.tamanioLogico++;
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (tamanioLogico == 0) {
            throw new ExcepcionVector("El vector esta vacio");
        }

        T eliminado = datos[tamanioLogico - 1];
        datos[tamanioLogico - 1] = null;
        this.tamanioLogico--;

        return eliminado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a eliminar.
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío o el índice no es válido.
     */
    public T eliminar(int indice) {
        if (tamanioLogico == 0 || indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("El vector esta vacio o el indice es invalido");
        }

        T eliminado = datos[indice];

        for (int i = indice; i < tamanioLogico - 1; i++) {
            datos[i] = datos[i + 1];
        }

        datos[tamanioLogico - 1] = null;
        this.tamanioLogico--;

        return eliminado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     * @return el dato en el índice indicado.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("El indice es invalido");
        }

        return datos[indice];
    }

    /**
     * Modifica el dato del vector en el índice indicado.
     *
     * @param dato   Nuevo dato.
     * @param indice Índice del dato a modificar.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("El indice es invalido");
        }

        datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector (cantidad de elementos).
     *
     * @return el tamaño lógico del vector.
     */
    public int tamanio() {

        return tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo de datos del vector.
     *
     * @return el tamaño físico del vector.
     */
    public int tamanioMaximo() {

        return tamanioFisico;
    }

    /**
     * Evalúa si el vector está vacío.
     *
     * @return true si el vector está vacío.
     */
    public boolean vacio() {

        return tamanioLogico == 0;
    }
}