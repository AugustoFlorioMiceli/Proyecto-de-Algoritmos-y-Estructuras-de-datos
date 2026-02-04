package org.ayed.gta;

import org.ayed.archivos.Archivos;
import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.tda.diccionario.Diccionario;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import java.util.Scanner;


public class Concesionario
{
    int dinero;
    Lista<org.ayed.gta.Vehiculo> vehiculos;

    /**
     * Constructor de Concesionario
     */
    public Concesionario()
    {
        Archivos archivos = new Archivos();
        this.dinero = 0;
        vehiculos = new Lista<>();
        archivos.cargarConcecionario(vehiculos, "Concecionario.csv");
    }

    /**
     * Busca en los autos disponibles todas las coincidencias
     * con el ingreso del usuario
     * <p><b> Post: a opciones se le agregan todas las coincidencias
     * @param auto
     * @param opciones
     */
    public void buscarVehiculos(String auto, Vector<org.ayed.gta.Vehiculo> opciones) {
        org.ayed.gta.Vehiculo vehiculo;
        String nombre;
        boolean posVehiculo;
        char letra1;
        char letra2;

        for (int i = 0; i < vehiculos.tamanio(); i++) {
            vehiculo = vehiculos.dato(i);
            nombre = vehiculo.obtenerNombre().toLowerCase();
            posVehiculo = true;

            for (int j = 0; j < nombre.length() && j < auto.length() && posVehiculo; j++) {
                letra1 = nombre.charAt(j);
                letra2 = auto.charAt(j);
                if (letra1 != letra2) {
                    posVehiculo = false;
                }
            }

            if (posVehiculo) opciones.agregar(vehiculo);
        }
    }
}
