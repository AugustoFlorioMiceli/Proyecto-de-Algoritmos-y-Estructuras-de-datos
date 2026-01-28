package org.ayed.mision;

import org.ayed.mision.Mapa;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

import java.util.Map;

public class Gps {
    public Lista<int[]> calcularGps(Grafo<String> grafo, String[] vertices, Mapa mapa)
    {
        int n = vertices.length;
        int[] pos = mapa.posiciones();
        int salida = obtenerIndice(vertices, pos[0], pos[1]);
        int destino = obtenerIndice(vertices, pos[2], pos[3]);
        int inf = Integer.MAX_VALUE;
        boolean[] visitados = new boolean[n];
        int[] distancia =  new int[n];
        int[] predecesores = new int[n];
        inicializarValores(distancia, predecesores, visitados);
        distancia[salida] = 0;
        for(int i = 0; i < n; i++)
        {
            int j = -1;
            int min = inf;
            for (int k = 0; k < n; k++) {
                if(!visitados[k] && distancia[k] < min){
                    min = distancia[k];
                    j = k;
                }
            }
            if(j == -1)break;
            if(distancia[j] == inf) break;
            visitados[j] = true;

            String vertice = vertices[j];
            Map<String, Integer> adyacentes = grafo.obtenerAdyacentes(vertice);
            for(Map.Entry<String, Integer> adyacente : adyacentes.entrySet()){
                String vertice_adyacente = adyacente.getKey();
                int peso = adyacente.getValue();
                int[] vector = parseVector(vertice_adyacente);
                int indice = obtenerIndice(vertices,vector[0], vector[1]);
                if (visitados[indice]) continue;
                if(distancia[j] + peso < distancia[indice]){
                    distancia[indice] = distancia[j] + peso;
                    predecesores[indice] = j;
                }
            }
        }
        Lista<int[]> camino = construirCamino(destino, predecesores, vertices);
        return camino;
    }
    public Lista<int[]>  construirCamino(int destino, int[] predecesores, String[] vertices){
        Lista<int[]> camino = new Lista<>();
        for(int i = destino; i >= 0; i = predecesores[i]){
            int[] vertice = parseVector(vertices[i]);
            int[] v = {vertice[0], vertice[1]};
            camino.agregar(v);
        }
        return camino;
    }
    public int[] parseVector(String vertice) {
        String[] datos = vertice.split(",");
        int fila = Integer.parseInt(datos[0]);
        int col = Integer.parseInt(datos[1]);
        int[] vector = {fila,col};
        return vector;
    }
    public void inicializarValores(int[] distancia, int[] predecesores, boolean[] visitados){
        int inf = Integer.MAX_VALUE;
        for(int i = 0; i < distancia.length; i++){
            distancia[i] = inf;
            predecesores[i] = -1;
            visitados[i] = false;
        }
    }
    public int obtenerIndice(String[] vertices, int f, int c) {
        int indice = -1;
        boolean fin = false;
        for (int i = 0; i < vertices.length && !fin; i++) {
            if (vertices[i] != null && vertices[i].equals(f + "," + c)) indice = i;
        }
        return indice;
    }
}
