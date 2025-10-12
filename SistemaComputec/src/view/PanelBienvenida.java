package view;

import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Panel de bienvenida que se muestra al iniciar sesión.
 * Muestra información del usuario activo, fecha actual y una introducción al sistema.
 * 
 * @author Miguel Vargas
 */
public class PanelBienvenida extends JPanel {

    /**
     * Constructor que inicializa el panel con la información del usuario.
     * 
     * @param usuario Usuario activo en el sistema.
     */
    public PanelBienvenida(Usuario usuario) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        setBackground(Color.WHITE);

        // Título centrado
        JLabel lblTitulo = new JLabel("Bienvenido/a al Sistema ComputecEFT", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel izquierdo con fecha, usuario y rol
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelIzquierdo.setBackground(Color.WHITE);

        String fechaActual = new SimpleDateFormat("EEEE, dd MMMM yyyy", new Locale("es", "CL")).format(new Date());
        JLabel lblFecha = new JLabel("Fecha actual: " + fechaActual);
        lblFecha.setFont(new Font("Arial", Font.PLAIN, 12));
        lblFecha.setForeground(new Color(0, 102, 204));

        JLabel lblUsuario = new JLabel("Usuario: " + usuario.getNombre());
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUsuario.setForeground(new Color(0, 102, 204));

        JLabel lblRol = new JLabel("Rol: " + usuario.getRol());
        lblRol.setFont(new Font("Arial", Font.PLAIN, 12));
        lblRol.setForeground(new Color(0, 102, 204));

        panelIzquierdo.add(lblFecha);
        panelIzquierdo.add(Box.createVerticalStrut(5));
        panelIzquierdo.add(lblUsuario);
        panelIzquierdo.add(Box.createVerticalStrut(5));
        panelIzquierdo.add(lblRol);

        add(panelIzquierdo, BorderLayout.CENTER);

        // Texto de bienvenida
        JTextArea txtDescripcion = new JTextArea(
            "Este sistema permite gestionar clientes, equipos y ventas de forma modular.\n" +
            "Usa el menú superior para acceder a las funcionalidades disponibles según tu rol.\n" +
            "Para cambiar de usuario, utiliza la opción 'Cerrar sesión' en el menú 'Salir'.\n" +
            "Para terminar la sesión, utiliza la opción 'Salir del sistema' en el menú 'Salir'.\n"
        );
        txtDescripcion.setEditable(false);
        txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        txtDescripcion.setBackground(getBackground());
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtDescripcion.setMaximumSize(new Dimension(600, 100));

        // Espaciado entre elementos
        add(lblTitulo);
        add(Box.createVerticalStrut(20));
        add(lblFecha);
        add(Box.createVerticalStrut(10));
        add(lblUsuario);
        add(Box.createVerticalStrut(10));
        add(lblRol);
        add(Box.createVerticalStrut(20));
        add(txtDescripcion);
    }
}