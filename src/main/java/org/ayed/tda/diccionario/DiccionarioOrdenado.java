package org.ayed.tda.diccionario;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.iterador.Iterador;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.tupla.Tupla;

/**
 * Diccionario asociativo (clave, valor) que mantiene
 * el orden de los datos en base a su clave y al
 * comparador utilizado. Está implementado con un
 * árbol binario de búsqueda no balanceado.
 *
 * @param <C> El tipo de dato de la clave.
 *            Este tipo debe ser comparable.
 * @param <V> El tipo de dato del valor.
 *            Este tipo no necesita ser comparable obligatoriamente,
 *            pero puede ser útil para el usuario si se decide
 *            implementar métodos para consultar si un valor está
 *            en el diccionario.
 */
public class DiccionarioOrdenado<C, V> {
    private org.ayed.tda.diccionario.Nodo<C, V> raiz;
    private Comparador<C> comparador;
    private int cantidadDatos;

    /**
     * Constructor.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionDiccionario si el comparador es nulo.
     */
    public DiccionarioOrdenado(Comparador<C> comparador) {
        if (comparador == null) {
            throw new ExcepcionDiccionario("El comparador no puede ser nulo");
        }
        this.comparador = comparador;
        this.raiz = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de copia de DiccionarioOrdenado.
     * <p>
     * TIP: Implementar un método que clone un subárbol.
     *
     * @param diccionarioOrdenado Diccionario a copiar.
     *                            No puede ser nulo.
     * @throws ExcepcionDiccionario si el diccionario es nulo.
     */
    public DiccionarioOrdenado(DiccionarioOrdenado<C, V> diccionarioOrdenado) {
        if (diccionarioOrdenado == null) {
            throw new ExcepcionDiccionario("El diccionario ordenado no puede ser nulo");
        }
        this.comparador = diccionarioOrdenado.comparador;
        this.cantidadDatos = diccionarioOrdenado.cantidadDatos;
        this.raiz = clonarSubarbol(diccionarioOrdenado.raiz, null);
    }

    /**
     * Obtiene el sucesor inmediato del nodo.
     *
     * @param nodo Nodo inicial.
     * @return el sucesor inmediato.
     */
    private org.ayed.tda.diccionario.Nodo<C, V> obtenerSucesorInmediato(org.ayed.tda.diccionario.Nodo<C, V> nodo) {
        org.ayed.tda.diccionario.Nodo<C, V> actual = nodo.hijoDerecho;

        // Ir al nodo más a la izquierda del subárbol derecho
        while (actual != null && actual.hijoIzquierdo != null) {
            actual = actual.hijoIzquierdo;
        }

        return actual;
    }

    /**
     * Agrega un mapeo {clave, valor} al diccionario.
     * Si ya existía la clave en el diccionario, reemplaza
     * el valor anterior y lo devuelve.
     *
     * @param clave Clave a agregar.
     * @param valor Valor a agregar.
     * @return el valor anterior. Si no había un valor
     * anterior, devuelve null.
     */
    public V agregar(C clave, V valor) {
        // Caso especial: árbol vacío
        if (this.raiz == null) {
            this.raiz = new org.ayed.tda.diccionario.Nodo<>(clave, valor);
            this.raiz.padre = null;
            this.cantidadDatos++;
            return null;
        }

        org.ayed.tda.diccionario.Nodo<C, V> actual = this.raiz;
        org.ayed.tda.diccionario.Nodo<C, V> padre = null;
        int comparacion = 0;

        // Buscar la posición correcta
        while (actual != null) {
            padre = actual;
            comparacion = this.comparador.comparar(clave, actual.clave);

            if (comparacion < 0) {
                actual = actual.hijoIzquierdo;
            } else if (comparacion > 0) {
                actual = actual.hijoDerecho;
            } else {
                // Clave existe, reemplazar valor
                V valorAnterior = actual.valor;
                actual.valor = valor;
                return valorAnterior;
            }
        }

        // Insertar nuevo nodo
        org.ayed.tda.diccionario.Nodo<C, V> nuevoNodo = new org.ayed.tda.diccionario.Nodo<>(clave, valor);
        nuevoNodo.padre = padre;

        if (comparacion < 0) {
            padre.hijoIzquierdo = nuevoNodo;
        } else {
            padre.hijoDerecho = nuevoNodo;
        }

        this.cantidadDatos++;
        return null;
    }

    /**
     * Elimina un mapeo {clave, valor} del diccionario,
     * si existe. Si no existe, el diccionario queda en
     * el mismo estado.
     * <p>
     * NOTA: Para eliminar nodos interiores, se utiliza
     * el sucesor inmediato.
     *
     * @param clave Clave a eliminar.
     * @return el valor eliminado. Si no se eliminó
     * un valor, devuelve null.
     */
    public V eliminar(C clave) {
        if (this.raiz == null) {
            return null;
        }

        org.ayed.tda.diccionario.Nodo<C, V> actual = this.raiz;
        org.ayed.tda.diccionario.Nodo<C, V> padre = null;

        // Buscar el nodo a eliminar
        while (actual != null) {
            int comparacion = this.comparador.comparar(clave, actual.clave);

            if (comparacion == 0) {
                // Nodo encontrado, proceder a eliminarlo
                V valorEliminado = actual.valor;
                this.cantidadDatos--;

                // Caso 1: Nodo hoja (sin hijos)
                if (actual.hijoIzquierdo == null && actual.hijoDerecho == null) {
                    if (actual == this.raiz) {
                        this.raiz = null;
                    } else if (padre.hijoIzquierdo == actual) {
                        padre.hijoIzquierdo = null;
                    } else {
                        padre.hijoDerecho = null;
                    }
                }
                // Caso 2: Nodo con solo hijo derecho
                else if (actual.hijoIzquierdo == null) {
                    if (actual == this.raiz) {
                        this.raiz = actual.hijoDerecho;
                        if (this.raiz != null) {
                            this.raiz.padre = null;
                        }
                    } else if (padre.hijoIzquierdo == actual) {
                        padre.hijoIzquierdo = actual.hijoDerecho;
                        if (actual.hijoDerecho != null) {
                            actual.hijoDerecho.padre = padre;
                        }
                    } else {
                        padre.hijoDerecho = actual.hijoDerecho;
                        if (actual.hijoDerecho != null) {
                            actual.hijoDerecho.padre = padre;
                        }
                    }
                }
                // Caso 3: Nodo con solo hijo izquierdo
                else if (actual.hijoDerecho == null) {
                    if (actual == this.raiz) {
                        this.raiz = actual.hijoIzquierdo;
                        if (this.raiz != null) {
                            this.raiz.padre = null;
                        }
                    } else if (padre.hijoIzquierdo == actual) {
                        padre.hijoIzquierdo = actual.hijoIzquierdo;
                        if (actual.hijoIzquierdo != null) {
                            actual.hijoIzquierdo.padre = padre;
                        }
                    } else {
                        padre.hijoDerecho = actual.hijoIzquierdo;
                        if (actual.hijoIzquierdo != null) {
                            actual.hijoIzquierdo.padre = padre;
                        }
                    }
                }
                // Caso 4: Nodo con dos hijos
                else {
                    org.ayed.tda.diccionario.Nodo<C, V> sucesor = obtenerSucesorInmediato(actual);

                    // Reemplazar datos del nodo actual con el sucesor
                    actual.clave = sucesor.clave;
                    actual.valor = sucesor.valor;

                    // ✅ FIX: Validar que sucesor.padre no sea null antes de acceder a sus campos
                    if (sucesor.padre != null) {
                        // Eliminar el sucesor de su posición original
                        // El sucesor nunca tiene hijo izquierdo
                        if (sucesor.padre.hijoIzquierdo == sucesor) {
                            sucesor.padre.hijoIzquierdo = sucesor.hijoDerecho;
                        } else {
                            sucesor.padre.hijoDerecho = sucesor.hijoDerecho;
                        }

                        if (sucesor.hijoDerecho != null) {
                            sucesor.hijoDerecho.padre = sucesor.padre;
                        }
                    }
                }

                return valorEliminado;
            } else if (comparacion < 0) {
                padre = actual;
                actual = actual.hijoIzquierdo;
            } else {
                padre = actual;
                actual = actual.hijoDerecho;
            }
        }

        // Si no se encontró la clave
        return null;
    }

    /**
     * Obtiene un mapeo {clave, valor} del diccionario,
     * si existe.
     *
     * @param clave Clave a buscar.
     * @return el valor buscado. Si no existe, devuelve
     * null.
     */
    public V obtenerValor(C clave) {
        org.ayed.tda.diccionario.Nodo<C, V> actual = this.raiz;

        while (actual != null) {
            int comparacion = this.comparador.comparar(clave, actual.clave);

            if (comparacion == 0) {
                // Clave encontrada
                return actual.valor;
            } else if (comparacion < 0) {
                // Buscar en subárbol izquierdo
                actual = actual.hijoIzquierdo;
            } else {
                // Buscar en subárbol derecho
                actual = actual.hijoDerecho;
            }
        }

        // Clave no encontrada
        return null;
    }

    /**
     * Devuelve el recorrido inorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> inorder() {
        Lista<Tupla<C, V>> lista = new Lista<>();
        inorderRecursivo(this.raiz, lista);
        return lista;
    }

    /**
     * Método auxiliar recursivo para el recorrido inorder.
     */
    private void inorderRecursivo(org.ayed.tda.diccionario.Nodo<C, V> nodo, Lista<Tupla<C, V>> lista) {
        if (nodo == null) {
            return;
        }

        // 1. Recorrer subárbol izquierdo
        inorderRecursivo(nodo.hijoIzquierdo, lista);

        // 2. Visitar nodo actual
        lista.agregar(new Tupla<>(nodo.clave, nodo.valor));

        // 3. Recorrer subárbol derecho
        inorderRecursivo(nodo.hijoDerecho, lista);
    }

    /**
     * Devuelve el recorrido preorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> preorder() {
        Lista<Tupla<C, V>> lista = new Lista<>();
        preorderRecursivo(this.raiz, lista);
        return lista;
    }

    /**
     * Método auxiliar recursivo para el recorrido preorder.
     */
    private void preorderRecursivo(org.ayed.tda.diccionario.Nodo<C, V> nodo, Lista<Tupla<C, V>> lista) {
        if (nodo == null) {
            return;
        }

        // 1. Visitar nodo actual (Raíz)
        lista.agregar(new Tupla<>(nodo.clave, nodo.valor));

        // 2. Recorrer subárbol izquierdo
        preorderRecursivo(nodo.hijoIzquierdo, lista);

        // 3. Recorrer subárbol derecho
        preorderRecursivo(nodo.hijoDerecho, lista);
    }

    /**
     * Devuelve el recorrido postorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> postorder() {
        Lista<Tupla<C, V>> lista = new Lista<>();
        postorderRecursivo(this.raiz, lista);
        return lista;
    }

    /**
     * Método auxiliar recursivo para el recorrido postorder.
     */
    private void postorderRecursivo(org.ayed.tda.diccionario.Nodo<C, V> nodo, Lista<Tupla<C, V>> lista) {
        if (nodo == null) {
            return;
        }

        // 1. Recorrer subárbol izquierdo
        postorderRecursivo(nodo.hijoIzquierdo, lista);

        // 2. Recorrer subárbol derecho
        postorderRecursivo(nodo.hijoDerecho, lista);

        // 3. Visitar nodo actual (Raíz)
        lista.agregar(new Tupla<>(nodo.clave, nodo.valor));
    }

    /**
     * Devuelve el recorrido en ancho del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> ancho() {
        Lista<Tupla<C, V>> lista = new Lista<>();
        int altura = calcularAltura(this.raiz);

        for (int nivel = 0; nivel < altura; nivel++) {
            recorrerNivel(this.raiz, nivel, lista);
        }

        return lista;
    }

    /**
     * Calcula la altura del árbol.
     */
    private int calcularAltura(org.ayed.tda.diccionario.Nodo<C, V> nodo) {
        if (nodo == null) {
            return 0;
        }

        int alturaIzq = calcularAltura(nodo.hijoIzquierdo);
        int alturaDer = calcularAltura(nodo.hijoDerecho);

        return Math.max(alturaIzq, alturaDer) + 1;
    }

    /**
     * Recorre un nivel específico del árbol.
     */
    private void recorrerNivel(org.ayed.tda.diccionario.Nodo<C, V> nodo, int nivel, Lista<Tupla<C, V>> lista) {
        if (nodo == null) {
            return;
        }

        if (nivel == 0) {
            // Estamos en el nivel deseado, agregar el nodo
            lista.agregar(new Tupla<>(nodo.clave, nodo.valor));
        } else {
            // Bajar un nivel en ambos subárboles
            recorrerNivel(nodo.hijoIzquierdo, nivel - 1, lista);
            recorrerNivel(nodo.hijoDerecho, nivel - 1, lista);
        }
    }

    /**
     * Obtiene el tamaño del diccionario.
     *
     * @return el tamaño del diccionario.
     */
    public int tamanio() {
        return this.cantidadDatos;
    }

    /**
     * Evalúa si el diccionario está vacío.
     *
     * @return true si el diccionario está vacío.
     */
    public boolean vacio() {
        return this.cantidadDatos == 0;
    }

    /**
     * Clona un subárbol recursivamente.
     *
     * @param nodo  Raíz del subárbol a clonar.
     * @param padre Padre del nodo a clonar.
     * @return la raíz del subárbol clonado, o null si el nodo es null.
     */
    private org.ayed.tda.diccionario.Nodo<C, V> clonarSubarbol(org.ayed.tda.diccionario.Nodo<C, V> nodo, org.ayed.tda.diccionario.Nodo<C, V> padre) {
        if (nodo == null) {
            return null;
        }

        org.ayed.tda.diccionario.Nodo<C, V> nuevoNodo = new org.ayed.tda.diccionario.Nodo<>(nodo.clave, nodo.valor);
        nuevoNodo.padre = padre;
        nuevoNodo.hijoIzquierdo = clonarSubarbol(nodo.hijoIzquierdo, nuevoNodo);
        nuevoNodo.hijoDerecho = clonarSubarbol(nodo.hijoDerecho, nuevoNodo);

        return nuevoNodo;
    }

    /**
     * Obtiene un iterador de las claves del diccionario
     * en orden ascendente.
     *
     * @return el iterador.
     * @see Iterador
     */
    public Iterador<C> iteradorClaves() {
        return new IteradorArbol<>(this.raiz);
    }
}
