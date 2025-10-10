package view;

import dao.EquipoDAO;
import model.Equipo;
import model.EquipoDesktop;
import model.EquipoLaptop;
import model.FactorForma;
import util.Mensajes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel para visualizar la lista de equipos registrados.
 * Muestra dos tablas separadas: una para desktops y otra para laptops.
 * Permite actualizar los datos y editar el equipo seleccionado.
 * 
 * @author Miguel Vargas
 */
public class EquipoListPanel extends JPanel {

    private JTable tablaDesktop;
    private JTable tablaLaptop;
    private DefaultTableModel modeloDesktop;
    private DefaultTableModel modeloLaptop;

    private JButton btnActualizar;
    private JButton btnEditarDesktop;
    private JButton btnEditarLaptop;

    /**
     * Constructor del panel. Inicializa tablas y botones.
     */
    public EquipoListPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Listado de Equipos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        modeloDesktop = new DefaultTableModel();
        modeloLaptop = new DefaultTableModel();

        modeloDesktop.setColumnIdentifiers(new String[] {
            "ID", "Modelo", "Stock", "CPU", "Disco", "Unidad", "RAM", "Precio", "Fuente", "Forma"
        });

        modeloLaptop.setColumnIdentifiers(new String[] {
            "ID", "Modelo", "Stock", "CPU", "Disco", "Unidad", "RAM", "Precio", "Pantalla", "Touch", "USB"
        });

        tablaDesktop = new JTable(modeloDesktop);
        tablaLaptop = new JTable(modeloLaptop);

        JPanel panelTablas = new JPanel(new GridLayout(2, 1, 10, 10));
        panelTablas.add(new JScrollPane(tablaDesktop));
        panelTablas.add(new JScrollPane(tablaLaptop));
        add(panelTablas, BorderLayout.CENTER);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos());

        btnEditarDesktop = new JButton("Editar Desktop");
        btnEditarDesktop.addActionListener(e -> editarDesktopSeleccionado());

        btnEditarLaptop = new JButton("Editar Laptop");
        btnEditarLaptop.addActionListener(e -> editarLaptopSeleccionado());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEditarDesktop);
        panelBotones.add(btnEditarLaptop);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatos();
    }

    /**
     * Carga los equipos desde la base de datos y los separa por tipo.
     */
    private void cargarDatos() {
        modeloDesktop.setRowCount(0);
        modeloLaptop.setRowCount(0);

        List<Equipo> lista = new EquipoDAO().listarEquipos();

        for (Equipo eq : lista) {
            if (eq instanceof EquipoDesktop d) {
                modeloDesktop.addRow(new Object[] {
                    d.getIdEquipo(), d.getModelo(), d.getStock(), d.getCpu(), d.getDisco(), d.getUnidadDisco(),
                    d.getRamGb(), d.getPrecio(), d.getPotenciaFuente(), d.getFactorForma()
                });
            } else if (eq instanceof EquipoLaptop l) {
                modeloLaptop.addRow(new Object[] {
                    l.getIdEquipo(), l.getModelo(), l.getStock(), l.getCpu(), l.getDisco(), l.getUnidadDisco(),
                    l.getRamGb(), l.getPrecio(), l.getPantallaPulgadas(),
                    l.isTouch() ? "Sí" : "No", l.getPuertosUsb()
                });
            }
        }
    }

    /**
     * Edita el equipo desktop seleccionado.
     */
    private void editarDesktopSeleccionado() {
        int fila = tablaDesktop.getSelectedRow();
        if (fila == -1) {
            Mensajes.advertencia("Selecciona un equipo desktop para editar.");
            return;
        }

        EquipoDesktop desktop = new EquipoDesktop();
        desktop.setIdEquipo((int) modeloDesktop.getValueAt(fila, 0));
        desktop.setModelo(modeloDesktop.getValueAt(fila, 1).toString());
        desktop.setStock(Integer.parseInt(modeloDesktop.getValueAt(fila, 2).toString()));
        desktop.setCpu(modeloDesktop.getValueAt(fila, 3).toString());
        desktop.setDisco(Integer.parseInt(modeloDesktop.getValueAt(fila, 4).toString()));
        desktop.setUnidadDisco(modeloDesktop.getValueAt(fila, 5).toString());
        desktop.setRamGb(Integer.parseInt(modeloDesktop.getValueAt(fila, 6).toString()));
        desktop.setPrecio(Double.parseDouble(modeloDesktop.getValueAt(fila, 7).toString()));
        desktop.setPotenciaFuente(modeloDesktop.getValueAt(fila, 8).toString());

        // Conversión de texto a enum FactorForma
        String formaTexto = modeloDesktop.getValueAt(fila, 9).toString();
        FactorForma forma = FactorForma.valueOf(formaTexto.toUpperCase());
        desktop.setFactorForma(forma);

        desktop.setTipo("desktop");

        Container parent = this.getParent();
        if (parent instanceof JPanel) {
            parent.removeAll();
            parent.add(new EquipoEditForm(desktop), BorderLayout.CENTER);
            parent.revalidate();
            parent.repaint();
        }
    }

    /**
     * Edita el equipo laptop seleccionado.
     */
    private void editarLaptopSeleccionado() {
        int fila = tablaLaptop.getSelectedRow();
        if (fila == -1) {
            Mensajes.advertencia("Selecciona un equipo laptop para editar.");
            return;
        }

        EquipoLaptop laptop = new EquipoLaptop();
        laptop.setIdEquipo((int) modeloLaptop.getValueAt(fila, 0));
        laptop.setModelo(modeloLaptop.getValueAt(fila, 1).toString());
        laptop.setStock(Integer.parseInt(modeloLaptop.getValueAt(fila, 2).toString()));
        laptop.setCpu(modeloLaptop.getValueAt(fila, 3).toString());
        laptop.setDisco(Integer.parseInt(modeloLaptop.getValueAt(fila, 4).toString()));
        laptop.setUnidadDisco(modeloLaptop.getValueAt(fila, 5).toString());
        laptop.setRamGb(Integer.parseInt(modeloLaptop.getValueAt(fila, 6).toString()));
        laptop.setPrecio(Double.parseDouble(modeloLaptop.getValueAt(fila, 7).toString()));
        laptop.setPantallaPulgadas(Double.parseDouble(modeloLaptop.getValueAt(fila, 8).toString()));
        laptop.setTouch("Sí".equals(modeloLaptop.getValueAt(fila, 9).toString()));
        laptop.setPuertosUsb(Integer.parseInt(modeloLaptop.getValueAt(fila, 10).toString()));
        laptop.setTipo("laptop");

        Container parent = this.getParent();
        if (parent instanceof JPanel) {
            parent.removeAll();
            parent.add(new EquipoEditForm(laptop), BorderLayout.CENTER);
            parent.revalidate();
            parent.repaint();
        }
    }
}