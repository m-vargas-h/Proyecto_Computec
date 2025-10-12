package view;

import dao.UsuarioDAO;
import dao.VentaDAO;
import model.Venta;
import util.GeneradorReportePDFBox;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * Panel que muestra el reporte de ventas con filtros y resumen.
 * Incluye tabla de ventas filtradas y totales de ventas y recaudación.
 * 
 * @author Miguel Vargas
 */
public class ReporteVentasPanel extends PanelListadoBase {

    private JComboBox<String> comboVendedor;
    private JComboBox<String> comboTipoEquipo;
    private JDateChooser dateFechaDia;
    private JDateChooser dateDesde;
    private JDateChooser dateHasta;
    private JButton btnFiltrar;
    private JButton btnLimpiar;

    private JLabel lblTotalVentas;
    private JLabel lblTotalRecaudado;

    public ReporteVentasPanel() {
        super("Reporte de Ventas");

        initFiltros();
        initResumen();
        cargarDatos(); // carga inicial sin filtros
    }

    /**
     * Inicializa los filtros de búsqueda.
     */
    private void initFiltros() {
        JPanel panelFiltros = new JPanel(new GridLayout(2, 5, 10, 10));

        comboVendedor = new JComboBox<>();
        comboTipoEquipo = new JComboBox<>(new String[] { "Todos", "Desktop", "Laptop" });
        dateFechaDia = new JDateChooser();
        dateDesde = new JDateChooser();
        dateHasta = new JDateChooser();
        btnFiltrar = new JButton("Filtrar");
        btnLimpiar = new JButton("Limpiar");

        panelFiltros.add(new JLabel("Vendedor:"));
        panelFiltros.add(comboVendedor);
        panelFiltros.add(new JLabel("Tipo de equipo:"));
        panelFiltros.add(comboTipoEquipo);
        panelFiltros.add(new JLabel("Fecha puntual:"));
        panelFiltros.add(dateFechaDia);
        panelFiltros.add(new JLabel("Desde:"));
        panelFiltros.add(dateDesde);
        panelFiltros.add(new JLabel("Hasta:"));
        panelFiltros.add(dateHasta);

        btnFiltrar.addActionListener(e -> cargarDatos());
        btnLimpiar.addActionListener(e -> limpiarFiltros());

        JButton btnPDF = new JButton("Exportar PDF");
        btnPDF.addActionListener(e -> {
            String vendedor = (String) comboVendedor.getSelectedItem();
            String tipoEquipo = (String) comboTipoEquipo.getSelectedItem();
            String fechaDia = dateFechaDia.getDate() != null
                ? new SimpleDateFormat("yyyy-MM-dd").format(dateFechaDia.getDate())
                : "";
            String desde = dateDesde.getDate() != null
                ? new SimpleDateFormat("yyyy-MM-dd").format(dateDesde.getDate())
                : "";
            String hasta = dateHasta.getDate() != null
                ? new SimpleDateFormat("yyyy-MM-dd").format(dateHasta.getDate())
                : "";

            GeneradorReportePDFBox.guardar(modeloTabla, lblTotalVentas.getText(), lblTotalRecaudado.getText(),
                vendedor, tipoEquipo, fechaDia, desde, hasta);
        });


        JPanel contenedorFiltros = new JPanel(new BorderLayout());
        contenedorFiltros.add(panelFiltros, BorderLayout.CENTER);
        contenedorFiltros.add(btnFiltrar, BorderLayout.SOUTH);

        JPanel contenedorBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        contenedorBotones.add(btnFiltrar);
        contenedorBotones.add(btnLimpiar);
        contenedorBotones.add(btnPDF);

        contenedorFiltros.add(contenedorBotones, BorderLayout.SOUTH);

        add(contenedorFiltros, BorderLayout.NORTH);

        // Cargar vendedores
        List<String> vendedores = new UsuarioDAO().listarVendedores();
        comboVendedor.addItem("Todos");
        for (String v : vendedores) {
            comboVendedor.addItem(v);
        }
    }

    /**
     * Inicializa las etiquetas de resumen de totales.
     */
    private void initResumen() {
        lblTotalVentas = new JLabel("Ventas realizadas: -");
        lblTotalRecaudado = new JLabel("Monto total recaudado: -");

        lblTotalVentas.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalRecaudado.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel panelResumen = new JPanel(new GridLayout(1, 2, 20, 10));
        panelResumen.add(lblTotalVentas);
        panelResumen.add(lblTotalRecaudado);

        add(panelResumen, BorderLayout.SOUTH);
    }

    /**
     * Carga los datos filtrados en la tabla y actualiza el resumen.
     */
    @Override
    protected void cargarDatos() {
        String vendedor = (String) comboVendedor.getSelectedItem();
        String tipoEquipo = (String) comboTipoEquipo.getSelectedItem();
        String fechaDia = dateFechaDia.getDate() != null
            ? new SimpleDateFormat("yyyy-MM-dd").format(dateFechaDia.getDate())
            : "";

        String desde = dateDesde.getDate() != null
            ? new SimpleDateFormat("yyyy-MM-dd").format(dateDesde.getDate())
            : "";

        String hasta = dateHasta.getDate() != null
            ? new SimpleDateFormat("yyyy-MM-dd").format(dateHasta.getDate())
            : "";

        VentaDAO dao = new VentaDAO();
        List<Venta> ventas = dao.filtrarVentas(vendedor, tipoEquipo, fechaDia, desde, hasta);

        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(new String[] {
            "ID", "Fecha", "Cliente", "Correo", "Teléfono",
            "Equipo", "Tipo", "Precio", "Vendedor"
        });

        for (Venta v : ventas) {
            modeloTabla.addRow(new Object[] {
                v.getIdVenta(),
                v.getFechaVenta(),
                v.getNombreCliente(),
                v.getCorreoCliente(),
                v.getTelefonoCliente(),
                v.getModeloEquipo(),
                v.getTipoEquipo(),
                "$" + v.getPrecioEquipo(),
                v.getNombreVendedor()
            });
        }

        // Actualizar resumen
        Map<String, Object> resumen = dao.obtenerResumenFiltrado(vendedor, tipoEquipo, fechaDia, desde, hasta);
        lblTotalVentas.setText("Ventas realizadas: " + resumen.get("totalVentas"));
        lblTotalRecaudado.setText("Monto total recaudado: $" + resumen.get("totalRecaudado"));
    }

    private void limpiarFiltros() {
        comboVendedor.setSelectedIndex(0);
        comboTipoEquipo.setSelectedIndex(0);

        dateFechaDia.setDate(null);
        dateDesde.setDate(null);
        dateHasta.setDate(null);

        cargarDatos(); // recarga sin filtros
    }
}