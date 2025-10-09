package view;

import dao.ClienteDAO;
import model.Cliente;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Container;
import java.util.List;

/**
 * Panel para visualizar la lista de clientes registrados en el sistema.
 * Hereda de PanelListadoBase para mantener estética y estructura común.
 * Muestra los datos en una tabla y permite actualizar la información desde la base de datos.
 * 
 * @author Miguel Vargas
 */
public class ClienteListPanel extends PanelListadoBase {

    private JButton btnActualizar;
    private JPanel panelSuperior;

    /**
     * Constructor del panel. Inicializa la tabla y el botón de actualización.
     */
    public ClienteListPanel() {
        super("Listado de Clientes");

        modeloTabla.setColumnIdentifiers(new String[] {
            "RUT", "Nombre", "Dirección", "Comuna", "Correo", "Teléfono"
        });

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos());

        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editarClienteSeleccionado());

        panelSuperior = new JPanel();
        panelSuperior.add(btnActualizar);
        panelSuperior.add(btnEditar);
        add(panelSuperior, BorderLayout.NORTH);

        cargarDatos();
    }

    /**
     * Carga los clientes desde la base de datos y los muestra en la tabla.
     */
    @Override
    protected void cargarDatos() {
        modeloTabla.setRowCount(0); // Limpiar tabla
        List<Cliente> lista = new ClienteDAO().listarClientes();

        for (Cliente c : lista) {
            modeloTabla.addRow(new Object[] {
                c.getRut(),
                c.getNombreCompleto(),
                c.getDireccion(),
                c.getComuna(),
                c.getCorreo(),
                c.getTelefono()
            });
        }
    }

    private void editarClienteSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente para editar.", 
                                        "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = new Cliente(
            modeloTabla.getValueAt(fila, 0).toString(), // RUT
            modeloTabla.getValueAt(fila, 1).toString(), // Nombre
            modeloTabla.getValueAt(fila, 2).toString(), // Dirección
            modeloTabla.getValueAt(fila, 3).toString(), // Comuna
            modeloTabla.getValueAt(fila, 4).toString(), // Correo
            modeloTabla.getValueAt(fila, 5).toString()  // Teléfono
        );

        Container parent = this.getParent();
        if (parent instanceof JPanel) {
            parent.removeAll();
            parent.add(new ClienteEditForm(cliente), BorderLayout.CENTER);
            parent.revalidate();
            parent.repaint();
        }
    }
}