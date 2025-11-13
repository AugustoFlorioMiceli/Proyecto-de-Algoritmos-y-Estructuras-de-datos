package org.ayed;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Concesionario;
import org.ayed.gta.Vehiculo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Concesionario c1 = new Concesionario();
        Vehiculo compra = c1.cicloPrincipal(sc);
        System.out.println(compra.obtenerNombre());
    }
}
