package org.ayed.archivos;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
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
                Vehiculo vehiculo = new Vehiculo(datos[0], TipoVehiculo.valueOf((datos[2]).toUpperCase()), precio, Integer.parseInt(datos[1]) );
                vehiculos.agregar(vehiculo);
            }
            lector.close();
        } catch (FileNotFoundException error) {
            System.out.println("El archivo no existe");
        }
    }
}
