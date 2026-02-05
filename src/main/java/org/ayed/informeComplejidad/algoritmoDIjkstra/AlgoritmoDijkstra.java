package org.ayed.informeComplejidad.algoritmoDIjkstra;

import java.util.Map;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.ComparadorNodoUnificado;
import org.ayed.informeComplejidad.CriterioComparacion;
import org.ayed.informeComplejidad.NodoUnificado;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.conjunto.Conjunto;
import org.ayed.tda.conjunto.ConjuntoOrdenado;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.iterador.Iterador;
import org.ayed.tda.lista.Lista;

public class AlgoritmoDijkstra implements AlgoritmoDijsktraInterfaz {
    private ConjuntoOrdenado<NodoUnificado<Celda>> abiertos;
    private Conjunto<Celda> cerrados;

    public AlgoritmoDijkstra(int capacidad) {
        ComparadorNodoUnificado<Celda> comparador = new ComparadorNodoUnificado<>(CriterioComparacion.DIJKSTRA);
        this.abiertos = new ConjuntoOrdenado<>(comparador);
        this.cerrados = Conjunto.crearConFactor(capacidad);
    }

    public Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin) {
        long inicioDelTiempo = System.currentTimeMillis();

        NodoUnificado<Celda> nodoInicial = new NodoUnificado<Celda>(inicio, null, 0, 0);
        abiertos.agregar(nodoInicial);

        int nodosExpandidos = 0;
        NodoUnificado<Celda> destino = null;

        while (!abiertos.vacio() && destino == null) {
            
                NodoUnificado<Celda> actual = obtenerMinimoDeAbiertos();
                abiertos.eliminar(actual);
                cerrados.agregar(actual.obtenerVertice());
                nodosExpandidos++;

                if (actual.obtenerVertice().equals(fin)) {
                    destino = actual;
                }
                else {
                    Map<Celda, Integer> vecinosMap = grafo.obtenerAdyacentes(actual.obtenerVertice());

                    for (Celda vecino : vecinosMap.keySet()) {

                        if (!estaEnCerrados(vecino)) {
                            int costo = vecinosMap.get(vecino);
                            int nuevaDist = actual.obtenerCostoDelCamino() + costo;

                            NodoUnificado<Celda> yaExiste = obtenerEnAbiertos(vecino);

                            if (yaExiste == null) {
                                abiertos.agregar(new NodoUnificado<Celda>(vecino, actual, nuevaDist, 0));
                            }
                            else if (nuevaDist < yaExiste.obtenerCostoDelCamino()) {
                                abiertos.eliminar(yaExiste);

                                NodoUnificado<Celda> nuevoNodo = new NodoUnificado<Celda>(vecino, actual, nuevaDist, 0);

                                abiertos.agregar(nuevoNodo);
                            }
                        }
                    }
                }
            }

        Resultado resultado = reconstruirResultado(destino, nodosExpandidos);

        long finDelTiempo = System.currentTimeMillis();
        resultado.cambiarTiempoMS(finDelTiempo - inicioDelTiempo);

        return resultado;
    }

    private NodoUnificado<Celda> obtenerMinimoDeAbiertos() {
        NodoUnificado<Celda> minimo = null;
        Iterador<NodoUnificado<Celda>> iterador = abiertos.iterar();

        if (iterador.haySiguiente()) {
            iterador.siguiente();
            minimo = iterador.dato();
        }

        return minimo;
    }

    private boolean estaEnCerrados(Celda celda) {
        return cerrados.contiene(celda);
    }

    private NodoUnificado<Celda> obtenerEnAbiertos(Celda celda) {
        NodoUnificado<Celda> encontrado = null;

        Iterador<NodoUnificado<Celda>> iterador = abiertos.iterar();

        while (iterador.haySiguiente() && encontrado == null) {
            iterador.siguiente();
            NodoUnificado<Celda> nodo = iterador.dato();

            if (nodo.obtenerVertice().equals(celda)) {
                encontrado = nodo;
            }
        }

        return encontrado;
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
