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
        this.datos = (T[]) new Object[this.tamanioFisico];
    }

    /**
     * Constructor de copia de Vector.
     *
     * @param vector Vector a copiar.
     *               No puede ser nulo.
     * @throws org.ayed.tda.vector.ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public Vector(Vector<T> vector) {
        if (vector == null)
            throw new org.ayed.tda.vector.ExcepcionVector("el vector dado es nulo");
        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[this.tamanioFisico];
        for (int i = 0; i < this.tamanioLogico; i++) {
            this.datos[i] = vector.datos[i];
        }
    }

    private void redimensionarFactorUno(Vector<T> vector) {
        this.tamanioFisico = vector.tamanioFisico + 1;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[this.tamanioFisico];
        for (int i = 0; i < this.tamanioLogico; i++) {
            this.datos[i] = vector.datos[i];
        }
    }


    /**
     * elimina un espacio del vector
     * el tamaño fisicp y logico se resta en uno
     * @param vector
     */
    private void redimension_Eliminar_Espacio(Vector<T> vector) {
        this.tamanioFisico = vector.tamanioFisico - 1;
        this.tamanioLogico = vector.tamanioLogico - 1;
        this.datos = (T[]) new Object[this.tamanioFisico];
        for (int i = 0; i < this.tamanioLogico; i++) {
            this.datos[i] = vector.datos[i];
        }
    }

    public void mostrarElementos() {
        for (int i = 0; i < this.tamanioLogico; i++) {
            if (!(this.datos[i] == null))
                System.out.println(this.datos[i]);
        }
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        if (this.tamanioLogico == tamanioFisico)
            redimensionarFactorUno(new Vector<>(this));
        this.datos[tamanioLogico] = dato;
        this.tamanioLogico++;
    }

    /**
     * Agrega un dato al vector en el índice indicado.
     * <p>
     * Ejemplo:
     *
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * agregar(9, 2);
     * >> [1, 3, 9, 2, 7, 0]
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño del vector.
     * @throws org.ayed.tda.vector.ExcepcionVector si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (this.tamanioLogico >= this.tamanioFisico)
            redimensionarFactorUno(new Vector<>(this));
        if (indice < 0 || indice >= this.tamanioFisico)
            throw new org.ayed.tda.vector.ExcepcionVector("indice invalido");
        this.tamanioLogico++;
        for (int i = indice; i < this.tamanioFisico - 1; i++) {
            T g = this.datos[i];
            this.datos[i] = dato;
            if (i + 1 < this.tamanioFisico - 1)
                dato = g;
            else if (i + 1 == tamanioFisico - 1)
                this.datos[i + 1] = g;
        }
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws org.ayed.tda.vector.ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (this.tamanioLogico <= 0)
            throw new org.ayed.tda.vector.ExcepcionVector("no ahi datos que eliminar");
        T eliminado = this.datos[tamanioLogico - 1];
        this.datos[this.tamanioLogico - 1] = null;
        redimension_Eliminar_Espacio(new Vector<>(this));
        return eliminado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     * <p>
     * Ejemplo:
     *
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * eliminar(1);
     * >> [1, 2, 7, 0]
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato eliminado.
     * @throws org.ayed.tda.vector.ExcepcionVector si el vector está vacío,
     *                         o si el índice no es válido.
     */
    public T eliminar(int indice) {
        if (indice < 0 || indice >= this.tamanioLogico)
            throw new org.ayed.tda.vector.ExcepcionVector("indice no valido");
        T datoeliminado = this.datos[indice];
        this.datos[indice] = null;
        T moverdato;
        for (int i = indice; i < this.tamanioLogico; i++) {
            if (i + 1 < this.tamanioLogico) {
                moverdato = this.datos[i + 1];
            } else
                moverdato = null;
            this.datos[i] = moverdato;
        }
        redimension_Eliminar_Espacio(new Vector<>(this));
        return datoeliminado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato en el índice indicado.
     * @throws org.ayed.tda.vector.ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
        if (indice < 0 || indice >= this.tamanioLogico)
            throw new org.ayed.tda.vector.ExcepcionVector("indice no valido");
        T dato = this.datos[indice];
        return dato;
    }

    /**
     * Modifica el dato del vector en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @throws org.ayed.tda.vector.ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        if (indice < 0 || indice >= this.tamanioLogico)
            throw new ExcepcionVector("indice no valido");
        this.datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector.
     *
     * @return el tamaño del vector.
     */
    public int tamanio() {
        return this.tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo del vector.
     * <p>
     * NOTA: Este método es únicamente para probar
     * el TDA.
     *
     * @return el tamaño máximo del vector.
     */
    public int tamanioMaximo() {
        return this.tamanioFisico;
    }

    /**
     * Evalúa si el vector está vacío.
     *
     * @return true si el vector está vacío.
     */
    public boolean vacio() {
        return this.tamanioLogico == 0;
    }

}

