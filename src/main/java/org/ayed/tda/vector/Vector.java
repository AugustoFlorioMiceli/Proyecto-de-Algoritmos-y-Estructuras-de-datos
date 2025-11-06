package org.ayed.tda.vector;

public class Vector<T> {

    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector.
     */
    @SuppressWarnings("unchecked")
    public Vector() {
        this.tamanioFisico = 0;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[tamanioFisico];
    }

    /**
     * Constructor de copia de Vector.
     *
     * @param vector Vector a copiar.
     *               No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public Vector(Vector<T> vector) {
        if (vector == null) {
            throw new ExcepcionVector("El vector no puede ser nulo");
        }

        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[tamanioFisico];

        for (int i = 0; i < tamanioLogico; i++) {
            this.datos[i] = vector.datos[i];
        }
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    @SuppressWarnings("unchecked")
    public void agregar(T dato) {
        if (tamanioLogico == tamanioFisico) {


            if (tamanioFisico == 0) {
                this.tamanioFisico = 1;
            } else {
                this.tamanioFisico = tamanioFisico * 2;
            }
            T[] nuevoVector = (T[]) new Object[tamanioFisico];

            for (int i = 0; i < tamanioLogico; i++) {
                nuevoVector[i] = this.datos[i];
            }
            this.datos = nuevoVector;
        }

        datos[tamanioLogico] = dato;
        tamanioLogico++;
    }

    /**
     * Agrega un dato al vector en el índice indicado.
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     * @throws ExcepcionVector si el índice no es válido.
     */
    @SuppressWarnings("unchecked")
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > tamanioLogico) {
            throw new ExcepcionVector("Indice invalido");
        }

        if (tamanioLogico == tamanioFisico) {

            if (tamanioFisico == 0) {
                this.tamanioFisico = 1;
            } else {
                this.tamanioFisico = tamanioFisico * 2;
            }
            T[] nuevoVector = (T[]) new Object[tamanioFisico];

            for (int i = 0; i < tamanioLogico; i++) {
                nuevoVector[i] = this.datos[i];
            }
            this.datos = nuevoVector;
        }

        for (int i = tamanioLogico; i > indice; i--) {
            datos[i] = datos[i - 1];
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
    @SuppressWarnings("unchecked")
    public T eliminar() {
        if (tamanioLogico == 0) {
            throw new ExcepcionVector("Vector vacio");
        }

        T eliminado = datos[tamanioLogico - 1];
        datos[tamanioLogico - 1] = null;
        tamanioLogico--;

        if (tamanioLogico <= tamanioFisico / 2 && tamanioFisico > 4){

            this.tamanioFisico = tamanioFisico / 2;
            T[] nuevoVector = (T[]) new Object[tamanioFisico];

            for (int i = 0; i < tamanioLogico; i++) {
                nuevoVector[i] = this.datos[i];
            }

            this.datos = nuevoVector;
        }

        return eliminado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a eliminar.
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío o el índice no es válido.
     */
    @SuppressWarnings("unchecked")
    public T eliminar(int indice) {


        if (indice < 0 || indice >= tamanioLogico || tamanioLogico == 0) {
            throw new ExcepcionVector("Indice invalido");
        }

        T eliminado = datos[indice];

        for (int i = indice; i < tamanioLogico - 1; i++) {
            datos[i] = datos[i + 1];
        }

        datos[tamanioLogico - 1] = null;
        tamanioLogico--;


        if (tamanioLogico <= tamanioFisico / 2 && tamanioFisico > 4){

            this.tamanioFisico = tamanioFisico / 2;
            T[] nuevoVector = (T[]) new Object[tamanioFisico];

            for (int i = 0; i < tamanioLogico; i++) {
                nuevoVector[i] = this.datos[i];
            }
            this.datos = nuevoVector;

        }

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
            throw new ExcepcionVector("Indice invalido");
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
            throw new ExcepcionVector("Indice invalido");
        }
        datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector.
     *
     * @return el tamaño del vector.
     */
    public int tamanio() {
        return tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo del vector.
     *
     * @return el tamaño máximo del vector.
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