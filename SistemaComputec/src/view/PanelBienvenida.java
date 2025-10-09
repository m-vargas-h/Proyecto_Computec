package view;

import model.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * Panel de bienvenida que se muestra al iniciar sesión.
 * Muestra información del usuario activo y una introducción al sistema.
 * 
 * @author Miguel Vargas
 */
public class PanelBienvenida extends JPanel {

    /**
     * Constructor del panel. Recibe el usuario activo para mostrar su información.
     * 
     * @param usuario Usuario autenticado en el sistema.
     */
    public PanelBienvenida(Usuario usuario) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel lblTitulo = new JLabel("Bienvenido/a al Sistema ComputecEFT", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel lblUsuario = new JLabel("Usuario: " + usuario.getNombre(), SwingConstants.CENTER);
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel lblRol = new JLabel("Rol: " + usuario.getRol(), SwingConstants.CENTER);
        lblRol.setFont(new Font("Arial", Font.PLAIN, 16));

        JTextArea txtDescripcion = new JTextArea(
            "Este sistema permite gestionar clientes, equipos y ventas de forma modular.\n" +
            "Utiliza una base de datos normalizada y una arquitectura Java profesional.\n\n" +
            "Usa el menú superior para acceder a las funcionalidades disponibles según tu rol."
        );
        txtDescripcion.setEditable(false);
        txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        txtDescripcion.setBackground(getBackground());
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        JPanel panelInfo = new JPanel(new GridLayout(3, 1, 10, 10));
        panelInfo.add(lblUsuario);
        panelInfo.add(lblRol);
        panelInfo.add(txtDescripcion);

        add(lblTitulo, BorderLayout.NORTH);
        add(panelInfo, BorderLayout.CENTER);
    }
}