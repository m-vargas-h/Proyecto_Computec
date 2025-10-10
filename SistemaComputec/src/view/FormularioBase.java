package view;

import javax.swing.*;
import java.awt.*;

/**
 * Clase base para formularios del sistema.
 * Define la estructura visual común y botones estándar.
 * Usa GridLayout para distribuir etiquetas y campos en dos columnas.
 * Los formularios específicos deben extender esta clase.
 * 
 * Aplica altura fija a los campos para evitar estiramientos innecesarios.
 * 
 * @author Miguel Vargas
 */
public abstract class FormularioBase extends JPanel {

    protected JPanel panelCampos;
    protected JPanel panelBotones;
    protected JButton btnGuardar;
    protected JButton btnLimpiar;
    protected JButton btnVolver;

    /**
     * Constructor base. Inicializa el diseño general del formulario.
     * 
     * @param titulo Título que se mostrará en la parte superior del formulario.
     */
    public FormularioBase(String titulo) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        panelCampos = new JPanel(new GridLayout(0, 2, 8, 8));
        add(panelCampos, BorderLayout.CENTER);

        initBotones();
    }

    /**
     * Inicializa los botones estándar del formulario.
     */
    private void initBotones() {
        btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardar());

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiar());

        btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> cerrar());

        panelBotones = new JPanel();
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVolver);

        add(panelBotones, BorderLayout.SOUTH);
    }

    /**
     * Método abstracto que debe implementar cada formulario para guardar datos.
     */
    protected abstract void guardar(

    );

    /**
     * Método abstracto que debe implementar cada formulario para limpiar campos.
     */
    protected abstract void limpiar(
        
    );

    /**
     * Cierra el formulario actual y limpia el panel central.
     */
    protected void cerrar() {
        Container parent = this.getParent();
        if (parent instanceof JPanel) {
            parent.removeAll();
            parent.revalidate();
            parent.repaint();
        }
    }
}