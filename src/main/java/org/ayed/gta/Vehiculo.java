package org.ayed.gta;

import java.io.FileWriter;
import java.io.IOException;

public class Vehiculo {
    private final int COSTO_RUEDA_AUTO = 50;
    private final int CANTIDAD_RUEDAS_AUTO = 4;
    private final int COSTO_RUEDA_MOTO = 30;
    private final int CANTIDAD_RUEDAS_MOTO = 2;
    private final int COSTO_LITRO = 1;
    public String nombre;
    public TipoVehiculo tipo;
    public int precio;
    public int capacidadGasolina;
    private int gasolinaactual;
    private double kilometraje;
    private int velocidadmaxima;

    public Vehiculo(String nombre, TipoVehiculo tipo, int precio, int capacidadGasolina, int velocidadmaxima) {
        if (precio <= 0)
            throw new IllegalArgumentException("precio invalido");
        if (capacidadGasolina <= 0)
            throw new IllegalArgumentException("capacidad invalida");
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.capacidadGasolina = capacidadGasolina;
        this.gasolinaactual = 0;
        this.kilometraje = 0.0;
        this.velocidadmaxima = velocidadmaxima;
    }

    /**
     * calcula el precio de mantenimiento
     * del vehiculo
     * 
     * @return mantenimiento
     */
    public int calcularMantenimiento() {
        int mantenimiento;
        if (this.tipo == TipoVehiculo.AUTO) {
            mantenimiento = COSTO_RUEDA_AUTO * CANTIDAD_RUEDAS_AUTO + COSTO_LITRO * this.capacidadGasolina;
        } else {
            mantenimiento = COSTO_RUEDA_MOTO * CANTIDAD_RUEDAS_MOTO + COSTO_LITRO * this.capacidadGasolina;
        }
        return mantenimiento;
    }

    /**
     * muestra por pantalla todos los datos del vehiculo
     */
    public void mostrarVehiculo() {
        System.out.println(nombre + ";" + tipo + ";precio:" + precio + ";capacidad del tanque:" + capacidadGasolina);
        System.out.println("");
    }

    /**
     * guarda en el archivo partida.csv el vehiculo
     * 
     * @param partida
     */
    public void guardarVehiculo(FileWriter partida) {
        try {
            int ruedas = 4;
            if (tipo == TipoVehiculo.MOTO) {
                ruedas = 2;
            }
            partida.write(nombre + "," + precio + "," + tipo + "," + ruedas + "," + capacidadGasolina + "\n");
        } catch (IOException e) {
            System.out.println("a ocurrido un eroor");
        }
    }
    public void aumentarkm(int i){this.kilometraje += i;}

    public int obtenerGasolinActual() { return this.gasolinaactual; }

    public void  modificarGasolinaActual( int gasolina) {gasolinaactual = gasolina;}

    public int obtenerVelocidad() { return this.velocidadmaxima; }

    public TipoVehiculo obtenerTipoVehiculo() { return this.tipo; }

    /**
     * @returnel precio del vehiculo
     */
    public int obtenerPrecio() {
        return this.precio;
    }

    /**
     * @return nombre del vehiculo
     */
    public String obtenerNombre() {
        return this.nombre;
    }
}
