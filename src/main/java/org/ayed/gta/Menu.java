package org.ayed.gta;
import java.io.FileWriter;
import java.util.Scanner;
import org.ayed.tda.lista.Lista;
import org.ayed.mision.Mision;
import org.ayed.mision.MenuMision;
import org.ayed.mision.Juego;

public class Menu {

    private Jugador jugador;
    private Garaje garaje;
    private Concesionario concesionario;
    private Lista<Mision> misiones;
    private boolean activo = true;
    private Scanner input = new Scanner(System.in);

    public Menu(Jugador jugador, Garaje garaje, Concesionario concesionario, Lista<Mision> misiones){
        this.jugador = jugador;
        this.garaje = garaje;
        this.concesionario = concesionario;
        this.misiones = misiones;
    }

    public void iniciarJuego(){
        System.out.println("Bienvenido, " + jugador.obtenerNombre() + "!");

        while(activo && jugador.tieneDinero()){
            mostrarMenu();
            int opcion = leerEntero("Elija una opcion: ");

            switch(opcion){
                case 1:
                    menuConcesionario();
                    break;
                case 2:
                    menuGaraje();
                    break;
                case 3:
                    // Ejecutar el menú de misiones (interfaz gráfico/flujo de `MenuMision`)
                    if (garaje.vacio()) {
                        System.out.println("No tienes vehículos en el garaje para iniciar una misión.");
                        break;
                    }

                    // Usamos el primer vehículo del garaje como vehículo inicial para las misiones.
                    Vehiculo vehInicial = garaje.getVehiculo(0);

                    // Si el vehículo no tiene nafta, cargar tanque antes de iniciar la misión
                    if (vehInicial.obtenerGasolinActual() <= 0) {
                        int costoCarga = vehInicial.cargarTanqueLleno();
                        jugador.gastarDinero(costoCarga);
                        System.out.println("Se cargó el tanque por $" + costoCarga + ".");
                    }

                    Juego juego = null;
                    try {
                        juego = new Juego(1000, vehInicial);
                    } catch (Exception e) {
                        System.out.println("No se puede iniciar la misión: " + e.getMessage());
                        break;
                    }

                    // Asegurarnos de consumir el salto de línea pendiente antes de pasar el Scanner
                    input.nextLine();

                    MenuMision menuM = new MenuMision();
                    menuM.cicloPrincipal(juego, input);

                    descontarMantenimiento();
                    break;
                case 4:
                    guardarPartida();
                    activo = false;
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }

        }

        if (!jugador.tieneDinero()){
            System.out.println("Te quedaste sin dinero! Fin del juego.");
            crearNuevoSaveFileVacio();
        }
    }


    public void mostrarMenu(){
        System.out.println("\n----- MENU PRINCIPAL -----");
        System.out.println("1. Concesionario");
        System.out.println("2. Garaje");
        System.out.println("3. Misiones");
        System.out.println("4. Guardar y salir");
        System.out.println("---------------------------");
    }


