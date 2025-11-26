package org.ayed.gta;

import org.ayed.archivos.Archivos;
import org.ayed.tda.diccionario.Diccionario;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import java.util.Scanner;


public class Concesionario
{
    int dinero;
    Lista<Vehiculo> vehiculos;

    public  Concesionario()
    {
        Archivos archivos = new Archivos();
        this.dinero = 0;
        vehiculos = new Lista<>();
        archivos.cargarConcecionario(vehiculos);

    }

    /**
     * ciclo principal pide al usuario un auto
     * y busca las coincidencias
     * si no ahi coicidencias devuelve null
     * @param sc
     * @return compra, compra = null si no se encontraron autos
     */
    public Vehiculo cicloPrincipal(Scanner sc)
    {
        boolean fin = false;
        Vector<Vehiculo> opciones = menuConcesionarioPrincipal(sc);
        Vehiculo compra = null;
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
    public Vector<Vehiculo> menuConcesionarioPrincipal(Scanner sc)
    {
        System.out.println("que auto quiere comprar, escriba nombre o marca:");
        String auto = sc.nextLine();
        Vector<Vehiculo> opciones = new Vector<>();
        buscarVehiculos(auto.toLowerCase(), opciones);
        return opciones;
    }

    /**
     * Si ahi opciones que coinciden las muestra
     * Y pide añ usurio que sellecione una
     * @param sc
     * @param opciones
     * @return auto comprado
     */
    public Vehiculo menuConcesionarioCompra(Scanner sc, Vector<Vehiculo> opciones) {
        System.out.println("nuestros autos que coinciden son:");
        motrarOpciones(opciones);
        Vehiculo compra;
        System.out.println("cual auto desea comprar:");
        int opcion = sc.nextInt();
        if (opcion - 1 < 0 || opcion - 1 >= opciones.tamanio()) compra = null;
        else compra = opciones.dato(opcion - 1);
        return compra;
    }

    /**
     * Muestra al usuario los autos disponibles
     * @param opciones
     */
    public void motrarOpciones(Vector<Vehiculo> opciones)
    {
        String nombre;
        int precio;
        for(int i = 0; i < opciones.tamanio();i++)
        {
            precio = opciones.dato(i).obtenerPrecio();
            nombre = opciones.dato(i).obtenerNombre();
            System.out.println((i + 1) + "." + nombre + " precio: " + precio);
        }
    }

    /**
     * Busca en los autos disponibles todas las coicidencias
     * con el ingreso del usuario
     * @param auto
     * @param opciones
     */
    public void buscarVehiculos(String auto, Vector<Vehiculo> opciones)
    {
        Vehiculo vehiculo;
        String nombre;
        boolean posvehiculo;
        char letra1;
        char letra2;
        for(int i = 0; i < vehiculos.tamanio(); i++)
        {
            vehiculo = vehiculos.dato(i);
            nombre = vehiculo.obtenerNombre().toLowerCase();
            posvehiculo = true;
            for(int j = 0; j< nombre.length()&&j<auto.length()&&posvehiculo;j++)
            {
                letra1 = nombre.charAt(j);
                letra2 = auto.charAt(j);
                if(letra1!=letra2)
                {
                    posvehiculo = false;
                }
            }
            if(posvehiculo) opciones.agregar(vehiculo);
        }
    }
}
