package org.ayed.gta;

public abstract class Vehiculo {

    private String nombre;
    private int precio;
    private TipoVehiculo tipo;
    private int capacidadGasolina;
    private int gasolinaActual;
    private double kilometraje;
    private int velocidadMaxima;


    /**
     * Constructor de la clase Vehiculo base.
     *
     * @param nombre El nombre del vehículo
     * @param tipo El tipo de vehículo (enum TipoVehiculo)
     * @param precio El precio del vehículo
     * @param capacidadGasolina La capacidad máxima de gasolina del vehículo en litros
     * @param velocidadMaxima La velocidad máxima del vehículo en km/h
     */
    public Vehiculo(String nombre, TipoVehiculo tipo, int precio, int capacidadGasolina, int velocidadMaxima) {
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
        this.capacidadGasolina = capacidadGasolina;
        this.gasolinaActual = 0;
        this.kilometraje = 0.0;
        this.velocidadMaxima = velocidadMaxima;
    }


    /**
     * Obtiene el nombre del vehículo.
     *
     * @return El nombre del vehículo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio del vehículo.
     *
     * @return El precio del vehículo
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Obtiene la capacidad de gasolina del vehículo.
     *
     * @return la capacidad de la gasolina del vehículo
     */
    public int getCapacidadGasolina() {
        return capacidadGasolina;
    }

    /**
     * Obtiene el tipo del vehículo.
     *
     * @return El tipo del vehículo
     */
    public TipoVehiculo getTipo() {
        return tipo;
    }

    /**
     * Obtiene la gasolina actual en el tanque.
     *
     * @return La cantidad de gasolina actual en litros
     */
    public int getGasolinaActual() {
        return gasolinaActual;
    }

    /**
     * Obtiene el kilometraje del vehículo.
     *
     * @return El kilometraje acumulado del vehículo
     */
    public double getKilometraje() {
        return kilometraje;
    }

    /**
     * Obtiene la velocidad máxima del vehículo.
     *
     * @return La velocidad máxima en km/h
     */
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }



    /**
     * Establece el kilometraje del vehículo.
     *
     * @param kilometraje El nuevo kilometraje del vehículo
     */
    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }


    /**
     * Carga una cantidad específica de gasolina en el tanque.
     * Cada litro cuesta $1.
     *
     * @param cantidad La cantidad de litros a cargar
     * @return El costo total de la carga
     * @throws ExcepcionVehiculo Si la cantidad es negativa o excede la capacidad
     */
    public int cargarGasolina(int cantidad) {
        if (cantidad < 0) {
            throw new ExcepcionVehiculo("La cantidad debe ser positiva");
        }
        if (gasolinaActual + cantidad > capacidadGasolina) {
            throw new ExcepcionVehiculo("El tanque esta lleno");
        }
        gasolinaActual += cantidad;
        return cantidad; // Cada litro cuesta $1
    }

    /**
     * Carga el tanque hasta su capacidad máxima.
     *
     * @return El costo total de la carga
     */
    public int cargarTanqueLleno() {
        int cantidadACagar = capacidadGasolina - gasolinaActual;
        gasolinaActual = capacidadGasolina;
        return cantidadACagar; // Cada litro cuesta $1
    }

    /**
     * Calcula el costo de mantenimiento diario del vehículo.
     * Este metodo debe ser implementado por cada subclase según sus características.
     *
     * @return El costo diario de mantenimiento
     */
    public abstract int getCostoDiario();
}