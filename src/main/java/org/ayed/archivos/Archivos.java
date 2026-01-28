package org.ayed.archivos;

import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.gta.Garaje;
import org.ayed.gta.Auto;
import org.ayed.gta.Moto;
import org.ayed.gta.Exotico;
import org.ayed.gta.Jugador;
import org.ayed.mision.Mapa;
import org.ayed.tda.lista.Lista;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Archivos
{
    /**
     * Carga los vehículos del concesionario desde el archivo CSV
     * Formato CSV: nombre,capacidadGasolina,velocidadMaxima,tipo,precio
     * @param vehiculos Lista donde se cargarán los vehículos
     */
    public void cargarConcecionario(Lista<Vehiculo> vehiculos, String doc) {
        try {
            File archivo = new File("src/main/java/org/ayed/archivos/" + doc);
            Scanner lector = new Scanner(archivo);
            System.out.println("Intentando cargar CSV...");

            // Saltar la primera línea (encabezados)
            if (lector.hasNextLine()) {
                lector.nextLine();
            }

            String[] datos;
            String linea;

            while (lector.hasNextLine()) {
                linea = lector.nextLine();
                datos = linea.split(",");

                // Formato CSV: nombre,capacidadGasolina,velocidadMaxima,tipo,precio
                if (datos.length >= 5) {
                    try {
                        String nombre = datos[0].trim();
                        int capacidadGasolina = Integer.parseInt(datos[1].trim());
                        int velocidadMaxima = Integer.parseInt(datos[2].trim());
                        TipoVehiculo tipo = TipoVehiculo.valueOf(datos[3].trim().toUpperCase());
                        int precio = Integer.parseInt(datos[4].trim());

                        Vehiculo vehiculo = new Vehiculo(nombre, tipo, precio, capacidadGasolina, velocidadMaxima);
                        vehiculos.agregar(vehiculo);

                    } catch (NumberFormatException e) {
                        System.out.println("Error al parsear números en la línea: " + linea);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al crear vehículo: " + e.getMessage());
                    }
                }
            }

            lector.close();
            System.out.println("Se cargaron " + vehiculos.tamanio() + " vehículos al concesionario.");

        } catch (FileNotFoundException error) {
            System.out.println("El archivo Concesionario.csv no existe");
            System.out.println("Ruta esperada: src/main/java/org/ayed/archivos/Concecionario.csv");
        }
    }

    /**
     * Carga una partida desde un archivo CSV (ej: Nacho_partida.csv) y pobla el garaje.
     * Formato esperado en la sección GARAJE:
     * Capacidad,<n>
     * Vehiculos,<m>
     * <nombre>,<precio>,<TIPO>,<ruedas>,<capacidadGasolina>
     *
     * También lee la sección JUGADOR (nombre y dinero) y devuelve un objeto Jugador.
     */
    public Jugador cargarPartida(String rutaArchivo, Garaje garaje) {
        try {
            File archivo = new File(rutaArchivo);
            Scanner lector = new Scanner(archivo);
            List<String> jugadorLines = new ArrayList<>();
            List<String> garajeLines = new ArrayList<>();
            List<String> zonaLines = new ArrayList<>();

            String current = null;
            while (lector.hasNextLine()) {
                String raw = lector.nextLine();
                if (raw == null) continue;
                String l = raw.trim();
                if (l.isEmpty()) continue;
                if (l.equalsIgnoreCase("JUGADOR") || l.equalsIgnoreCase("GARAJE") || l.equalsIgnoreCase("ZONA_ESPERA")) {
                    current = l.toUpperCase();
                    continue;
                }

                if (current == null) continue;
                switch (current) {
                    case "JUGADOR":
                        jugadorLines.add(l);
                        break;
                    case "GARAJE":
                        garajeLines.add(l);
                        break;
                    case "ZONA_ESPERA":
                        zonaLines.add(l);
                        break;
                }
            }

            lector.close();

            // Procesar JUGADOR
            Jugador jugador = null;
            if (!jugadorLines.isEmpty()) {
                String nombre = jugadorLines.size() > 0 ? jugadorLines.get(0) : "Jugador";
                double dinero = 0.0;
                int creditos = 0;
                if (jugadorLines.size() > 1) {
                    try { dinero = Double.parseDouble(jugadorLines.get(1)); } catch (NumberFormatException ignored) {}
                }
                if (jugadorLines.size() > 2) {
                    try { creditos = Integer.parseInt(jugadorLines.get(2)); } catch (NumberFormatException ignored) {}
                }
                jugador = new Jugador(nombre, dinero, creditos);
            }

            // Procesar GARAJE: obtener capacidad y lista de vehiculos
            int capacidad = -1;
            List<String> vehiculosGaraje = new ArrayList<>();
            for (String gline : garajeLines) {
                if (gline.startsWith("Capacidad")) {
                    String[] p = gline.split(",");
                    if (p.length > 1) {
                        try { capacidad = Integer.parseInt(p[1]); } catch (NumberFormatException ignored) {}
                    }
                } else if (gline.startsWith("Vehiculos")) {
                    // skip count line; actual vehicle entries may follow in garajeLines or in zonaLines
                    continue;
                } else {
                    // posible linea de vehiculo
                    if (gline.contains(",")) vehiculosGaraje.add(gline);
                }
            }

            if (capacidad > -1) garaje.setCapacidadMaxima(capacidad);

            // Agregar vehiculos de garaje primero
            for (String vline : vehiculosGaraje) {
                String[] datos = vline.split(",");
                if (datos.length < 5) continue;
                String nombre = datos[0];
                int precio = 0; try { precio = Integer.parseInt(datos[1]); } catch (NumberFormatException ignored) {}
                TipoVehiculo tipo = null; try { tipo = TipoVehiculo.valueOf(datos[2].toUpperCase()); } catch (Exception ignored) {}
                int ruedas = 4; try { ruedas = Integer.parseInt(datos[3]); } catch (NumberFormatException ignored) {}
                int capacidadGasolina = 0; try { capacidadGasolina = Integer.parseInt(datos[4]); } catch (NumberFormatException ignored) {}

                Vehiculo v = null;
                if (tipo != null) {
                    switch (tipo) {
                        case AUTO: v = new Auto(nombre, precio, capacidadGasolina, 180); break;
                        case MOTO: v = new Moto(nombre, precio, capacidadGasolina, 120); break;
                        case EXOTICO: v = new Exotico(nombre, precio, capacidadGasolina, 200, ruedas); break;
                    }
                }
                if (v != null) {
                    try { garaje.agregarVehiculo(v); } catch (Exception e) { System.out.println("No se pudo agregar vehiculo: " + e.getMessage()); }
                }
            }

            // Procesar ZONA_ESPERA: si hay lineas de vehiculo, agregarlas; si es un numero, ignorar
            List<String> vehiculosZona = new ArrayList<>();
            for (String zline : zonaLines) {
                if (zline.matches("^\\d+$")) continue;
                if (zline.contains(",")) vehiculosZona.add(zline);
            }

            // Agregar vehiculos de zona: llamar a agregarVehiculo hará que, si el garaje está lleno, los coloque en la cola
            for (String vline : vehiculosZona) {
                String[] datos = vline.split(",");
                if (datos.length < 5) continue;
                String nombre = datos[0];
                int precio = 0; try { precio = Integer.parseInt(datos[1]); } catch (NumberFormatException ignored) {}
                TipoVehiculo tipo = null; try { tipo = TipoVehiculo.valueOf(datos[2].toUpperCase()); } catch (Exception ignored) {}
                int ruedas = 4; try { ruedas = Integer.parseInt(datos[3]); } catch (NumberFormatException ignored) {}
                int capacidadGasolina = 0; try { capacidadGasolina = Integer.parseInt(datos[4]); } catch (NumberFormatException ignored) {}

                Vehiculo v = null;
                if (tipo != null) {
                    switch (tipo) {
                        case AUTO: v = new Auto(nombre, precio, capacidadGasolina, 180); break;
                        case MOTO: v = new Moto(nombre, precio, capacidadGasolina, 120); break;
                        case EXOTICO: v = new Exotico(nombre, precio, capacidadGasolina, 200, ruedas); break;
                    }
                }
                if (v != null) {
                    try { garaje.agregarVehiculo(v); } catch (Exception e) { System.out.println("No se pudo agregar vehiculo a zona: " + e.getMessage()); }
                }
            }

            // Si jugador fue nulo, devolver null para mantener comportamiento previo
            return jugador;
        } catch (FileNotFoundException error) {
            System.out.println("El archivo no existe: " + rutaArchivo);
            return null;
        }
    }

    public void cargarmapa(Mapa mapa) {
        try {
            File archivo = new File("src/main/java/org/ayed/archivos/Mapa.csv");
            Scanner lector = new Scanner(archivo);
            String[] datos;
            String linea;
            char[][] mapaoriginal =  new char[21][42];
            char[][] mapamodificaciones = new char[21][42];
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