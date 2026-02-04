package org.ayed.tda.vector;

public class Vector<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;
    private static final int TAMANIO_INICIAL = 0;

    /**
     * Constructor de Vector.
     */
    @SuppressWarnings("unchecked")
    public Vector() {
        this.tamanioFisico = TAMANIO_INICIAL;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[this.tamanioFisico];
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
            throw new ExcepcionVector("El vector dado es nulo");
        }
        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[this.tamanioFisico];
        for (int i = 0; i < this.tamanioLogico; i++) {
            this.datos[i] = vector.datos[i];
        }
    }

    /**
     * Redimensiona el vector duplicando su capacidad (factor-of-two).
     */
    @SuppressWarnings("unchecked")
    private void redimensionarFactorDos() {
        int nuevoTamanio = tamanioFisico == 0 ? 1 : tamanioFisico * 2;
        T[] nuevosDatos = (T[]) new Object[nuevoTamanio];
        
        for (int i = 0; i < tamanioLogico; i++) {
            nuevosDatos[i] = datos[i];
        }
        
        datos = nuevosDatos;
        tamanioFisico = nuevoTamanio;
    }

    /**
     * Reduce el tamaño del vector a la mitad si es necesario.
     * Aplica múltiples reducciones consecutivas mientras sea posible.
     * Reduce cuando el tamaño lógico es menor o igual a la mitad del tamaño físico.
     */
    @SuppressWarnings("unchecked")
    private void reducirTamanio() {
        // Reducir repetidamente mientras el tamaño lógico * 2 sea menor o igual al tamaño físico
        // Y el tamaño físico sea mayor que 1
        while (tamanioFisico > 1 && tamanioLogico * 2 <= tamanioFisico) {
            int nuevoTamanio = tamanioFisico / 2;
            T[] nuevosDatos = (T[]) new Object[nuevoTamanio];
            
            for (int i = 0; i < tamanioLogico; i++) {
                nuevosDatos[i] = datos[i];
            }
            
            datos = nuevosDatos;
            tamanioFisico = nuevoTamanio;
        }
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        if (tamanioLogico == tamanioFisico) {
            redimensionarFactorDos();
        }
        datos[tamanioLogico] = dato;
        tamanioLogico++;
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
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > tamanioLogico) {
            throw new ExcepcionVector("Índice inválido");
        }
        
        if (tamanioLogico == tamanioFisico) {
            redimensionarFactorDos();
        }
        
        // Desplazar elementos hacia la derecha
        for (int i = tamanioLogico; i > indice; i--) {
            datos[i] = datos[i - 1];
        }
        
        datos[indice] = dato;
        tamanioLogico++;
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (vacio()) {
            throw new ExcepcionVector("No hay datos que eliminar");
        }
        
        T eliminado = datos[tamanioLogico - 1];
        datos[tamanioLogico - 1] = null;
        tamanioLogico--;
        reducirTamanio();
        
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
     * @throws ExcepcionVector si el vector está vacío,
     *                         o si el índice no es válido.
     */
    public T eliminar(int indice) {
        if (vacio()) {
            throw new ExcepcionVector("El vector está vacío");
        }
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice no válido");
        }
        
        T datoEliminado = datos[indice];
        
        // Desplazar elementos hacia la izquierda
        for (int i = indice; i < tamanioLogico - 1; i++) {
            datos[i] = datos[i + 1];
        }
        
        datos[tamanioLogico - 1] = null;
        tamanioLogico--;
        reducirTamanio();
        
        return datoEliminado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato en el índice indicado.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice no válido");
        }
        return datos[indice];
    }

    /**
     * Modifica el dato del vector en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param dato   Dato nuevo.
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        if (indice < 0 || indice >= tamanioLogico) {
            throw new ExcepcionVector("Índice no válido");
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
     * <p>
     * NOTA: Este método es únicamente para probar
     * el TDA.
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

    /**
     * Elimina todos los elementos del vector y resetea su tamaño lógico a 0.
     */
    @SuppressWarnings("unchecked")
    public void vaciar() {
        for (int i = 0; i < tamanioLogico; i++) {
            datos[i] = null;
        }
        tamanioLogico = 0;
        tamanioFisico = 0;
        datos = (T[]) new Object[tamanioFisico];
    }
}