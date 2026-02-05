package org.ayed.informeComplejidad.algoritmoAEstrella;

import java.util.Map;

import org.ayed.informeComplejidad.Celda;
import org.ayed.informeComplejidad.ComparadorNodoUnificado;
import org.ayed.informeComplejidad.CriterioComparacion;
import org.ayed.informeComplejidad.NodoUnificado;
import org.ayed.informeComplejidad.Resultado;
import org.ayed.tda.colaPrioridad.ColaPrioridad;
import org.ayed.tda.conjunto.Conjunto;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;
import org.ayed.informeComplejidad.MapaCostos;

public class AlgoritmoA implements AlgoritmoAEstrellaInterfaz {
    private ColaPrioridad<NodoUnificado<Celda>> abiertos;
    private Conjunto<Celda> cerrados;
    private MapaCostos<Celda, Integer> costos;

    public AlgoritmoA(int capacidad) {
        ComparadorNodoUnificado<Celda> comparador = new ComparadorNodoUnificado<>(CriterioComparacion.AESTRELLA);

        this.abiertos = new ColaPrioridad<>(comparador);
        this.cerrados = Conjunto.crearConFactor(capacidad);
        this.costos = new MapaCostos<>();
    }

    @Override
    public Resultado correrResultado(Grafo<Celda> grafo, Celda inicio, Celda fin) {
        long inicioDelTiempo = System.currentTimeMillis();

        NodoUnificado<Celda> nodoInicial = new NodoUnificado<Celda>(inicio, null, 0, heuristica(inicio, fin));

        abiertos.agregar(nodoInicial);
        costos.agregar(inicio, 0);

        int nodosExpandidos = 0;
        NodoUnificado<Celda> destino = null;

        while (!abiertos.vacio() && destino == null) {
            NodoUnificado<Celda> actual = abiertos.eliminar();

            if (!cerrados.contiene(actual.obtenerVertice())) {
                cerrados.agregar(actual.obtenerVertice());
                nodosExpandidos++;

                if (actual.obtenerVertice().equals(fin)) {
                    destino = actual;
                } else {
                    Map<Celda, Integer> vecinosMap = grafo.obtenerAdyacentes(actual.obtenerVertice());

                    for (Celda vecino : vecinosMap.keySet()) {
                        int costoArista = vecinosMap.get(vecino);
                        int nuevoCosto = actual.obtenerCostoDelCamino() + costoArista;

                        if (!costos.contiene(vecino) || nuevoCosto < costos.obtener(vecino)) {
                            NodoUnificado<Celda> vecinoNodo = new NodoUnificado<>(vecino, actual, nuevoCosto,
                                    heuristica(vecino, fin));
                            abiertos.agregar(vecinoNodo);
                            costos.agregar(vecino, nuevoCosto);
                        }
                    }
                }
            }
        }
        Resultado resultado = reconstruirResultado(destino, nodosExpandidos);
        long finDelTiempo = System.currentTimeMillis();
        resultado.cambiarTiempoMS(finDelTiempo-inicioDelTiempo);

        return resultado;
    }

    public int heuristica(Celda primerCelda, Celda segundaCelda) {
        return Math.abs(primerCelda.obtenerFila() - segundaCelda.obtenerFila()) + Math.abs(primerCelda.obtenerColumna() - segundaCelda.obtenerColumna());
    }

    public boolean estaEnCerrados(Celda celda) {
        return cerrados.contiene(celda);
    }

    public Resultado reconstruirResultado(NodoUnificado<Celda> fin, int nodosExpandidos) {
        Lista<Celda> camino = new Lista<>();
        int costoTotal = 0;
        long tiempoMilisegundos = 0;
        boolean existeCamino = false;

        if (fin != null) {
            NodoUnificado<Celda> actual = fin;

            while (actual != null) {
                camino.agregar(actual.obtenerVertice(), 0);
                actual = actual.obtenerPadre();
            }

            costoTotal = fin.obtenerCostoDelCamino();
            existeCamino = true;
        }

        return new Resultado(camino, nodosExpandidos, costoTotal, tiempoMilisegundos, existeCamino);
    }
}
