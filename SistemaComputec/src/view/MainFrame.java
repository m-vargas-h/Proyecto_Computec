package view;

import model.Usuario;

import java.awt.BorderLayout;
import javax.swing.*;

/**
 * Ventana principal del sistema.
 * Muestra opciones según el rol del usuario autenticado.
 * 
 * @author Miguel Vargas
 */
public class MainFrame extends JFrame {

    private Usuario usuarioActivo;
    private JPanel panelCentral;

    public MainFrame(Usuario usuario) {
        this.usuarioActivo = usuario;

        setTitle("Sistema de Gestión - Rol: " + usuario.getRol());
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initMenu();
    }

    /**
     * Inicializa el menú principal según el rol del usuario.
     */
    private void initMenu() {
        panelCentral = new JPanel(new BorderLayout());
        add(panelCentral, BorderLayout.CENTER);
        cargarFormulario(new PanelBienvenida(usuarioActivo));

        JMenuBar menuBar = new JMenuBar();

        JMenu menuClientes = new JMenu("Clientes");
        JMenu menuEquipos = new JMenu("Equipos");
        JMenu menuVentas = new JMenu("Ventas");
        JMenu menuUsuarios = new JMenu("Usuarios");
        JMenu menuSalir = new JMenu("Salir");

        JMenuItem itemAgregarCliente = new JMenuItem("Agregar Cliente");
        itemAgregarCliente.addActionListener(e -> cargarFormulario(new ClienteForm()));

        JMenuItem itemListarClientes = new JMenuItem("Listar Clientes");
        itemListarClientes.addActionListener(e -> cargarFormulario(new ClienteListPanel()));

        menuClientes.add(itemAgregarCliente);
        menuClientes.add(itemListarClientes);

        if (usuarioActivo.getRol().equals("administrativo")) {
            JMenuItem itemAgregarEquipo = new JMenuItem("Agregar Equipo");
            itemAgregarEquipo.addActionListener(e -> cargarFormulario(new EquipoForm()));
            menuEquipos.add(itemAgregarEquipo);

            JMenuItem itemListarEquipos = new JMenuItem("Listar Equipos");
            itemListarEquipos.addActionListener(e -> cargarFormulario(new EquipoListPanel()));
            menuEquipos.add(itemListarEquipos);
            
            JMenuItem itemAgregarUsuario = new JMenuItem("Agregar Usuario");
            itemAgregarUsuario.addActionListener(e -> cargarFormulario(new UsuarioForm()));

            JMenuItem itemListarUsuarios = new JMenuItem("Listar Usuarios");
            itemListarUsuarios.addActionListener(e -> cargarFormulario(new UsuarioListPanel()));

            menuUsuarios.add(itemAgregarUsuario);
            menuUsuarios.add(itemListarUsuarios);
        }

        if (usuarioActivo.getRol().equals("vendedor") || usuarioActivo.getRol().equals("administrativo")) {
            JMenuItem itemRegistrarVenta = new JMenuItem("Registrar Venta");
            itemRegistrarVenta.addActionListener(e -> cargarFormulario(new VentaForm(usuarioActivo)));
            menuVentas.add(itemRegistrarVenta);

            JMenuItem itemHistorialVentas = new JMenuItem("Historial de Ventas");
            itemHistorialVentas.addActionListener(e -> cargarFormulario(new VentaListPanel(usuarioActivo)));
            menuVentas.add(itemHistorialVentas);
        }

        if (usuarioActivo.getRol().equals("administrativo")) {
            JMenuItem itemReporteVentas = new JMenuItem("Reporte de Ventas");
            itemReporteVentas.addActionListener(e -> cargarFormulario(new ReporteVentasPanel()));
            menuVentas.add(itemReporteVentas);
        }

        // Cierre de sesión
        JMenuItem itemCerrarSesion = new JMenuItem("Cerrar sesión");
        itemCerrarSesion.addActionListener(e -> cerrarSesion());
        menuSalir.add(itemCerrarSesion);

        JMenuItem itemSalirSistema = new JMenuItem("Salir del sistema");
        itemSalirSistema.addActionListener(e -> salirDelSistema());
        menuSalir.add(itemSalirSistema);


        menuBar.add(menuClientes);
        if (usuarioActivo.getRol().equals("administrativo")) {
            menuBar.add(menuEquipos);
            menuBar.add(menuUsuarios);
        }
        if (usuarioActivo.getRol().equals("vendedor") || usuarioActivo.getRol().equals("administrativo")) {
            menuBar.add(menuVentas);
        }
        menuBar.add(menuSalir);

        setJMenuBar(menuBar);
    }

    /**
     * Cierra la sesión actual y vuelve al LoginFrame.
     */
    private void cerrarSesion() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas cerrar sesión?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose(); // Cierra el MainFrame
            SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true)); // Lanza el login
        }
    }

    /**
     * Cierra completamente la aplicación.
     */
    private void salirDelSistema() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas salir del sistema?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Carga un nuevo formulario en el panel central del MainFrame.
     * 
     * @param panel El formulario o panel que se desea mostrar.
     */
    private void cargarFormulario(JPanel panel) {
        panelCentral.removeAll();
        panelCentral.add(panel, BorderLayout.CENTER);
        panelCentral.revalidate();
        panelCentral.repaint();
    }
}