package org.ayed;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Concesionario;
import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.mision.Juego;
import org.ayed.mision.MenuMision;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MenuMision menu = new MenuMision();
        Vehiculo vehiculo = new Vehiculo("yamaha", TipoVehiculo.AUTO, 5000,400,70 );
        vehiculo.modificarGasolinaActual(50);
        Juego juego = new Juego(100, vehiculo);
        menu.cicloPrincipal(juego, sc);
        Archivos archivos = new Archivos();
    }
}
