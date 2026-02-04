package org.ayed.gta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;
import java.io.File;

import org.ayed.mision.Bonus;
import org.ayed.mision.MenuMisionGUI;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import org.ayed.mision.Mision;
import org.ayed.mision.Juego;

import java.util.Objects;
import java.util.Scanner;

public class MenuGUI extends JFrame {

    private org.ayed.gta.Jugador jugador;
    private org.ayed.gta.Garaje garaje;
    private org.ayed.gta.Concesionario concesionario;
    private org.ayed.mision.Bonus bonus;
    private Lista<Mision> misiones;
    private Scanner input = new Scanner(System.in);
    



    private JLabel lblBienvenida;
    private JLabel lblDinero;
    private JPanel panelPrincipal;

    /**
     * Contructor de MenuGUI
     * @param jugador
     * @param garaje
     * @param concesionario
     * @param misiones
     * @param bonus
     */
    public MenuGUI(Jugador jugador, Garaje garaje, Concesionario concesionario, Lista<Mision> misiones, Bonus bonus) {
        this.jugador = jugador;
        this.garaje = garaje;
        this.concesionario = concesionario;
        this.misiones = misiones;
        this.bonus = bonus;
        
        inicializarVentana();
        mostrarMenuPrincipal();
    }

    /**
     * incia la vemtana donde se vera el menu
     */
    private void inicializarVentana() {
        setTitle("GTA - Menú Principal");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBackground(new Color(45, 45, 48));
        
        add(panelPrincipal);
    }

    /**
     * Muestra el menu principal del juego
     */
    private void mostrarMenuPrincipal() {
        panelPrincipal.removeAll();
        
        JPanel panelSuperior = crearPanelSuperior();
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        
        JPanel panelBotones = crearPanelBotones();
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
    }