    private void menuConcesionario(){
        System.out.println("\n--- CONCESIONARIO ---");
        System.out.println("1. Buscar vehículos");
        System.out.println("2. Volver");

        int opcion = leerEntero("Opcion: ");
        input.nextLine();

        switch (opcion) {
            case 1:
                comprarVehiculoConcesionario();
                break;
            case 2:
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private void comprarVehiculoConcesionario(){
        Vehiculo compra = concesionario.cicloPrincipal(input);

        if(compra == null){
            System.out.println("No se pudo realizar la compra.");
            return;
        }

        if(jugador.obtenerDinero() < compra.obtenerPrecio()){
            System.out.println("No tenes dinero suficiente.");
            return;
        }

        jugador.gastarDinero(compra.obtenerPrecio());
        System.out.println("Vehículo comprado por $" + compra.obtenerPrecio());


        garaje.agregarVehiculo(compra);
    }


    public void menuGaraje(){
        System.out.println("\n--- GARAJE ---");
        System.out.println("1. Ver vehículos");
        System.out.println("2. Eliminar vehículo");
        System.out.println("3. Mejorar garaje");
        System.out.println("4. Ver valor total");
        System.out.println("5. Ver costo mantenimiento");
        System.out.println("6. Cargar todos los tanques");
        System.out.println("7. Ver zona de espera");
        System.out.println("8. Volver");

        int opcion = leerEntero("Opcion: ");
        input.nextLine();

        switch (opcion) {
            case 1:
                mostrarVehiculosGaraje();
                break;
            case 2:
                eliminarVehiculoGaraje();
                break;
            case 3:
                mejorarGaraje();
                break;
            case 4:
                verValorTotal();
                break;
            case 5:
                verMantenimiento();
                break;
            case 6:
                cargarTodosLosTanques();
                break;
            case 7:
                agregarCreditos();
                break;
            case 8:
                break;
            default:
                System.out.println("Opción inválida.");
                break;
        }
    }

    private void mostrarVehiculosGaraje() {
        try {
            garaje.mostrarVehiculos(); //Agregar metodo mostrarVehiculos a garaje.
        } catch (ExcepcionGaraje e) {
            System.out.println(e.getMessage());
        }
    }

    private void eliminarVehiculoGaraje() {
        System.out.print("Ingrese el nombre del vehículo a eliminar: ");
        String nombre = input.nextLine();

        try {
            garaje.eliminarVehiculo(nombre);
            System.out.println("Vehículo eliminado.");
        } catch (ExcepcionGaraje e) {
            System.out.println(e.getMessage());
        }
    }

    private void mejorarGaraje() {
        try {
            garaje.mejorarGaraje();
            System.out.println("Garaje mejorado.");
        } catch (ExcepcionGaraje e) {
            System.out.println(e.getMessage());
        }
    }

    private void verValorTotal() {
        int total = garaje.obtenerValorTotal();
        System.out.println("Valor total del garaje: $" + total);
    }

    private void verMantenimiento() {
        int costo = garaje.obtenerCostoMantenimiento();
        System.out.println("Costo de mantenimiento diario: $" + costo);
    }

    private void cargarTodosLosTanques() {
        try {
            int litros = garaje.cargarGasolinaMasiva();
            jugador.gastarDinero(litros);  // cada litro = $1
            System.out.println("Se cargaron " + litros + " litros por $" + litros);
        } catch (ExcepcionGaraje e) {
            System.out.println(e.getMessage());
        }
    }

    private void agregarCreditos(){
        System.out.print("Ingrese la cantidad de créditos que quiere sumar ");
        int creditos = input.nextInt();
        garaje.agregarCreditos(creditos);
    }

    //Revisar menu misiones, cambiar metodos
    private void menuMisiones() {

        System.out.println("\n--- MISIONES DISPONIBLES ---");

        for (int i = 0; i < misiones.tamanio(); i++) {
            Mision m = misiones.dato(i);
            System.out.println((i + 1) + ". " + m.getDescripcion());
        }

        System.out.println((misiones.tamanio() + 1) + ". Volver");

        int op = leerEntero("Seleccione: ");

        if (op >= 1 && op <= misiones.tamanio()) {
            ejecutarMision(misiones.dato(op - 1));
        }
    }

    private void ejecutarMision(Mision m) {

        System.out.println("Seleccionando vehículo para la misión...");

        Vehiculo v = garaje.seleccionarVehiculoCompatible(m.getTipoRequerido());

        if (v == null) {
            System.out.println("No tienes vehículos compatibles.");
            return;
        }

        m.iniciarMision(v);

        boolean exito = m.ejecutar();

        if (exito) {
            jugador.ganarDinero(m.obtenerRecompensaDinero());
            System.out.println("¡Misión completada!");
        } else {
            System.out.println("Fallaste la misión.");
        }
    }

    private void descontarMantenimiento() {
        double costo = garaje.obtenerCostoMantenimiento();
        jugador.gastarDinero(costo);
        System.out.println("Costo de mantenimiento diario: $" + costo);
    }

    private void guardarPartida() {
        String nombreArchivo = jugador.obtenerNombre() + "_partida.csv";

        try (FileWriter archivo = new FileWriter(nombreArchivo)) {
            archivo.write("JUGADOR\n");
            archivo.write(jugador.obtenerNombre() + "\n");
            archivo.write(jugador.obtenerDinero() + "\n");

            archivo.write("GARAJE\n");
            archivo.write("Capacidad," + garaje.obtenerCapacidadMaxima() + "\n");
            archivo.write("Vehiculos," + garaje.obtenerCantidadOcupada() + "\n\n");

            archivo.write("\nZONA_ESPERA\n");
            archivo.write(garaje.obtenerCantidadEnEspera());

        }catch (Exception e) {
            System.out.println("Error al guardar la partida: " + e.getMessage());
        }
    }

    private void crearNuevoSaveFileVacio() {
        String nombreArchivo = jugador.obtenerNombre() + "_partida.csv";

        try (FileWriter archivo = new FileWriter(nombreArchivo, false)) {

        } catch (Exception e) {
            System.out.println("Error creando savefile: " + e.getMessage());
        }
    }

    private int leerEntero(String msg) {
        System.out.print(msg);
        while (!input.hasNextInt()) {
            System.out.print("Ingrese número válido: ");
            input.next();
        }
        return input.nextInt();
    }
}
