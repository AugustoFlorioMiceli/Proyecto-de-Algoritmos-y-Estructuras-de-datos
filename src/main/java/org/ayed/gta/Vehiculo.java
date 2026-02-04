package org.ayed.gta;

public class Vehiculo {

    private final int COSTO_RUEDA_AUTO = 50;
    private final int CANTIDAD_RUEDAS_AUTO = 4;
    private final int COSTO_RUEDA_MOTO = 30;
    private final int CANTIDAD_RUEDAS_MOTO = 2;
    private final int COSTO_LITRO = 1;

    public String nombre;
    public org.ayed.gta.TipoVehiculo tipo;
    public int precio;
    public int capacidadGasolina;
    private int gasolinaActual;
    public double kilometraje;
    public int velocidadMaxima;
    public int cantidadRuedas;  // NUEVO ATRIBUTO


    /**
     * Contructor de copia
     * @param nombre
     * @param tipo
     * @param precio
     * @param capacidadGasolina
     * @param velocidadmaxima
     * @param cantidadRuedas
     */
    public Vehiculo(String nombre, org.ayed.gta.TipoVehiculo tipo, int precio, int capacidadGasolina, int velocidadmaxima, int cantidadRuedas) {

        if (precio <= 0)
            throw new IllegalArgumentException("precio invalido");
        if (capacidadGasolina <= 0)
            throw new IllegalArgumentException("capacidad invalida");
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.capacidadGasolina = capacidadGasolina;
        this.gasolinaActual = 0;
        this.kilometraje = 0.0;
        this.velocidadMaxima = velocidadmaxima;
        this.cantidadRuedas = cantidadRuedas;  // INICIALIZAR
    }

    /**
     * Calcula el precio de mantenimiento
     * del vehículo
     * 
     * @return mantenimiento
     */
    public int calcularMantenimiento() {
        int mantenimiento = 0;
        int extraPorKilometrajeAuto = (int) (this.kilometraje / 1000) * 10;
        int extraPorKilometrajeMoto = (int) (this.kilometraje / 500) * 10;
        int extraPorExotico = 100;


        if (this.tipo == org.ayed.gta.TipoVehiculo.AUTO) {
            mantenimiento = COSTO_RUEDA_AUTO * CANTIDAD_RUEDAS_AUTO + COSTO_LITRO * this.capacidadGasolina + extraPorKilometrajeAuto;
        } else if (this.tipo == org.ayed.gta.TipoVehiculo.MOTO) {
            mantenimiento = COSTO_RUEDA_MOTO * CANTIDAD_RUEDAS_MOTO + COSTO_LITRO * this.capacidadGasolina + extraPorKilometrajeMoto;

        } else if (this.tipo == org.ayed.gta.TipoVehiculo.EXOTICO) {

            int ruedas = this.cantidadRuedas;
            int costoPorPaso = 10;
            int costoRuedas = costoPorPaso * (ruedas * (ruedas + 1) / 2);
            mantenimiento = costoRuedas + COSTO_LITRO * this.capacidadGasolina + extraPorExotico;

        }

        return mantenimiento;
    }

    /**
     * Muestra por pantalla todos los datos del vehiculo
     */
    public void mostrarVehiculo() {
        System.out.println(nombre + ";" + tipo + ";precio:" + precio + ";capacidad del tanque:" + capacidadGasolina);
        System.out.println("");
    }


    /**
     * aumenta los km del vehiculo
     * <b><p> pre: klimetraje esta inicializada
     * <b><p> Post: aumenta en i el kilometraje
     * @param i
     */
    public void aumentarkm(int i){this.kilometraje += i;}

    /**
     * Devuelve la gasolina actual
     * @return gasolina actual
     */
    public int obtenerGasolinaActual() { return this.gasolinaActual; }

    /**
     * Cambia la cantidad de la gasolina
     * @param gasolina
     */
    public void  modificarGasolinaActual( int gasolina) {gasolinaActual = gasolina;}

    /**
     * Devuelve la velocidad del vehículo
     * @return velocidad maxima
     */
    public int obtenerVelocidad() { return this.velocidadMaxima; }

    /**
     * devuelve el tipo nde vehiculo
     * @return tipo de vehiculo
     */
    public org.ayed.gta.TipoVehiculo obtenerTipoVehiculo() { return this.tipo; }

    /**
     * Devuelve el precio del vehiculo
     * @return el precio del vehículo
     */
    public int obtenerPrecio() {
        return this.precio;
    }

    /**
     * Devuelve el nombre del vehículo
     * @return nombre del vehículo
     */
    public String obtenerNombre() {
        return this.nombre;
    }

    /**
     * Carga el tanque al maximo
     * @return la cantidad a pagar por cargar el tanque
     */
    public int cargarTanqueLleno() {
        int litrosFaltantes = Math.max(0, this.capacidadGasolina - this.gasolinaActual);
        this.gasolinaActual = this.capacidadGasolina;
        return litrosFaltantes * COSTO_LITRO;
    }

    /**
     * Carga una cantidad específica de gasolina
     * @param nuevaGasolina
     */
    public void cargarGasolinaEspecifica(int nuevaGasolina) {
        // Nos aseguramos que no supere el máximo ni sea negativo
        if (nuevaGasolina > this.capacidadGasolina) {
            this.gasolinaActual = this.capacidadGasolina;
        } else if (nuevaGasolina < 0) {
            this.gasolinaActual = 0;
        } else {
            this.gasolinaActual = nuevaGasolina;
        }
    }

    /**
     * Devuelve la capacidad de gasolina
     * @return capacidad de gasolina(string)
     */
    public String obtenerCapacidadGasolina() {
        return Integer.toString(this.capacidadGasolina);
    }

    /**
     * Devuelve la capacidad de gasolina
     * @return capacidad de gasolina(int)
     */
    public int obtenerGasolinaMaxima() {
        return this.capacidadGasolina;
    }

    /**
     * Devuelve la velocidad maxima del vehiculo
     * @return velocidad maxima
     */
    public String obtenerVelocidadMaxima() {
        return Integer.toString(this.velocidadMaxima);
    }

    /**
     * Devuelve los km del vehiculo
     * @return km del vehiculo (String)
     */
    public String obtenerKilometraje() {
        return Double.toString(this.kilometraje);
    }

    /**
     * Devuelve los km del vehiculo
     * @return km del vehiculo (int)
     */
    public int obtenerKilometrajeInt() {
        return (int) this.kilometraje;
    }

    /**
     * Devuelve la cantidad de ruedas
     * @return cant de ruedas(String)
     */
    public String obtenerCantidadRuedas() {
        return Integer.toString(this.cantidadRuedas);
    }
}