package org.ayed.archivos;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.mision.Mapa;
import org.ayed.tda.lista.Lista;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Archivos
{
    public void cargarConcecionario(Lista<Vehiculo> vehiculos) {
        try {
            File archivo = new File("src\\main\\java\\org\\ayed\\archivos\\Concesionario.csv");
            Scanner lector = new Scanner(archivo);
            String[] datos;
            String linea;
            int precio;
            while (lector.hasNextLine()) {
                linea = lector.nextLine();
                datos = linea.split(",");
                if (datos[2].equals("auto")) precio = 10000;
                else precio = 5000;
                Vehiculo vehiculo = new Vehiculo(datos[0], TipoVehiculo.valueOf((datos[3]).toUpperCase()), precio, Integer.parseInt(datos[1]), Integer.parseInt(datos[2]) );
                vehiculos.agregar(vehiculo);
            }
            lector.close();
        } catch (FileNotFoundException error) {
            System.out.println("El archivo no existe");
        }
    }
    public void cargarmapa(Mapa mapa) {
        try {
            File archivo = new File("src\\main\\java\\org\\ayed\\archivos\\Mapa.csv");
            Scanner lector = new Scanner(archivo);
            String[] datos;
            String linea;
            char[][] mapaoriginal =  new char[11][21];
            char[][] mapamodificaciones = new char[11][21];
            int i = 0;
            while (lector.hasNextLine()) {
                linea = lector.nextLine();
                datos = linea.split(",");
                char[] fila = parseCharVector(datos);
                mapaoriginal[i] = fila;
                mapamodificaciones[i] = fila.clone();
                i++;
            }
            mapa.cargarMapa(mapamodificaciones);
            mapa.cargarMapaOriginal(mapaoriginal);
            lector.close();
        } catch (FileNotFoundException error) {
            System.out.println("El archivo no existe");
        }
    }
    public char[] parseCharVector(String[] datos){
        char [] fila = new char[datos.length];
        for (int i = 0; i < datos.length; i++){
            fila[i] = datos[i].charAt(0);
        }
        return fila;
    }
}
