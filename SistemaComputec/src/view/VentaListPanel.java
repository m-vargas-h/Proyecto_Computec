package view;

import dao.UsuarioDAO;
import dao.VentaDAO;
import model.Usuario;
import model.Venta;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Panel para visualizar el historial de ventas.
 * Muestra todas las ventas si el usuario es administrativo,
 * o solo las propias si es vendedor.
 * Permite filtrar por vendedor, tipo de equipo, fecha específica y rango de fechas.
 * 
 * @author Miguel Vargas
 */
public class VentaListPanel extends JPanel {

    private Usuario usuarioActivo;
    private JTable tablaVentas;
    private DefaultTableModel modeloTabla;

    private JComboBox<String> comboVendedor;
    private JComboBox<String> comboTipoEquipo;
    private JDateChooser dateDia;
    private JDateChooser dateInicio;
    private JDateChooser dateFin;
    private JButton btnFiltrar, btnLimpiar;

    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");

    public VentaListPanel(Usuario usuarioActivo) {
        this.usuarioActivo = usuarioActivo;
        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel();
        tablaVentas = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaVentas);

        modeloTabla.setColumnIdentifiers(new String[] {
            "ID", "Cliente", "Correo", "Teléfono", "Modelo", "Tipo", "Precio", "Vendedor", "Fecha"
        });

        add(scroll, BorderLayout.CENTER);

        if (usuarioActivo.getRol().equals("administrativo")) {
            add(crearPanelFiltros(), BorderLayout.NORTH);
        }

        cargarVentasIniciales();
    }

    private JPanel crearPanelFiltros() {
        JPanel panelFiltros = new JPanel(new GridLayout(2, 5, 10, 5));

        comboVendedor = new JComboBox<>();
        comboTipoEquipo = new JComboBox<>(new String[] { "Todos", "Desktop", "Laptop" });
        dateDia = new JDateChooser();
        dateInicio = new JDateChooser();
        dateFin = new JDateChooser();
        btnFiltrar = new JButton("Filtrar");
        btnLimpiar = new JButton("Limpiar");

        panelFiltros.add(new JLabel("Vendedor:"));
        panelFiltros.add(comboVendedor);
        panelFiltros.add(new JLabel("Tipo de equipo:"));
        panelFiltros.add(comboTipoEquipo);
        panelFiltros.add(new JLabel("Fecha específica:"));
        panelFiltros.add(dateDia);
        panelFiltros.add(new JLabel("Desde:"));
        panelFiltros.add(dateInicio);
        panelFiltros.add(new JLabel("Hasta:"));
        panelFiltros.add(dateFin);
        panelFiltros.add(new JLabel(""));
        panelFiltros.add(btnFiltrar);
        panelFiltros.add(btnLimpiar);

        btnFiltrar.addActionListener(e -> aplicarFiltros());

        btnLimpiar.addActionListener(e -> {
            comboVendedor.setSelectedIndex(0);
            comboTipoEquipo.setSelectedIndex(0);
            dateDia.setDate(null);
            dateInicio.setDate(null);
            dateFin.setDate(null);
            cargarVentasIniciales();
        });

        cargarVendedores();

        return panelFiltros;
    }

    private void cargarVendedores() {
        UsuarioDAO dao = new UsuarioDAO();
        comboVendedor.addItem("Todos");
        for (String vendedor : dao.listarVendedores()) {
            comboVendedor.addItem(vendedor);
        }
    }

    private void cargarVentasIniciales() {
        VentaDAO dao = new VentaDAO();
        List<Venta> ventas;

        if (usuarioActivo.getRol().equals("vendedor")) {
            ventas = dao.listarVentasPorVendedor(usuarioActivo.getUsuario());
        } else {
            ventas = dao.filtrarVentas("Todos", "Todos", "", "", "");
        }

        mostrarVentas(ventas);
    }

    private void aplicarFiltros() {
        String vendedor = comboVendedor.getSelectedItem().toString();
        String tipo = comboTipoEquipo.getSelectedItem().toString();

        String fechaDia = (dateDia.getDate() != null) ? formatoFecha.format(dateDia.getDate()) : "";
        String desde = (dateInicio.getDate() != null) ? formatoFecha.format(dateInicio.getDate()) : "";
        String hasta = (dateFin.getDate() != null) ? formatoFecha.format(dateFin.getDate()) : "";

        VentaDAO dao = new VentaDAO();
        List<Venta> filtradas = dao.filtrarVentas(vendedor, tipo, fechaDia, desde, hasta);
        mostrarVentas(filtradas);
    }

    private void mostrarVentas(List<Venta> ventas) {
        modeloTabla.setRowCount(0);
        for (Venta v : ventas) {
            modeloTabla.addRow(new Object[] {
                v.getIdVenta(),
                v.getNombreCliente(),
                v.getCorreoCliente(),
                v.getTelefonoCliente(),
                v.getModeloEquipo(),
                v.getTipoEquipo(),
                "$" + v.getPrecioEquipo(),
                v.getNombreVendedor(),
                v.getFechaVenta().toString()
            });
        }
    }
}