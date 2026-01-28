package org.ayed.mision;

import javax.swing.*;
import java.awt.*;


import org.ayed.mision.Juego;
import org.ayed.tda.lista.ExcepcionLista;

public class MenuMisionGUI extends JDialog {

    private Juego juego;
    private Mision misionSeleccionada;
    private Runnable alTerminarMision;


    public MenuMisionGUI(JFrame parent, Juego juego) {
        super(parent, "Seleccionar dificultad", true);
        this.juego = juego;
        inicializar();
    }

    public void ejecutarAlTerminarMision(Runnable alTerminarMision) {
        this.alTerminarMision = alTerminarMision;
    }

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

        Mision misionFacil = new Mision("Fácil", 1000, 1000, 10);
        Mision misionMedia = new Mision("Moderada", 500, 2500, 20);
        Mision misionDificil = new Mision("Difícil", 250, 7500, 50);

        JButton btnFacil = crearBoton("Fácil (1000 seg) +$1000 +10 créditos", new Color(76, 175, 80));
        JButton btnMedia = crearBoton("Moderada (500 seg) +$2500 +20 créditos", new Color(255, 193, 7));
        JButton btnDificil = crearBoton("Difícil (250 seg) +$7500 +50 créditos", new Color(244, 67, 54));
        JButton btnSalir = crearBoton("Salir", new Color(120, 120, 120));

        btnFacil.addActionListener(e -> ejecutarMision(misionFacil));
        btnMedia.addActionListener(e -> ejecutarMision(misionMedia));
        btnDificil.addActionListener(e -> ejecutarMision(misionDificil));
        btnSalir.addActionListener(e -> dispose());

        panelBotones.add(btnFacil);
        panelBotones.add(btnMedia);
        panelBotones.add(btnDificil);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.CENTER);
    }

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

    private void ejecutarMision(Mision mision) {
        this.misionSeleccionada = mision;

        this.setVisible(false);

        // Se crea un nuevo Hilo (Thread) para correr el juego, en un hilo distinto al de la interfaz gráfica (Swing).
        // Esto nos permite que la interfaz gráfica siga respondiendo mientras el while() de la clase Juego corre en paralelo.
        Thread hiloJuego = new Thread(() -> {

            // Juego (corre en segundo plano)
            juego.reiniciarJuego(mision.obtenerTiempoLimite());
            juego.jugar(); // Aquí se queda el hilo hasta que termina el juego

            // Una vez que termina el juego (sale del while), volvemos al hilo de Swing
            // para mostrar los mensajes de victoria/derrota. Swing lo utilizamos para actualizar la GUI cuando el juego termina.
            SwingUtilities.invokeLater(() -> {
                if (juego.verificarVictoria()) {
                    JOptionPane.showMessageDialog(null, "¡GANASTE LA MISIÓN! \nGanaste $" + mision.obtenerRecompensaDinero(),"Victoria", JOptionPane.INFORMATION_MESSAGE);

                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Perdiste la misión",
                            "Derrota",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

                if (alTerminarMision != null) {
                    alTerminarMision.run();
                }


                dispose();
            });
        });

        // Iniciamos el hilo
        hiloJuego.start();
    }

    public Mision obtenerMisionSeleccionada() {
        return misionSeleccionada;
    }

}
