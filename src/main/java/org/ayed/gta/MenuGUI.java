package org.ayed.gta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;

import org.ayed.gta.Concesionario;
import org.ayed.gta.ExcepcionGaraje;
import org.ayed.gta.Garaje;
import org.ayed.gta.Jugador;
import org.ayed.gta.Vehiculo;
import org.ayed.mision.Bonus;
import org.ayed.mision.MenuMisionGUI;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;
import org.ayed.mision.Mision;
import org.ayed.mision.Juego;
import java.util.Scanner;

public class MenuGUI extends JFrame {

    private org.ayed.gta.Jugador jugador;
    private org.ayed.gta.Garaje garaje;
    private org.ayed.gta.Concesionario concesionario;
    private org.ayed.mision.Bonus bonus;
    private Lista<Mision> misiones;
    private Scanner input = new Scanner(System.in);
    
    // Componentes visuales
    private JLabel lblBienvenida;
    private JLabel lblDinero;
    private JPanel panelPrincipal;

    public MenuGUI(Jugador jugador, Garaje garaje, Concesionario concesionario, Lista<Mision> misiones, Bonus bonus) {
        this.jugador = jugador;
        this.garaje = garaje;
        this.concesionario = concesionario;
        this.misiones = misiones;
        this.bonus = bonus;
        
        inicializarVentana();
        mostrarMenuPrincipal();
    }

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

    private void mostrarMenuPrincipal() {
        panelPrincipal.removeAll();
        
        JPanel panelSuperior = crearPanelSuperior();
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        
        JPanel panelBotones = crearPanelBotones();
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
    }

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
        JButton btnGuardar = crearBoton("Guardar y Salir", new Color(244, 67, 54));
        
        btnConcesionario.addActionListener(e -> abrirMenuConcesionario());
        btnGaraje.addActionListener(e -> abrirMenuGaraje());
        btnMisiones.addActionListener(e -> iniciarMisiones());
        btnGuardar.addActionListener(e -> guardarYSalir());
        
        panel.add(btnConcesionario, gbc);
        panel.add(btnGaraje, gbc);
        panel.add(btnMisiones, gbc);
        panel.add(btnGuardar, gbc);
        
