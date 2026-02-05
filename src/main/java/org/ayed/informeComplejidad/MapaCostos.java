package org.ayed.informeComplejidad;

import org.ayed.tda.vector.Vector;

public class MapaCostos<K, V> {
    private static class Entrada<K, V> {
        K clave;
        V valor;

        Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Vector<Entrada<K, V>> datos;

    public MapaCostos() {
        datos = new Vector<>();
    }

    public void agregar(K clave, V valor) {
        boolean actualizado = false;

        for (int i = 0; i < datos.tamanio(); i++) {
            Entrada<K, V> entrada = datos.dato(i);

            if (entrada.clave.equals(clave)) {
                entrada.valor = valor;
                actualizado = false;
            }
        }

        if (!actualizado) {
            datos.agregar(new Entrada<>(clave, valor));;
        }
    }

    public V obtener(K clave) {
        V dato = null;

        for (int i = 0; i < datos.tamanio(); i++) {
            Entrada<K, V> entrada = datos.dato(i);

            if (entrada.clave.equals(clave)) {
                dato = entrada.valor;
            }
        }

        return dato;
    }

    public boolean contiene(K clave) {
        boolean contiene = false;

        for (int i = 0; i < datos.tamanio(); i++) {
            if (datos.dato(i).clave.equals(clave)) {
                contiene = true;
            }
        }

        return contiene;
    }

    public void eliminar(K clave) {
        boolean eliminado = false;

        for (int i = 0; i < datos.tamanio(); i++) {
            if (datos.dato(i).clave.equals(clave)) {
                datos.eliminar(i);
                eliminado = true;
            }
        }
    }

    public int tamanio() {
        return datos.tamanio();
    }

    public boolean vacio() {
        return datos.vacio();
    }
}
