package org.ayed;

import org.ayed.archivos.Archivos;
import org.ayed.gta.Concesionario;
import org.ayed.gta.Garaje;
import org.ayed.gta.Jugador;
import org.ayed.gta.MenuGUI;
import org.ayed.mision.Bonus;
import org.ayed.tda.lista.Lista;
import org.ayed.mision.Mision;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Archivos archivos = new Archivos();

        Garaje garaje = new Garaje();
        // Intentar cargar partida desde CSV del jugador (ej: Nacho_partida.csv)
        String archivoPartida = "PartidaGuardada.csv";
        Jugador jugador = archivos.cargarPartida(archivoPartida, garaje);

        // Si no se pudo cargar la partida, crear jugador por defecto
        if (jugador == null) {
            jugador = new Jugador("Jugador Nuevo", 100000.0, 100);
        }

        Bonus bonus = new Bonus();
        Concesionario concesionario = new Concesionario();
        Lista<Mision> misiones = new Lista<>();

        MenuGUI menu = new MenuGUI(jugador, garaje, concesionario, misiones, bonus);
        menu.setVisible(true);
    }
}