        return panel;
    }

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
    
    private void abrirMenuConcesionario() {
        abrirBuscadorInteractivo();
    }
    
    private void abrirBuscadorInteractivo() {
        JDialog dialogoBuscador = new JDialog(this, "Buscar Vehículo", true);
        dialogoBuscador.setSize(700, 500);
        dialogoBuscador.setLocationRelativeTo(this);
        dialogoBuscador.setLayout(new BorderLayout(10, 10));
        dialogoBuscador.getContentPane().setBackground(new Color(45, 45, 48));
        
        // Panel superior con el campo de búsqueda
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
        
        // Tabla para mostrar resultados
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
        
        // Vector para almacenar resultados actuales
        final Vector<org.ayed.gta.Vehiculo> resultadosActuales = new Vector<>();
        
        // Listener para búsqueda en tiempo real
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
                
                // Limpiar tabla
                modelo.setRowCount(0);
                resultadosActuales.vacio();
                
                if (busqueda.isEmpty()) {
                    lblInfo.setText("Escribe para buscar...");
                    lblInfo.setForeground(new Color(150, 150, 150));
                    btnComprar.setEnabled(false);
                    return;
                }
                
                // Buscar vehículos
                Vector<org.ayed.gta.Vehiculo> opciones = new Vector<>();
                buscarVehiculos(busqueda, opciones);
                
                if (opciones.vacio()) {
                    lblInfo.setText("No se encontraron resultados para: " + txtBusqueda.getText());
                    lblInfo.setForeground(new Color(244, 67, 54));
                    btnComprar.setEnabled(false);
                } else {
                    lblInfo.setText(opciones.tamanio() + " vehículo(s) encontrado(s)");
                    lblInfo.setForeground(new Color(76, 175, 80));
                    
                    // Agregar resultados a la tabla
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
        
        // Acción del botón comprar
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
        
        // Agregar componentes al diálogo
        dialogoBuscador.add(panelBusqueda, BorderLayout.NORTH);
        dialogoBuscador.add(scrollResultados, BorderLayout.CENTER);
        
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(new Color(45, 45, 48));
        panelInferior.add(lblInfo, BorderLayout.NORTH);
        panelInferior.add(panelBotones, BorderLayout.CENTER);
        dialogoBuscador.add(panelInferior, BorderLayout.SOUTH);
        
        // Hacer focus en el campo de búsqueda al abrir
        dialogoBuscador.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent e) {
                txtBusqueda.requestFocus();
            }
        });
        
        dialogoBuscador.setVisible(true);
    }
    
    private void buscarVehiculos(String auto, Vector<org.ayed.gta.Vehiculo> opciones) {
        // Usar el método público del concesionario
        concesionario.buscarVehiculos(auto, opciones);
    }
    


    // ==================== GARAJE ====================
    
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
        JButton btnCargar = crearBotonGaraje("Cargar todos los tanques");
        JButton btnEspera = crearBotonGaraje("Agregar créditos");
        JButton btnVolver = crearBotonGaraje("Volver");
        
        btnVer.addActionListener(e -> mostrarVehiculosGarajeGUI());
        btnEliminar.addActionListener(e -> eliminarVehiculoGaraje());
        btnMejorar.addActionListener(e -> mejorarGaraje());
        btnValor.addActionListener(e -> verValorTotal());
        btnMantenimiento.addActionListener(e -> verMantenimiento());
        btnCargar.addActionListener(e -> { cargarTodosLosTanques(); actualizarDinero(); });
        btnEspera.addActionListener(e -> agregarCreditos());
        btnVolver.addActionListener(e -> dialogoGaraje.dispose());
        
        panel.add(btnVer);
        panel.add(btnEliminar);
        panel.add(btnMejorar);
        panel.add(btnValor);
        panel.add(btnMantenimiento);
        panel.add(btnCargar);
        panel.add(btnEspera);
        panel.add(btnVolver);
        
        dialogoGaraje.add(panel);
        dialogoGaraje.setVisible(true);
    }

    private JButton crearBotonGaraje(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setBackground(new Color(66, 66, 70));
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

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
            String[] columnas = {"Nombre", "Tipo", "Precio", "Velocidad", "Gasolina"};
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
                    v.obtenerGasolinActual() + "/" + v.capacidadGasolina + "L"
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
            btnCerrar.setForeground(Color.WHITE);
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

    private void verValorTotal() {
        int total = garaje.obtenerValorTotal();
        JOptionPane.showMessageDialog(this, "Valor total del garaje: $" + total, "Valor Total", JOptionPane.INFORMATION_MESSAGE);
    }

    private void verMantenimiento() {
        int costo = garaje.obtenerCostoMantenimiento();
        JOptionPane.showMessageDialog(this, "Costo de mantenimiento diario: $" + costo, "Mantenimiento", JOptionPane.INFORMATION_MESSAGE);
    }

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

    //ACA ESTA LA PARTE DE LAS MISIONES EZE (pregunta si neceistas ayuda con la interfaz)
    
    private void iniciarMisiones() {
        if (garaje.vacio()) {
            JOptionPane.showMessageDialog(this, "No tienes vehículos en el garaje para iniciar una misión.", "Sin vehículos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Vehiculo vehInicial = garaje.getVehiculo(0);

        if (vehInicial.obtenerGasolinActual() <= 0) {
            int costoCarga = vehInicial.cargarTanqueLleno();
            
            if (jugador.obtenerDinero() < costoCarga) {
                JOptionPane.showMessageDialog(this, "No tienes dinero suficiente para cargar combustible.\nCosto: $" + costoCarga, "Fondos insuficientes", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            jugador.gastarDinero(costoCarga);
            JOptionPane.showMessageDialog(this, "Se cargó el tanque por $" + costoCarga, "Carga de combustible", JOptionPane.INFORMATION_MESSAGE);
        }


        Juego juego;
        try {
            juego = new Juego(1000, vehInicial);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se puede iniciar la misión: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        MenuMisionGUI menuMision = new MenuMisionGUI(this, juego);

        Runnable tareasFinales = () -> {

            Mision mision = menuMision.obtenerMisionSeleccionada();
            // El mision != null es por si cierra la ventana sin jugar la mision
            if (mision != null && juego.verificarVictoria()) {
                int dinero = mision.obtenerRecompensaDinero();
                int creditos = mision.obtenerRecompensaCreditos();
                int numbonus;

                jugador.ganarDinero(dinero);
                garaje.agregarCreditos(creditos);
                if(juego.verificarRecompensa()){
                    numbonus = bonus();
                    bonus.añadirBonus(numbonus, jugador, garaje);
                }
            }

            descontarMantenimiento();
            actualizarDinero();
            verificarDinero();

            System.out.println("Mantenimiento descontado y UI actualizada.");
        };

        // Este metodo se ejecuta para descontar el mantenimiento y actualizar la UI al terminar la mision y no antes
        // Lo que hace es ejecutar los tres metodos del final que estan en el runnable de arriba cuando debe ser y no instantaneamente
        menuMision.ejecutarAlTerminarMision(tareasFinales);
        menuMision.setVisible(true);
    }


    public int bonus()
    {
        int recompensa = bonus.obtenerBonus();
        avisoBonus(bonus, recompensa);
        return recompensa;
    }

    public void avisoBonus(Bonus bonus,int  num)
    {
        String msjrec;
        msjrec = bonus.mensajeBonus(num);
        JOptionPane.showMessageDialog(null, "¡FELICIDADES! RECOBISTE UN BONUS \nObtuviste " + msjrec, "bonus",JOptionPane.INFORMATION_MESSAGE);
    }


    private void descontarMantenimiento() {
        double costo = garaje.obtenerCostoMantenimiento();
        jugador.gastarDinero(costo);
        JOptionPane.showMessageDialog(this, "Costo de mantenimiento diario: $" + costo, "Mantenimiento", JOptionPane.INFORMATION_MESSAGE);
    }

    // ==================== UTILIDADES ====================
    
    private void guardarYSalir() {
        int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas guardar la partida antes de salir?",
            "Guardar y Salir",
            JOptionPane.YES_NO_OPTION
        );
        
        if (opcion == JOptionPane.YES_OPTION) {
            guardarPartida();
            JOptionPane.showMessageDialog(this, "Partida guardada exitosamente.", "Guardado", JOptionPane.INFORMATION_MESSAGE);
        }
        
        System.exit(0);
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

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la partida: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarDinero() {
        lblDinero.setText("Dinero: $" + jugador.obtenerDinero());
    }

    private void verificarDinero() {
        if (!jugador.tieneDinero()) {
            JOptionPane.showMessageDialog(this, "Te quedaste sin dinero! Fin del juego.", "Game Over", JOptionPane.ERROR_MESSAGE);
            crearNuevoSaveFileVacio();
            System.exit(0);
        }
    }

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
}