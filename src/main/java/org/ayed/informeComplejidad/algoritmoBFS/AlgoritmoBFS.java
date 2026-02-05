package org.ayed.informeComplejidad.algoritmoBFS;

import java.util.Map;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.NodoUnificado;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.conjunto.Conjunto;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

public class AlgoritmoBFS implements AlgoritmoBFSInterfaz {
    private Lista<NodoUnificado<Celda>> abiertos;
    private Conjunto<Celda> cerrados;

    public AlgoritmoBFS(int capacidad) {
        this.abiertos = new Lista<>();
        this.cerrados = Conjunto.crearConFactor(capacidad);
    }

    public Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin) {
        long inicioDelTiempo = System.currentTimeMillis();

        NodoUnificado<Celda> nodoInicial = new NodoUnificado<Celda>(inicio, null, 0, 0);
        abiertos.agregar(nodoInicial);

        int nodosExpandidos = 0;
        NodoUnificado<Celda> destino = null;

        while (!abiertos.vacio() && destino == null) {
            NodoUnificado<Celda> actual = abiertos.dato(0);
            abiertos.eliminar(0);

            cerrados.agregar(actual.obtenerVertice());
            nodosExpandidos++;

            if (actual.obtenerVertice().equals(fin)) {
                destino = actual;
            }
            else {
                Map<Celda, Integer> vecinosMap = grafo.obtenerAdyacentes(actual.obtenerVertice());

                for (Celda vecino : vecinosMap.keySet()) {
                    if (!estaEnCerrados(vecino) && !estaEnAbiertos(vecino)) {
                        int nuevaDistancia = actual.obtenerCostoDelCamino() + 1;

                        NodoUnificado<Celda> nuevo = new NodoUnificado<Celda>(vecino, actual, nuevaDistancia, 0);
                        abiertos.agregar(nuevo);
                    }
                }
            }
        }

        Resultado resultado = reconstruirResultado(destino, nodosExpandidos);

        long finDelTiempo = System.currentTimeMillis();
        resultado.cambiarTiempoMS(finDelTiempo - inicioDelTiempo);

        return resultado;
    }

    private boolean estaEnAbiertos(Celda celda) {
        boolean encontrado = false;
        int i = 0;
        boolean avanzar = (i < abiertos.tamanio());

        while (avanzar) {
            NodoUnificado<Celda> nodo = abiertos.dato(i);
            encontrado = nodo.obtenerVertice().equals(celda);
            i++;

            avanzar = (!encontrado && i < abiertos.tamanio());
        }

        return encontrado;
    }

    private boolean estaEnCerrados(Celda celda) {
        return cerrados.contiene(celda);
    }

    private Resultado reconstruirResultado(NodoUnificado<Celda> fin, int nodosExpandidos) {
        Lista<Celda> camino = new Lista<>();
        int distancia = 0;
        boolean existe = false;

        if (fin != null) {
            existe = true;
            distancia = fin.obtenerCostoDelCamino();

            NodoUnificado<Celda> actual = fin;
            boolean avanzar = true;

            while (avanzar) {
                camino.agregar(actual.obtenerVertice(), 0);
                actual = actual.obtenerPadre();
                avanzar = (actual != null);
            }
        }

        Resultado resultado = new Resultado(camino, nodosExpandidos, distancia, 0, existe);
        return resultado;
    }
}
