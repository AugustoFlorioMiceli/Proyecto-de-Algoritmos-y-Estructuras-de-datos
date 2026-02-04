package org.ayed.mision;

import javax.swing.*;
import java.awt.*;


import org.ayed.gta.Garaje;
import org.ayed.gta.Jugador;
import org.ayed.gta.TipoVehiculo;
import org.ayed.gta.Vehiculo;
import org.ayed.tda.vector.Vector;

public class MenuMisionGUI extends JDialog {

    private Juego juegoActual;
    private Mision misionSeleccionada;
    private Runnable alTerminarMision;

    private Garaje garaje;
    private Jugador jugador;

    private boolean juegoIniciado = false;

    /**
     * Constructot de MenuMisionGui
     * @param parent
     * @param garaje
     * @param jugador
     */
    public MenuMisionGUI(JFrame parent, Garaje garaje, Jugador jugador) {
        super(parent, "Seleccionar dificultad", true);
        this.garaje = garaje;
        this.jugador = jugador;
        inicializar();
    }

    /**
     * setra alTerminarMision
     * <p><b> post: cambia alTerminarMision
     * @param alTerminarMision
     */
    public void ejecutarAlTerminarMision(Runnable alTerminarMision) {
        this.alTerminarMision = alTerminarMision;
    }

    /**
     * inicia la pantalla de sellecion de la mision
     * <p><b>Post: se selecciona una dificultad para jugar
     */
    private void inicializar() {
        setSize(500, 350);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        JPanel panelInfo = new JPanel();
        panelInfo.setBackground(new Color(30, 30, 32));
        panelInfo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Seleccione la dificultad de la misión");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        panelInfo.add(titulo);

        add(panelInfo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        panelBotones.setBackground(new Color(45, 45, 48));

        Mision misionFacil = new Mision("Fácil", 1000, 1000, 10, null);
        Mision misionMedia = new Mision("Moderada", 500, 2500, 20, null);

        Vector<TipoVehiculo> listaTipos = new Vector<>();
        // Aquí utilizo el .values ya que los elementos son de una clase enum pero los ingreso en un Vector para utilizar el Tda
        for (TipoVehiculo t : TipoVehiculo.values()) {
            listaTipos.agregar(t);
        }
        int indiceRandom = (int) (Math.random() * listaTipos.tamanio());

        TipoVehiculo tipoRandom = listaTipos.dato(indiceRandom);
        Mision misionDificil = new Mision("Difícil", 250, 7500, 50, tipoRandom);

        JButton btnFacil = crearBoton("Fácil (1000 seg) +$1000 +10 créditos", new Color(76, 175, 80));
        JButton btnMedia = crearBoton("Moderada (500 seg) +$2500 +20 créditos", new Color(255, 193, 7));
        JButton btnDificil = crearBoton("Difícil (250 seg) +$7500 +50 créditos y Tipo de vehículo limitado", new Color(244, 67, 54));
        JButton btnSalir = crearBoton("Salir", new Color(120, 120, 120));

        btnFacil.addActionListener(e -> prepararMision(misionFacil));
        btnMedia.addActionListener(e -> prepararMision(misionMedia));
        btnDificil.addActionListener(e -> prepararMision(misionDificil));
        btnSalir.addActionListener(e -> dispose());

        panelBotones.add(btnFacil);
        panelBotones.add(btnMedia);
        panelBotones.add(btnDificil);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.CENTER);
    }

