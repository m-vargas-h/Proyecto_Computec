package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

/**
 * Clase base para paneles de listado en el sistema.
 * Proporciona estructura común con título, tabla y botón de volver.
 * Los paneles específicos deben extender esta clase y definir su lógica de carga.
 * 
 * @author Miguel Vargas
 */
public abstract class PanelListadoBase extends JPanel {

    protected JTable tabla;
    protected DefaultTableModel modeloTabla;
    protected JButton btnVolver;
    protected JPanel panelTabla;

    /**
     * Constructor base. Inicializa el diseño general del panel de listado.
     * 
     * @param titulo Título que se mostrará en la parte superior del panel.
     */
    public PanelListadoBase(String titulo) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        panelTabla = new JPanel(new BorderLayout());
        modeloTabla = new DefaultTableModel();
        tabla = new JTable(modeloTabla);
        panelTabla.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);

        initBotones();
    }

    /**
     * Inicializa el botón de volver y lo agrega al panel inferior.
     */
    private void initBotones() {
        btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> cerrar());

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnVolver);
        add(panelBoton, BorderLayout.SOUTH);
    }

    /**
     * Cierra el panel actual y limpia el panel central.
     */
    protected void cerrar() {
        Container parent = this.getParent();
        if (parent instanceof JPanel) {
            parent.removeAll();
            parent.revalidate();
            parent.repaint();
        }
    }

    /**
     * Método abstracto que debe implementar cada panel para cargar sus datos.
     */
    protected abstract void cargarDatos();
}