    /**
     * crea el panel superior del manu
     * @return el paneñ
     */
    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(30, 30, 32));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        lblBienvenida = new JLabel("Bienvenido, " + jugador.obtenerNombre() + "!");
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 24));
        lblBienvenida.setForeground(Color.WHITE);
        lblBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        lblDinero = new JLabel("Dinero: $" + jugador.obtenerDinero());
        lblDinero.setFont(new Font("Arial", Font.PLAIN, 18));
        lblDinero.setForeground(new Color(76, 175, 80));
        lblDinero.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(lblBienvenida);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(lblDinero);
        
        return panel;
    }

    /**
     * cre el panel de opciones del manu principal
     * @return panel de opciones
     */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(45, 45, 48));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 50, 10, 50);
        
        JButton btnConcesionario = crearBoton("Concesionario", new Color(33, 150, 243));
        JButton btnGaraje = crearBoton("Garaje", new Color(156, 39, 176));
        JButton btnMisiones = crearBoton("Misiones", new Color(255, 152, 0));
        JButton btnCargar = crearBoton("Cargar Partida", new Color(76, 175, 80));
        JButton btnGuardar = crearBoton("Guardar y Salir", new Color(244, 67, 54));
        
        btnConcesionario.addActionListener(e -> abrirMenuConcesionario());
        btnGaraje.addActionListener(e -> abrirMenuGaraje());
        btnMisiones.addActionListener(e -> iniciarMisiones());
        btnCargar.addActionListener(e -> cargarPartida());
        btnGuardar.addActionListener(e -> guardarYSalir());
        
        panel.add(btnConcesionario, gbc);
        panel.add(btnGaraje, gbc);
        panel.add(btnMisiones, gbc);
        panel.add(btnCargar, gbc);
        panel.add(btnGuardar, gbc);
        
        return panel;
    }

    /**
     * Crea un boton con el color y texto pasados por parametro
     * @param texto
     * @param color
     * @return el boton
     */
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setPreferredSize(new Dimension(300, 50));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(color);
            }
        });
        
        return boton;
    }



    // ==================== CONCESIONARIO ====================

    /**
     * abre el menu de busqueda del concesionario
     */
    private void abrirMenuConcesionario() {
        abrirBuscadorInteractivo();
    }

    /**
     * Crea el menu de busqueda de vehiculos del concesionario
     */
    private void abrirBuscadorInteractivo() {
        JDialog dialogoBuscador = new JDialog(this, "Buscar Vehículo", true);
        dialogoBuscador.setSize(700, 500);
        dialogoBuscador.setLocationRelativeTo(this);
        dialogoBuscador.setLayout(new BorderLayout(10, 10));
        dialogoBuscador.getContentPane().setBackground(new Color(45, 45, 48));
        
        JPanel panelBusqueda = new JPanel(new BorderLayout(10, 10));
        panelBusqueda.setBackground(new Color(30, 30, 32));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblTitulo = new JLabel("Buscar vehículo por nombre o marca:");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setForeground(Color.WHITE);
        
        JTextField txtBusqueda = new JTextField();
        txtBusqueda.setFont(new Font("Arial", Font.PLAIN, 16));
        txtBusqueda.setPreferredSize(new Dimension(0, 35));
        txtBusqueda.setBackground(new Color(60, 63, 65));
        txtBusqueda.setForeground(Color.WHITE);
        txtBusqueda.setCaretColor(Color.WHITE);
        txtBusqueda.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panelBusqueda.add(lblTitulo, BorderLayout.NORTH);
        panelBusqueda.add(txtBusqueda, BorderLayout.CENTER);
        


        String[] columnas = {"Nombre", "Tipo", "Precio", "Velocidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tablaResultados = new JTable(modelo);
        tablaResultados.setFont(new Font("Arial", Font.PLAIN, 14));
        tablaResultados.setRowHeight(30);
        tablaResultados.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tablaResultados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaResultados.setBackground(new Color(60, 63, 65));
        tablaResultados.setForeground(Color.WHITE);
        tablaResultados.setSelectionBackground(new Color(33, 150, 243));
        tablaResultados.setSelectionForeground(Color.WHITE);
        tablaResultados.getTableHeader().setBackground(new Color(45, 45, 48));
        tablaResultados.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollResultados = new JScrollPane(tablaResultados);
        scrollResultados.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        scrollResultados.getViewport().setBackground(new Color(45, 45, 48));
        
        // Label de información
        JLabel lblInfo = new JLabel("Escribe para buscar...");
        lblInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblInfo.setForeground(new Color(150, 150, 150));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        lblInfo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(new Color(45, 45, 48));
        
        JButton btnComprar = new JButton("Comprar Seleccionado");
        btnComprar.setFont(new Font("Arial", Font.BOLD, 14));
        btnComprar.setBackground(new Color(76, 175, 80));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setFocusPainted(false);
        btnComprar.setBorderPainted(false);
        btnComprar.setPreferredSize(new Dimension(180, 40));
        btnComprar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnComprar.setEnabled(false);
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancelar.setBackground(new Color(244, 67, 54));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        btnCancelar.setPreferredSize(new Dimension(120, 40));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelBotones.add(btnComprar);
        panelBotones.add(btnCancelar);
        
        final Vector<org.ayed.gta.Vehiculo> resultadosActuales = new Vector<>();
        
        txtBusqueda.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                actualizarResultados();
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                actualizarResultados();
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                actualizarResultados();
            }
            
            private void actualizarResultados() {
                String busqueda = txtBusqueda.getText().toLowerCase().trim();
                
                modelo.setRowCount(0);
                resultadosActuales.vaciar();
                
                if (busqueda.isEmpty()) {
                    lblInfo.setText("Escribe para buscar...");
                    lblInfo.setForeground(new Color(150, 150, 150));
                    btnComprar.setEnabled(false);
                    return;
                }
                
                Vector<org.ayed.gta.Vehiculo> opciones = new Vector<>();
                buscarVehiculos(busqueda, opciones);
                
                if (opciones.vacio()) {
                    lblInfo.setText("No se encontraron resultados para: " + txtBusqueda.getText());
                    lblInfo.setForeground(new Color(244, 67, 54));
                    btnComprar.setEnabled(false);
                } else {
                    lblInfo.setText(opciones.tamanio() + " vehículo(s) encontrado(s)");
                    lblInfo.setForeground(new Color(76, 175, 80));
                    
                    for (int i = 0; i < opciones.tamanio(); i++) {
                        org.ayed.gta.Vehiculo v = opciones.dato(i);
                        resultadosActuales.agregar(v);
                        Object[] fila = {
                            v.obtenerNombre(),
                            v.obtenerTipoVehiculo(),
                            "$" + v.obtenerPrecio(),
                            v.obtenerVelocidad() + " km/h"
                        };
                        modelo.addRow(fila);
                    }
                    btnComprar.setEnabled(true);
                }
            }
        });
        
        btnComprar.addActionListener(e -> {
            int filaSeleccionada = tablaResultados.getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(
                    dialogoBuscador,
                    "Seleccione un vehículo de la lista",
                    "Selección requerida",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            
            org.ayed.gta.Vehiculo compra = resultadosActuales.dato(filaSeleccionada);
            
            if (jugador.obtenerDinero() < compra.obtenerPrecio()) {
                JOptionPane.showMessageDialog(
                    dialogoBuscador,
                    "No tienes dinero suficiente.\n\nNecesitas: $" + compra.obtenerPrecio() + "\nTienes: $" + jugador.obtenerDinero(),
                    "Fondos insuficientes",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            
            jugador.gastarDinero(compra.obtenerPrecio());
            garaje.agregarVehiculo(compra);
            
            JOptionPane.showMessageDialog(
                dialogoBuscador,
                "¡Vehículo comprado exitosamente!\n\n" + compra.obtenerNombre() + "\nPrecio: $" + compra.obtenerPrecio(),
                "Compra exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            actualizarDinero();
            dialogoBuscador.dispose();
        });
        
        btnCancelar.addActionListener(e -> dialogoBuscador.dispose());
        
        dialogoBuscador.add(panelBusqueda, BorderLayout.NORTH);
        dialogoBuscador.add(scrollResultados, BorderLayout.CENTER);
        
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(new Color(45, 45, 48));
        panelInferior.add(lblInfo, BorderLayout.NORTH);
        panelInferior.add(panelBotones, BorderLayout.CENTER);
        dialogoBuscador.add(panelInferior, BorderLayout.SOUTH);
        
        dialogoBuscador.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent e) {
                txtBusqueda.requestFocus();
            }
        });
        
        dialogoBuscador.setVisible(true);
    }

    /**
     * Busca el vehículo ingresado por el buscador en el concesionario
     * @param auto
     * @param opciones
     */
    private void buscarVehiculos(String auto, Vector<org.ayed.gta.Vehiculo> opciones) {
        concesionario.buscarVehiculos(auto, opciones);
    }
    


    // ==================== GARAJE ====================

    /**
     * Abre el menu del garaje
     */
    private void abrirMenuGaraje() {
        JDialog dialogoGaraje = new JDialog(this, "Garaje", true);
        dialogoGaraje.setSize(500, 600);
        dialogoGaraje.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(45, 45, 48));
        
        JButton btnVer = crearBotonGaraje("Ver vehículos");
        JButton btnEliminar = crearBotonGaraje("Eliminar vehículo");
        JButton btnMejorar = crearBotonGaraje("Mejorar garaje");
        JButton btnValor = crearBotonGaraje("Ver valor total");
        JButton btnMantenimiento = crearBotonGaraje("Ver costo mantenimiento");
        JButton btnNafta = crearBotonGaraje("Cargar nafta de un vehiculo");
        JButton btnCargar = crearBotonGaraje("Cargar todos los tanques");
        JButton btnEspera = crearBotonGaraje("Agregar créditos");
        JButton btnVolver = crearBotonGaraje("Volver");
        
        btnVer.addActionListener(e -> mostrarVehiculosGarajeGUI());
        btnEliminar.addActionListener(e -> eliminarVehiculoGaraje());
        btnMejorar.addActionListener(e -> mejorarGaraje());
        btnValor.addActionListener(e -> verValorTotal());
        btnMantenimiento.addActionListener(e -> verMantenimiento());
        btnNafta.addActionListener(e -> cargarNaftaIndividual());
        btnCargar.addActionListener(e -> { cargarTodosLosTanques(); actualizarDinero(); });
        btnEspera.addActionListener(e -> agregarCreditos());
        btnVolver.addActionListener(e -> dialogoGaraje.dispose());
        
        panel.add(btnVer);
        panel.add(btnEliminar);
        panel.add(btnMejorar);
        panel.add(btnValor);
        panel.add(btnMantenimiento);
        panel.add(btnNafta);
        panel.add(btnCargar);
        panel.add(btnEspera);
        panel.add(btnVolver);
        
        dialogoGaraje.add(panel);
        dialogoGaraje.setVisible(true);
    }

    /**
     * Crea un boton para el menu del garaje
     * @param texto
     * @return
     */
    private JButton crearBotonGaraje(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setBackground(new Color(66, 66, 70));
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    /**
     * Muestra los vehiculos del jugador y su informacion
     */
    private void mostrarVehiculosGarajeGUI() {
        try {
            if (garaje.vacio()) {
                JOptionPane.showMessageDialog(this, "El garaje está vacío", "Garaje vacío", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            JDialog dialogo = new JDialog(this, "Vehículos en el Garaje", true);
            dialogo.setSize(800, 400);
            dialogo.setLocationRelativeTo(this);
            dialogo.setLayout(new BorderLayout(10, 10));
            
            // Información del garaje
            JPanel panelInfo = new JPanel();
            panelInfo.setBackground(new Color(30, 30, 32));
            panelInfo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            JLabel lblInfo = new JLabel("Capacidad: " + garaje.obtenerCantidadOcupada() + "/" + garaje.obtenerCapacidadMaxima() + " | Créditos: " + garaje.getCreditos() + " | En espera: " + garaje.obtenerCantidadEnEspera());
            lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
            lblInfo.setForeground(Color.WHITE);
            panelInfo.add(lblInfo);
            
            // Crear tabla
            String[] columnas = {"Nombre", "Tipo", "Precio", "Velocidad", "Gasolina", "Kilometraje"};
            DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            for (int i = 0; i < garaje.obtenerCantidadOcupada(); i++) {
                org.ayed.gta.Vehiculo v = garaje.getVehiculo(i);
                Object[] fila = {
                    v.obtenerNombre(),
                    v.obtenerTipoVehiculo(),
                    "$" + v.obtenerPrecio(),
                    v.obtenerVelocidad() + " km/h",
                    v.obtenerGasolinaActual() + "/" + v.capacidadGasolina + "L",
                    v.obtenerKilometrajeInt() + " km"
                };
                modelo.addRow(fila);
            }
            
            JTable tabla = new JTable(modelo);
            tabla.setFont(new Font("Arial", Font.PLAIN, 14));
            tabla.setRowHeight(30);
            tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
            
            JScrollPane scrollPane = new JScrollPane(tabla);
            
            JButton btnCerrar = new JButton("Cerrar");
            btnCerrar.setBackground(new Color(66, 66, 70));
            btnCerrar.setForeground(Color.BLACK);
            btnCerrar.addActionListener(e -> dialogo.dispose());
            
            JPanel panelBoton = new JPanel();
            panelBoton.add(btnCerrar);
            
            dialogo.add(panelInfo, BorderLayout.NORTH);
            dialogo.add(scrollPane, BorderLayout.CENTER);
            dialogo.add(panelBoton, BorderLayout.SOUTH);
            dialogo.setVisible(true);
            
        } catch (org.ayed.gta.ExcepcionGaraje e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * menu de busqueda para eliminar un vehiculo de tu garaje
     */
    private void eliminarVehiculoGaraje() {
        String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre del vehículo a eliminar:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            try {
                garaje.eliminarVehiculo(nombre);
                JOptionPane.showMessageDialog(this, "Vehículo eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (org.ayed.gta.ExcepcionGaraje e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * muestra el mensaje para mejorar o no el garaje
     */
    private void mejorarGaraje() {
        try {
            int creditosActuales = garaje.getCreditos();
            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "Mejorar garaje cuesta 50 créditos.\nCréditos actuales: " + creditosActuales + "\n¿Deseas continuar?",
                "Mejorar Garaje",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                garaje.mejorarGaraje();
                JOptionPane.showMessageDialog(this, "Garaje mejorado.\nNueva capacidad: " + garaje.obtenerCapacidadMaxima(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (org.ayed.gta.ExcepcionGaraje e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Puedes ver el valor total deñ garaje
     */
    private void verValorTotal() {
        int total = garaje.obtenerValorTotal();
        JOptionPane.showMessageDialog(this, "Valor total del garaje: $" + total, "Valor Total", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * te permite ver el costo de mantenimiento
     */
    private void verMantenimiento() {
        int costo = garaje.obtenerCostoMantenimiento();
        JOptionPane.showMessageDialog(this, "Costo de mantenimiento diario: $" + costo, "Mantenimiento", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Si el jugador tiene suficiente plata, carga todos los tanques del garaje
     */
    private void cargarTodosLosTanques() {
        try {
            int litros = garaje.cargarGasolinaMasiva();
            
            if (jugador.obtenerDinero() < litros) {
                JOptionPane.showMessageDialog(this, "No tienes suficiente dinero para cargar todos los tanques.\nCosto: $" + litros + "\nDinero disponible: $" + jugador.obtenerDinero(), "Fondos insuficientes", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            jugador.gastarDinero(litros);
            JOptionPane.showMessageDialog(this, "Se cargaron " + litros + " litros por $" + litros, "Carga Completa", JOptionPane.INFORMATION_MESSAGE);
        } catch (org.ayed.gta.ExcepcionGaraje e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * permite cargar nafta a un vehiculo especifico
     */
    private void cargarNaftaIndividual(){
        // 1. VALIDACIÓN INICIAL
        if (garaje.vacio()) {
            JOptionPane.showMessageDialog(this, "No tienes vehículos en el garaje.", "Garaje Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. SELECCIÓN DE VEHÍCULO
        // Utilizamos JComboBox para listar vehículos visualmente y que el usuario pueda elegir de su garaje
        JComboBox<String> comboVehiculos = new JComboBox<>();

        Vector<Vehiculo> misAutos = garaje.obtenerVectorVehiculos();

        for (int i = 0; i < misAutos.tamanio(); i++) {
            org.ayed.gta.Vehiculo v = misAutos.dato(i);

            String info = v.obtenerNombre() + " (" + v.obtenerGasolinaActual() + "/" + v.obtenerGasolinaMaxima() + " L)";
            comboVehiculos.addItem(info);
        }

        int seleccion = JOptionPane.showConfirmDialog(
                this,
                comboVehiculos,
                "Selecciona el vehículo a cargar",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (seleccion != JOptionPane.OK_OPTION)
            return; // Si cancela, salimos


        org.ayed.gta.Vehiculo autoSeleccionado = misAutos.dato(comboVehiculos.getSelectedIndex());

        // 3. VERIFICAR ESPACIO EN TANQUE
        int combustibleActual = autoSeleccionado.obtenerGasolinaActual();
        int capacidadMaxima = autoSeleccionado.obtenerGasolinaMaxima();
        int espacioDisponible = capacidadMaxima - combustibleActual;

        if (espacioDisponible <= 0) {
            JOptionPane.showMessageDialog(this, "El tanque de este vehículo ya está lleno.", "Tanque Lleno", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 4. ELEGIR MODO DE CARGA
        String[] opciones = {"Llenar Tanque", "Cargar Cantidad Específica", "Cancelar"};
        int opcionCarga = JOptionPane.showOptionDialog(
                this,
                "El vehículo tiene " + combustibleActual + "L.\nCapacidad: " + capacidadMaxima + "L.\n\n¿Qué deseas hacer?",
                "Estación de Servicio",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        final int PRECIO_POR_LITRO = 1;

        int litrosACargar = 0;
        int costoTotal = 0;

        // --- OPCIÓN A: LLENAR TANQUE ---
        if (opcionCarga == 0) {
            litrosACargar = espacioDisponible;
            costoTotal = litrosACargar * PRECIO_POR_LITRO;
        }

        // --- OPCIÓN B: CANTIDAD ESPECÍFICA ---
        else if (opcionCarga == 1) {
            String input = JOptionPane.showInputDialog(this,
                    "¿Cuántos litros deseas cargar?\n(Espacio disponible: " + espacioDisponible + "L)\nPrecio: $" + PRECIO_POR_LITRO + "/L");

            if (input == null) return; // Canceló

            try {
                litrosACargar = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Número inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validaciones de lógica
            if (litrosACargar <= 0) {
                JOptionPane.showMessageDialog(this, "Debes cargar al menos 1 litro.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (litrosACargar > espacioDisponible) {
                litrosACargar = espacioDisponible; // Lo limitamos al máximo posible
                JOptionPane.showMessageDialog(this, "Solo caben " + espacioDisponible + " litros. Se ajustará la carga.", "Tanque limitado", JOptionPane.INFORMATION_MESSAGE);
            }

            costoTotal = litrosACargar * PRECIO_POR_LITRO;
        }
        else {
            return;
        }

        // 5. PROCESAR PAGO Y CARGA (Común para ambas opciones)
        if (jugador.obtenerDinero() < costoTotal) {
            JOptionPane.showMessageDialog(this,
                    "No tienes dinero suficiente.\nCosto: $" + costoTotal + "\nTienes: $" + jugador.obtenerDinero(),
                    "Fondos Insuficientes",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        jugador.gastarDinero(costoTotal);

        autoSeleccionado.cargarGasolinaEspecifica(combustibleActual + litrosACargar);

        JOptionPane.showMessageDialog(this,
                "Carga exitosa.\n\n" +
                        "Vehículo: " + autoSeleccionado.obtenerNombre() + "\n" +
                        "Carga: +" + litrosACargar + " Litros\n" +
                        "Costo: -$" + costoTotal,
                "Ticket de Compra",
                JOptionPane.INFORMATION_MESSAGE);

        actualizarDinero();
    }

    /**
     * Permite al jugador agregarse creditos
     */
    private void agregarCreditos() {
        String entrada = JOptionPane.showInputDialog(this, "Ingrese la cantidad de créditos:");
        if (entrada != null) {
            try {
                int creditos = Integer.parseInt(entrada);
                garaje.agregarCreditos(creditos);
                JOptionPane.showMessageDialog(this, "Créditos agregados.\nTotal de créditos: " + garaje.getCreditos(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (ExcepcionGaraje e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ==================== MISIONES ====================

    /**
     * Inicia el menu de misiones y te permite comenzar el juegp
     */
    private void iniciarMisiones() {
        if (garaje.vacio()) {
            JOptionPane.showMessageDialog(this, "No tienes vehículos en el garaje para iniciar una misión.", "Sin vehículos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        MenuMisionGUI menuMision = new MenuMisionGUI(this, garaje, jugador);

        Runnable tareasFinales = () -> {

            Juego juegoTerminado = menuMision.obtenerJuegoActual();
            Mision mision = menuMision.obtenerMisionSeleccionada();

            // Verificamos que se haya jugado (juegoTerminado != null)
            if (mision != null && juegoTerminado != null && juegoTerminado.verificarVictoria()) {

                int dinero = mision.obtenerRecompensaDinero();
                int creditos = mision.obtenerRecompensaCreditos();

                jugador.ganarDinero(dinero);
                garaje.agregarCreditos(creditos);

                // Verificamos recompensas extra usando el juego que nos devuelve el menú
                if(juegoTerminado.verificarRecompensa()){
                    int numbonus = bonus();
                    bonus.añadirBonus(numbonus, jugador, garaje);
                }
            }

            descontarMantenimiento();
            actualizarDinero();
            verificarDinero();

            System.out.println("Mantenimiento descontado y UI actualizada.");
        };

        // 4. Conectamos y mostramos
        menuMision.ejecutarAlTerminarMision(tareasFinales);
        menuMision.setVisible(true);

    }


    /**
     * obtiene el bonus y avisa al jugador cual es el bonus
     * @return bonus aleatorio
     */
    public int bonus()
    {
        int recompensa = bonus.obtenerBonus();
        avisoBonus( recompensa);
        return recompensa;
    }

    /**
     * Muestra al jugador un mensaje donde le muestra el bonus recibido
     * @param num
     */
    public void avisoBonus(int  num)
    {
        String msjrec;
        msjrec = bonus.mensajeBonus(num);
        JOptionPane.showMessageDialog(null, "¡FELICIDADES! RECIBISTE UN BONUS \nObtuviste " + msjrec, "bonus",JOptionPane.INFORMATION_MESSAGE);
    }


    /**
     * Descuenta a la plata del jugador el coste del mantenimiento
     */
    private void descontarMantenimiento() {
        double costo = garaje.obtenerCostoMantenimiento();
        jugador.gastarDinero(costo);
        JOptionPane.showMessageDialog(this, "Costo de mantenimiento diario: $" + costo, "Mantenimiento", JOptionPane.INFORMATION_MESSAGE);
    }

    // ==================== UTILIDADES ====================

    /**
     * guarda la partida, si es un jugador nuevo guardas colocando un nombre
     * sino sobreescribe sobre la anterior
     */
    private void guardarYSalir() {

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas guardar la partida antes de salir?",
                "Guardar y Salir",
                JOptionPane.YES_NO_CANCEL_OPTION
        );

        if (opcion == JOptionPane.CANCEL_OPTION || opcion == JOptionPane.CLOSED_OPTION) {
            return;
        }

        if (opcion == JOptionPane.NO_OPTION) {
            System.exit(0);
        }

        if (opcion == JOptionPane.YES_OPTION) {

            // Verificamos si es jugador nuevo
            if (Objects.equals(jugador.obtenerNombre(), "Jugador Nuevo")) {
                String nombreIngresado = JOptionPane.showInputDialog(
                        this,
                        "Por favor, ingresa tu nombre de jugador:",
                        "Registro de Jugador",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (nombreIngresado == null) {
                    return;
                }

                if (nombreIngresado.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nombre vacío. Operación cancelada.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                jugador.cargarNombre(nombreIngresado);
            }

            guardarPartida();
            JOptionPane.showMessageDialog(this, "Partida guardada exitosamente.", "Guardado", JOptionPane.INFORMATION_MESSAGE);

            System.exit(0);
        }
    }

    /**
     * guarda la partida
     * <p><b> Pre: el jugador ya ingreso su nombre
     */
    private void guardarPartida() {
        String nombreArchivo = jugador.obtenerNombre() + "_partida.csv";

        try (FileWriter archivo = new FileWriter(nombreArchivo)) {
            archivo.write("JUGADOR\n");
            archivo.write(jugador.obtenerNombre() + "\n");
            archivo.write((int)jugador.obtenerDinero() + "\n");
            archivo.write(garaje.getCreditos() + "\n");

            archivo.write("GARAJE\n");
            archivo.write("Capacidad," + garaje.obtenerCapacidadMaxima() + "\n");
            archivo.write("Vehiculos," + garaje.obtenerCantidadOcupada() + "\n");
            
            // Guardar vehículos del garaje
            for (int i = 0; i < garaje.obtenerCantidadOcupada(); i++) {
                Vehiculo v = garaje.getVehiculo(i);
                archivo.write(v.obtenerNombre() + "," + 
                             v.obtenerTipoVehiculo() + "," + 
                             v.obtenerPrecio() + "," + 
                             v.obtenerCapacidadGasolina() + "," + 
                             v.obtenerGasolinaActual() + "," +
                             v.obtenerKilometraje() + "," + 
                             v.obtenerVelocidadMaxima() + "," +
                             v.obtenerCantidadRuedas() + "\n");
            }

            archivo.write("\n\nZONA_ESPERA\n");
            archivo.write(garaje.obtenerCantidadEnEspera() + "\n");

            Vector<Vehiculo> vehiculosEspera = garaje.obtenerVehiculosEnEspera();
            for (int i = 0; i < vehiculosEspera.tamanio(); i++) {
                Vehiculo v = vehiculosEspera.dato(i);
                archivo.write(v.obtenerNombre() + "," + 
                            v.obtenerTipoVehiculo() + "," + 
                            v.obtenerPrecio() + "," + 
                            v.obtenerCapacidadGasolina() + "," + 
                            v.obtenerGasolinaActual() + "," +
                            v.obtenerKilometraje() + "," + 
                            v.obtenerVelocidadMaxima() + "," +
                            v.obtenerCantidadRuedas() + "\n");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la partida: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * agrega dinero al jugador
     */
    private void actualizarDinero() {
        lblDinero.setText("Dinero: $" + jugador.obtenerDinero());
    }

    /**
     * Verifica si todavia queda plata para jugar
     * si no queda se acaba el juego
     */
    private void verificarDinero() {
        if (!jugador.tieneDinero()) {
            JOptionPane.showMessageDialog(this, "Te quedaste sin dinero! Fin del juego.", "Game Over", JOptionPane.ERROR_MESSAGE);
            crearNuevoSaveFileVacio();
            System.exit(0);
        }
    }

    /**
     * Crea un nuevo archivo .csv con la info de un jugador
     *
     */
    private void crearNuevoSaveFileVacio() {
        String nombreArchivo = jugador.obtenerNombre() + "_partida.csv";
        try (FileWriter archivo = new FileWriter(nombreArchivo, false)) {
        } catch (Exception e) {
            System.out.println("Error creando savefile: " + e.getMessage());
        }
    }

    public void iniciar() {
        SwingUtilities.invokeLater(() -> setVisible(true));
    }

    // ==================== CARGAR PARTIDA ====================

    /**
     * Te permite seleccionar una partida para cargar
     * <p><b> Pre: el archivo .csv seleccionado debe ser de una partida guardada
     * <p><b> Post: carga en el archivo la partida del jugador
     */
    private void cargarPartida() {
        JFileChooser selector = new JFileChooser();
        selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", "csv"));
        
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String archivo = selector.getSelectedFile().getAbsolutePath();
            leerArchivoPartida(archivo);
        }
    }

    /**
     * lee un archivo.csv y carga su informacion
     * <p><b> Pre: el archivo .csv seleccionado debe existir y ser de una partida guardada
     * <p><b> Post: carga en el archivo la partida del jugador
     */
    private void leerArchivoPartida(String nombreArchivo) {
        try (Scanner sc = new Scanner(new File(nombreArchivo))) {
            // Leer datos del jugador
            sc.nextLine(); // Saltar "JUGADOR"
            String nombre = sc.nextLine().trim();
            int dinero = Integer.parseInt(sc.nextLine().trim());
            int creditos = Integer.parseInt(sc.nextLine().trim());
            
            // Actualizar jugador actual
            this.jugador = new Jugador(nombre, dinero, creditos);
            
            // Leer datos del garaje
            sc.nextLine(); // Saltar "GARAJE"
            String lineaCapacidad = sc.nextLine();
            int capacidad = Integer.parseInt(lineaCapacidad.split(",")[1].trim());
            
            String lineaVehiculos = sc.nextLine();
            int cantVehiculos = Integer.parseInt(lineaVehiculos.split(",")[1].trim());
            
            // Crear nuevo garaje y configurarlo
            this.garaje = new Garaje();
            this.garaje.setCapacidadMaxima(capacidad);
            this.garaje.setCreditos(creditos);
            
            // Leer y agregar vehículos al garaje
            for (int i = 0; i < cantVehiculos; i++) {
                if (sc.hasNextLine()) {
                    String linea = sc.nextLine();
                    if (!linea.trim().isEmpty()) {
                        Vehiculo v = crearVehiculoDesdeLinea(linea);
                        if (v != null) {
                            garaje.agregarVehiculo(v);
                        }
                    }
                }
            }
            
            // Saltar líneas vacías hasta ZONA_ESPERA
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                if (linea.trim().equals("ZONA_ESPERA")) {
                    break;
                }
            }
            
            // Leer zona de espera
            // Saltamos el número de vehículos en espera si existe
            if (sc.hasNextLine()) {
                String linea = sc.nextLine();
                // Si es un número, lo ignoramos. Si no, lo procesamos como vehículo
                try {
                    Integer.parseInt(linea.trim());
                    // Era un número, lo ignoramos y leemos vehículos
                } catch (NumberFormatException e) {
                    // No era un número, es un vehículo
                    if (!linea.trim().isEmpty()) {
                        Vehiculo v = crearVehiculoDesdeLinea(linea);
                        if (v != null) {
                            garaje.agregarVehiculo(v);
                        }
                    }
                }
            }
            
            // Leer resto de vehículos en espera
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                if (!linea.trim().isEmpty()) {
                    Vehiculo v = crearVehiculoDesdeLinea(linea);
                    if (v != null) {
                        garaje.agregarVehiculo(v);
                    }
                }
            }
            
            // Actualizar interfaz
            actualizarDinero();
            mostrarMenuPrincipal();
            JOptionPane.showMessageDialog(this, "Partida cargada correctamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar la partida: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * crea un vehiculo
     * <p><b> Post: devuelve un vehiculo
     * @param linea
     * @return
     */
    private Vehiculo crearVehiculoDesdeLinea(String linea) {
        try {
            String[] datos = linea.split(",");

            // Formato: nombre,tipo,precio,tanque,gasolina,kilometros,velocidad,cantidadRuedas

            String nombre = datos[0].trim();
            String tipoStr = datos[1].trim();
            int precio = Integer.parseInt(datos[2].trim());
            int tanque = Integer.parseInt(datos[3].trim());
            int gasolina = Integer.parseInt(datos[4].trim());
            double kilometros = Double.parseDouble(datos[5].trim());
            int velocidad = Integer.parseInt(datos[6].trim());
            int cantidadRuedas = Integer.parseInt(datos[7].trim());
            
            // Convertir String a TipoVehiculo
            TipoVehiculo tipo = TipoVehiculo.valueOf(tipoStr);
            
            Vehiculo v = new Vehiculo(nombre, tipo, precio, tanque, velocidad,cantidadRuedas);
            
            // Setear gasolina y kilómetros
            v.modificarGasolinaActual(gasolina);
            v.aumentarkm((int)kilometros);
            
            return v;
        } catch (Exception e) {
            System.out.println("Error creando vehículo desde línea: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}