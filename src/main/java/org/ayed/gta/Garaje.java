package org.ayed.gta;

import java.io.FileWriter;
import java.io.IOException;

import org.ayed.tda.vector.Vector;

public class Garaje {
    private final int COSTO_MEJORA = 50;
    private final int CREDITOS_INICIALES = 0;
    private final int CAPACIDAD_GARAJE_INICIAL = 5;
    private int creditos;
    private int capacidadGaraje;
    private Vector<Vehiculo> garaje = new Vector();

    public Garaje() {
        this.capacidadGaraje = CAPACIDAD_GARAJE_INICIAL;
        this.creditos = CREDITOS_INICIALES;
    }

    /**
     * agrega un vehiculo a garaje, si ahi espacio disponible
     * 
     * @param vehiculo
     */
    public void agregarVehiculo(Vehiculo vehiculo) {
        if (garaje.tamanio() == this.capacidadGaraje)
            throw new ExcepcionGaraje("garaje lleno");
        garaje.agregar(vehiculo);
    }

    /**
     * elimina un vehiculo segun nombre si existe
     * 
     * @param nombre
     */
    public void eliminarVehiculo(String nombre) {
        boolean eliminado = false;
        Vehiculo dato;
        int i = 0;
        while (!eliminado & i < garaje.tamanio()) {
            dato = garaje.dato(i);
            if (dato.obtenerNombre().equals(nombre)) {
                garaje.eliminar(i);
                eliminado = true;
            }
            i++;
        }
        if (!eliminado)
            throw new ExcepcionGaraje("el vehiculo no existe");
    }

    /**
     * agrega los creditos pasados por parameto
     * 
     * @param creditos
     */
    public void agregarCreditos(int creditos) {
        if (creditos < CREDITOS_INICIALES)
            throw new ExcepcionGaraje("ingrese una cantidad valida");
        this.creditos = this.creditos + creditos;
    }

    /**
     * mejora el garage mientras alla 50 creditos o mas
     * 
     */
    public void mejorarGaraje() {
        if (this.creditos < COSTO_MEJORA)
            throw new ExcepcionGaraje("creditos insuficientes");
        this.capacidadGaraje++;
        this.creditos -= COSTO_MEJORA;
    }

    /**
     * devuelve el valor total de todo el garage
     * 
     * @return valor total
     */
    public int obtenerValorTotal() {
        int valorTotal = 0;
        for (int i = 0; i < garaje.tamanio(); i++) {
            valorTotal += garaje.dato(i).obtenerPrecio();
        }
        return valorTotal;
    }

    /**
     * calcula el costo de mantenimiento del garage
     * 
     * @return costo de mantenimiento
     */
    public int obtenerCostoMantenimiento() {
        int mantenimiento = 0;
        for (int i = 0; i < garaje.tamanio(); i++) {
            mantenimiento += garaje.dato(i).calcularMantenimiento();

        }
        return mantenimiento;
    }

    /**
     * muestra por pantalla los vehiculos del garage y sus datos
     */
    public void mostrarVehiculos() {
        if (garaje.tamanio() <= 0)
            throw new ExcepcionGaraje("garage vacio");
        System.out.println("el garaje tiene:");
        System.out.println("");
        for (int i = 0; i < garaje.tamanio(); i++) {
            garaje.dato(i).mostrarVehiculo();
        }
    }

    /**
     * guarda la capacidad del garage
     * la cantidad de creditos
     * y los vehiculos
     * en partida.csv
     * 
     * @param partida
     */
    public void guardarGarage(FileWriter partida) {
        try {
            partida.write(this.capacidadGaraje + "," + this.creditos + "\n");
            guardarVehiculos(partida);
        } catch (IOException e) {
            System.out.println("a ocurrido un error");
        }
    }

    /**
     * guarda todos los vehiculos
     * 
     * @param partida
     */
    public void guardarVehiculos(FileWriter partida) {
        for (int i = 0; i < garaje.tamanio(); i++) {
            garaje.dato(i).guardarVehiculo(partida);
        }
    }

    /**
     * carga un garaje guardado
     * y sobreescribe los datos,
     * carga la nueva capacidad del garage
     */
    public void cargarGaraje(int num, int creditos) {
        this.garaje = new Vector();
        this.capacidadGaraje = num;
        this.creditos = creditos;
    }

    /**
     *  si esta lleno devuelve true
     *  si no false
     * @return booleano
     */
    public boolean garajeLleno()
    {
        return garaje.tamanio() == this.capacidadGaraje;
    }
    /**
     * @return cantidad de vehiculos guardados
     */
    public Vehiculo dato(int i) {
        return garaje.dato(i);
    }
}
