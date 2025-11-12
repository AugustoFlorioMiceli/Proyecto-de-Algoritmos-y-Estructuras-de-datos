package org.ayed.gta;

import org.ayed.tda.vector.Vector;
import org.ayed.tda.lista.Cola;

public class Garaje {

    private Vector<Vehiculo> vehiculos;
    private Cola<Vehiculo> zonaEspera;
    private int cantidadOcupada;
    private int creditos;
    private int capacidadMaxima;

    /**
     * Constructor de Garaje. inicializa el vector y la cola, la capacidad ocupada y los creditos en 0 y
     * la capacidad maxima del garaje en 5.
     */

    public Garaje() {
        this.vehiculos = new Vector<>();
        this.zonaEspera = new Cola<>();
        this.cantidadOcupada = 0;
        this.creditos = 0;
        this.capacidadMaxima = 5;
    }

    /**
     * Siempre que haya espacio se agrega el vehiculo al garaje (vector)
     * de lo contrario va a la zona de espera (cola)
     *
     * @param vehiculo El vehículo a agregar al garaje
     * @throws ExcepcionGaraje Si el vehículo es null
     */
    public void agregarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new ExcepcionGaraje("El vehículo está vacío");
        }

        if (vehiculos.tamanio() < capacidadMaxima) {
            // Hay espacio disponible en el garaje
            vehiculos.agregar(vehiculo);
            cantidadOcupada++;
        } else {
            // Garaje lleno, agregar a zona de espera
            zonaEspera.agregar(vehiculo);
            System.out.println("El garaje está lleno. El vehículo '" + vehiculo.getNombre() + "' fue agregado a la zona de espera.");
        }
    }

    /**
     * Busca el vehículo por nombre y lo elimina si lo encuentra, actualizando la cantidad ocupada.
     * Después de eliminar, intenta mover vehículos de la zona de espera al garaje.
     *
     * @param nombre El nombre del vehículo a eliminar
     * @throws ExcepcionGaraje Si el nombre es null o si no existe un vehículo con ese nombre en el garaje
     */
    public void eliminarVehiculo(String nombre) {

        if (nombre == null) {
            throw new ExcepcionGaraje("El nombre está vacío");
        }

        boolean encontrado = false;
        int i = 0;

        while (i < vehiculos.tamanio() && !encontrado) {
            Vehiculo aux = vehiculos.dato(i);

            if (nombre.equals(aux.getNombre())) {
                vehiculos.eliminar(i);
                encontrado = true;
                cantidadOcupada--;
            } else {
                i++;
            }
        }

        if (!encontrado) {
            throw new ExcepcionGaraje("El vehículo con nombre: '" + nombre + "' no existe");
        }

        // Intentar mover vehículos de la zona de espera al garaje
        moverDeZonaEsperaAGaraje();
    }

    /**
     * Agrega créditos al garaje. Los créditos deben ser un valor positivo o cero.
     *
     * @param creditos La cantidad de créditos a agregar (debe ser >= 0)
     * @throws ExcepcionGaraje Si se intenta agregar una cantidad negativa de créditos
     */
    public void agregarCreditos(int creditos) {
        if (creditos < 0) {
            throw new ExcepcionGaraje("No puedes agregar créditos negativos");
        }
        this.creditos += creditos;
    }

    /**
     * Mejora el garaje incrementando su capacidad máxima en 1.
     * Cuesta 50 créditos. Después de mejorar, intenta mover vehículos de la zona de espera al garaje.
     *
     * @throws ExcepcionGaraje Si no hay suficientes créditos (mínimo 50)
     */
    public void mejorarGaraje() {
        if (creditos < 50) {
            throw new ExcepcionGaraje("No tienes los créditos suficientes (50)");
        }

        creditos -= 50;
        capacidadMaxima++;
        System.out.println("Garaje mejorado. Nueva capacidad: " + capacidadMaxima);

        // Intentar mover vehículos de la zona de espera al garaje
        moverDeZonaEsperaAGaraje();
    }

    /**
     * Mueve vehículos de la zona de espera al garaje mientras haya espacio disponible
     * y vehículos en espera. Los vehículos se mueven en el orden en que fueron agregados (FIFO).
     */
    private void moverDeZonaEsperaAGaraje() {
        while (vehiculos.tamanio() < capacidadMaxima && !zonaEspera.vacio()) {
            Vehiculo vehiculo = zonaEspera.eliminar();
            vehiculos.agregar(vehiculo);
            cantidadOcupada++;
            System.out.println("El vehículo '" + vehiculo.getNombre() + "' fue movido de la zona de espera al garaje.");
        }
    }

    /**
     * Calcula y retorna el valor total de todos los vehículos almacenados en el garaje.
     * Solo cuenta los vehículos en el garaje, no los de la zona de espera.
     * Suma los precios individuales de cada vehículo presente.
     *
     * @return El valor total de todos los vehículos en el garaje. Retorna 0 si el garaje está vacío.
     */
    public int obtenerValorTotal() {
        int total = 0;

        for (int i = 0; i < vehiculos.tamanio(); i++) {
            Vehiculo aux = vehiculos.dato(i);
            total += aux.getPrecio();
        }

        return total;
    }

    /**
     * Calcula y retorna el costo total de mantenimiento diario de todos los vehículos en el garaje.
     * Solo cuenta los vehículos en el garaje, no los de la zona de espera.
     * Suma los costos diarios individuales de cada vehículo presente.
     *
     * @return El costo total de mantenimiento diario de todos los vehículos. Retorna 0 si el garaje está vacío.
     */
    public int obtenerCostoMantenimiento() {
        int total = 0;

        for (int i = 0; i < vehiculos.tamanio(); i++) {
            Vehiculo aux = vehiculos.dato(i);
            total += aux.getCostoDiario();
        }

        return total;
    }

    /**
     * Carga de forma masiva todos los tanques de gasolina de todos los vehículos del garaje
     * hasta su capacidad máxima. Solo carga los vehículos que están en el garaje,
     * no los de la zona de espera. Cada litro cuesta $1.
     *
     * @return El costo total de la carga masiva de gasolina
     */
    public int cargarGasolinaMasiva() {
        int costoTotal = 0;

        for (int i = 0; i < vehiculos.tamanio(); i++) {
            Vehiculo aux = vehiculos.dato(i);
            costoTotal += aux.cargarTanqueLleno();
        }

        return costoTotal;
    }

    /**
     * Verifica si el garaje está vacío (sin vehículos).
     *
     * @return true si el garaje no contiene vehículos, false en caso contrario
     */
    public boolean vacio() {
        return vehiculos.vacio();
    }

    /**
     * Obtiene la cantidad actual de vehículos almacenados en el garaje.
     * No incluye los vehículos en la zona de espera.
     *
     * @return La cantidad de vehículos que ocupan actualmente el garaje
     */
    public int getCantidadOcupada() {
        return cantidadOcupada;
    }

    /**
     * Obtiene el vehículo ubicado en la posición especificada del garaje.
     *
     * @param indice La posición del vehículo en el garaje (basado en 0)
     * @return El vehículo ubicado en la posición indicada
     */
    public Vehiculo getVehiculo(int indice) {
        return vehiculos.dato(indice);
    }

    /**
     * Obtiene la capacidad máxima actual del garaje.
     *
     * @return La cantidad máxima de vehículos que puede almacenar el garaje
     */
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    /**
     * Obtiene la cantidad de créditos.
     *
     * @return La cantidad de créditos
     */
    public int getCreditos() {
        return creditos;
    }

    /**
     * Obtiene la cantidad de vehículos en la zona de espera.
     *
     * @return La cantidad de vehículos esperando para entrar al garaje
     */
    public int getCantidadEnEspera() {
        return zonaEspera.tamanio();
    }

    /**
     * Vacía el garaje completamente, eliminando todos los vehículos
     * tanto del garaje como de la zona de espera.
     */
    public void vaciarGaraje() {
        this.cantidadOcupada = 0;
        this.vehiculos = new Vector<>();
        this.zonaEspera = new Cola<>();
    }

    /**
     * Establece la capacidad máxima del garaje.
     *
     * @param capacidadMaxima La nueva capacidad máxima de vehículos que puede almacenar el garaje
     */
    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    /**
     * Establece la cantidad de créditos del garaje.
     *
     * @param creditos La nueva cantidad de créditos a asignar al garaje
     */
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }
}