    /**
     * Filtra los vehiculos que se pueden usar en la mision
     * y si ahi te permite seleccionar uno
     * <p><b> Post: el jugador se le informa cuáles vehiculos
     * disponibles tiene para la mision
     * @param mision
     */
    private void prepararMision(Mision mision) {
        Vector<Vehiculo> autosAptos = new Vector<>();

        for(int i = 0; i < garaje.obtenerCantidadOcupada(); i++) {
            Vehiculo v = garaje.getVehiculo(i);
            if (mision.obtenerTipoRequerido() == null || v.obtenerTipoVehiculo() == mision.obtenerTipoRequerido()) {
                autosAptos.agregar(v);
            }
        }

        if (autosAptos.vacio()) {
            JOptionPane.showMessageDialog(this,
                    "No tienes vehículos de tipo " + mision.obtenerTipoRequerido() + " para esta misión.",
                    "Requisito no cumplido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Vehiculo seleccionado = mostrarSelector(autosAptos);

        if (seleccionado != null) {
            if (verificarGasolina(seleccionado)) {
                ejecutarJuego(mision, seleccionado);
            }
        }
    }

    /**
     * Muestra los vehiculos que se pueden usar para el juego
     * y te permite sellecionar uno
     * <p><b>Pre:tiene que haber vehiculos disponibles
     * <p><b>Post: devuelve el vehículo sellecionado
     * @param autos
     * @return el vehículo sellecionado
     */
    private Vehiculo mostrarSelector(Vector<Vehiculo> autos) {
        JComboBox<String> combo = new JComboBox<>();
        for(int i = 0; i < autos.tamanio(); i++) {
            Vehiculo v = autos.dato(i);
            combo.addItem(v.obtenerNombre() + " - " + v.obtenerTipoVehiculo());
        }

        int result = JOptionPane.showConfirmDialog(this, combo, "Elige tu vehículo", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            return autos.dato(combo.getSelectedIndex());
        }
        return null;
    }

    /**
     * Verifica que el jugador tenga gasolina para la mision
     * si no ahi se la llena por un costo
     * <p><b> Post: si no ahi gasolina la llena por un costo, si se puede
     * @param v
     * @return boolean si ahi o no gasolina
     */
    private boolean verificarGasolina(Vehiculo v) {
        if (v.obtenerGasolinaActual() <= 0) {
            int costo = v.cargarTanqueLleno();

            if (jugador.obtenerDinero() < costo) {
                JOptionPane.showMessageDialog(this, "No tienes dinero para cargar gasolina ($" + costo + ")");
                return false;
            }
            jugador.gastarDinero(costo);
            JOptionPane.showMessageDialog(this, "Se cargó el tanque por $" + costo);
        }
        return true;
    }

    /**
     * Crea un boton que tenga el texto y volor pasado por parametro
     * <p><b> Post: crea el boton
     * @param texto
     * @param color
     * @return
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    /**
     * inicia el juego, al terminar te avisa si perdiste o ganaste
     * @param mision
     * @param vehiculo
     */
    private void ejecutarJuego(Mision mision, Vehiculo vehiculo) {
        this.misionSeleccionada = mision;
        this.setVisible(false);
        this.juegoIniciado = true;

        Thread hiloJuego = new Thread(() -> {
            try {
                juegoActual = new Juego(mision.obtenerTiempoLimite(), vehiculo);
                juegoActual.jugar();

                SwingUtilities.invokeLater(() -> {
                    if (juegoActual.verificarVictoria()) {
                        JOptionPane.showMessageDialog(null,
                                "¡GANASTE LA MISIÓN! \nGanaste $" + mision.obtenerRecompensaDinero(),
                                "Victoria", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null, "Perdiste la misión", "Derrota", JOptionPane.ERROR_MESSAGE);
                    }

                    if (alTerminarMision != null) {
                        alTerminarMision.run();
                    }
                    dispose();
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        hiloJuego.start();
    }

    /**
     * Devuelve la dificcultad de mision seleccionada
     * <p><b> Pre: misionseleccionada debe estar inicializada
     * @return dificultad de la mision
     */
    public Mision obtenerMisionSeleccionada() {
        return misionSeleccionada;
    }

    /**
     * Devuelve el juego actual
     * <p><b> Pre: juego actual debe estar inicializada
     * @return el juego actual
     */
    public Juego obtenerJuegoActual() { return juegoActual; }

}
