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

    public Concesionario()
    {
        Archivos archivos = new Archivos();
        this.dinero = 0;
        vehiculos = new Lista<>();
        archivos.cargarConcecionario(vehiculos, "Concecionario.csv");
    }

    /**
     * ciclo principal pide al usuario un auto
     * y busca las coincidencias
     * si no hay coincidencias devuelve null
     * @param sc
     * @return compra, compra = null si no se encontraron autos
     */
    public org.ayed.gta.Vehiculo cicloPrincipal(Scanner sc)
    {
        boolean fin = false;
        Vector<org.ayed.gta.Vehiculo> opciones = menuConcesionarioPrincipal(sc);
        org.ayed.gta.Vehiculo compra = null;
        if (opciones.vacio()) {
            System.out.println("No se encontraron vehiculos");
            fin = true;
        }
        while (!fin) {
            compra = menuConcesionarioCompra(sc, opciones);
            if (compra == null)
            {
                System.out.println("Seleccione una opcion valida");
            }
            else {
                fin = true;
            }
        }
        return compra;
    }

    /**
     * Pide al usuario un auto que quiera comprar
     * @param sc
     * @return opciones
     */
    public Vector<org.ayed.gta.Vehiculo> menuConcesionarioPrincipal(Scanner sc)
    {
        System.out.println("Que auto quiere comprar? Escriba nombre o marca:");
        String auto = sc.nextLine();
        Vector<org.ayed.gta.Vehiculo> opciones = new Vector<>();
        buscarVehiculos(auto.toLowerCase(), opciones);
        return opciones;
    }

    /**
     * Si hay opciones que coinciden las muestra
     * Y pide al usuario que seleccione una
     * @param sc
     * @param opciones
     * @return auto comprado
     */
    public org.ayed.gta.Vehiculo menuConcesionarioCompra(Scanner sc, Vector<org.ayed.gta.Vehiculo> opciones) {
        System.out.println("Nuestros autos que coinciden son:");
        mostrarOpciones(opciones);
        org.ayed.gta.Vehiculo compra;
        System.out.println("Cual auto desea comprar?");
        int opcion = sc.nextInt();
        if (opcion - 1 < 0 || opcion - 1 >= opciones.tamanio()) compra = null;
        else compra = opciones.dato(opcion - 1);
        return compra;
    }

    /**
     * Muestra al usuario los autos disponibles
     * @param opciones
     */
    public void mostrarOpciones(Vector<org.ayed.gta.Vehiculo> opciones)
    {
        String nombre;
        int precio;
        TipoVehiculo tipo;
        int velocidad;

        for(int i = 0; i < opciones.tamanio(); i++)
        {
            org.ayed.gta.Vehiculo v = opciones.dato(i);
            nombre = v.obtenerNombre();
            precio = v.obtenerPrecio();
            tipo = v.obtenerTipoVehiculo();
            velocidad = v.obtenerVelocidad();

            System.out.println((i + 1) + ". " + nombre +
                    " | Tipo: " + tipo +
                    " | Precio: $" + precio +
                    " | Velocidad Max: " + velocidad + " km/h");
        }
    }

    /**
     * Busca en los autos disponibles todas las coincidencias
     * con el ingreso del usuario
     * @param auto
     * @param opciones
     */
    public void buscarVehiculos(String auto, Vector<org.ayed.gta.Vehiculo> opciones)
    {
        org.ayed.gta.Vehiculo vehiculo;
        String nombre;
        boolean posVehiculo;
        char letra1;
        char letra2;

        for(int i = 0; i < vehiculos.tamanio(); i++)
        {
            vehiculo = vehiculos.dato(i);
            nombre = vehiculo.obtenerNombre().toLowerCase();
            posVehiculo = true;

            for(int j = 0; j < nombre.length() && j < auto.length() && posVehiculo; j++)
            {
                letra1 = nombre.charAt(j);
                letra2 = auto.charAt(j);
                if(letra1 != letra2)
                {
                    posVehiculo = false;
                }
            }

            if(posVehiculo) opciones.agregar(vehiculo);
        }
    }

    /**
     * Muestra todos los vehículos disponibles en el concesionario
     */
    public void mostrarInventarioCompleto()
    {
        System.out.println("\n=== INVENTARIO COMPLETO DEL CONCESIONARIO ===");
        System.out.println("Total de vehículos: " + vehiculos.tamanio());
        System.out.println("==============================================\n");

        for(int i = 0; i < vehiculos.tamanio(); i++)
        {
            Vehiculo v = vehiculos.dato(i);
            System.out.println((i + 1) + ". " + v.obtenerNombre() +
                    " | Tipo: " + v.obtenerTipoVehiculo() +
                    " | Precio: $" + v.obtenerPrecio() +
                    " | Velocidad: " + v.obtenerVelocidad() + " km/h");
        }
        System.out.println();
    }

    /**
     * Obtiene el total de vehículos en el concesionario
     * @return cantidad de vehículos
     */
    public int getCantidadVehiculos()
    {
        return vehiculos.tamanio();
    }
}