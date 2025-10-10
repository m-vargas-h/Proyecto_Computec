package view;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Panel para visualizar y buscar usuarios registrados en el sistema.
 * Permite filtrar por nombre completo o parcial.
 * Solo accesible para usuarios con rol administrativo.
 * 
 * Hereda de PanelListadoBase para mantener consistencia visual y funcional.
 * 
 * @author Miguel Vargas
 */
public class UsuarioListPanel extends PanelListadoBase {

    private JTextField txtBuscar;
    private JButton btnBuscar;

    /**
     * Constructor principal del panel.
     * Inicializa la tabla, controles de búsqueda y carga inicial.
     */
    public UsuarioListPanel() {
        super("Listado de Usuarios");

        modeloTabla.setColumnIdentifiers(new String[] {
            "ID", "Nombre", "Usuario", "Rol"
        });

        initBusqueda();
        cargarDatos();
    }

    /**
     * Inicializa el panel de búsqueda por nombre.
     */
    private void initBusqueda() {
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(20);
        btnBuscar = new JButton("Buscar");

        panelBusqueda.add(new JLabel("Buscar por nombre:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        btnBuscar.addActionListener(e -> buscar());

        add(panelBusqueda, BorderLayout.NORTH);
    }

    /**
     * Carga todos los usuarios registrados en el sistema.
     */
    @Override
    protected void cargarDatos() {
        List<Usuario> usuarios = new UsuarioDAO().listarUsuarios();
        mostrar(usuarios);
    }

    /**
     * Realiza una búsqueda por nombre (completo o parcial).
     */
    private void buscar() {
        String filtro = txtBuscar.getText().trim();
        List<Usuario> resultados = new UsuarioDAO().buscarPorNombre(filtro);
        mostrar(resultados);
    }

    /**
     * Muestra los usuarios en la tabla.
     * 
     * @param usuarios Lista de usuarios a mostrar
     */
    private void mostrar(List<Usuario> usuarios) {
        modeloTabla.setRowCount(0);
        for (Usuario u : usuarios) {
            modeloTabla.addRow(new Object[] {
                u.getIdUsuario(),
                u.getNombre(),
                u.getUsuario(),
                u.getRol()
            });
        }
    }
}