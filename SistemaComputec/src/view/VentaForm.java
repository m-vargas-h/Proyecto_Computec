package view;

import dao.ClienteDAO;
import dao.EquipoDAO;
import dao.VentaDAO;
import model.Cliente;
import model.Equipo;
import model.Usuario;
import model.Venta;
import util.Mensajes;
import decorator.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Formulario para registrar una venta de equipo.
 * Permite buscar cliente por RUT, seleccionar equipo y registrar la venta.
 * Si el cliente no existe, permite registrarlo en el momento.
 * 
 * @author Miguel Vargas
 */
public class VentaForm extends FormularioBase {

    private Usuario usuarioActivo;
    private JTextField txtRutCliente;
    private JLabel lblNombreCliente, lblCorreoCliente, lblTelefonoCliente;
    private JComboBox<Equipo> comboEquipos;
    private JLabel lblPrecioEquipo;
    private JButton btnBuscarCliente;
    private JCheckBox chkEstudiante;
    private JLabel lblMontoFinal;
    private Cliente clienteSeleccionado;

    /**
     * Constructor principal del formulario de ventas.
     * 
     * @param usuarioActivo Usuario que registra la venta
     */
    public VentaForm(Usuario usuarioActivo) {
        super("Registrar Venta");
        this.usuarioActivo = usuarioActivo;

        txtRutCliente = new JTextField();
        lblNombreCliente = new JLabel("-");
        lblCorreoCliente = new JLabel("-");
        lblTelefonoCliente = new JLabel("-");

        comboEquipos = new JComboBox<>();
        lblPrecioEquipo = new JLabel("-");

        btnBuscarCliente = new JButton("Buscar Cliente");

        // Campos cliente
        panelCampos.add(new JLabel("RUT Cliente:")); panelCampos.add(txtRutCliente);
        panelCampos.add(new JLabel("")); panelCampos.add(btnBuscarCliente);
        panelCampos.add(new JLabel("Nombre:")); panelCampos.add(lblNombreCliente);
        panelCampos.add(new JLabel("Correo:")); panelCampos.add(lblCorreoCliente);
        panelCampos.add(new JLabel("Teléfono:")); panelCampos.add(lblTelefonoCliente);

        // Campos equipo
        panelCampos.add(new JLabel("Equipo:")); panelCampos.add(comboEquipos);
        panelCampos.add(new JLabel("Precio:")); panelCampos.add(lblPrecioEquipo);

        // Descuento estudiante
        chkEstudiante = new JCheckBox("Aplicar descuento estudiante (15%)");
        panelCampos.add(new JLabel(""));
        panelCampos.add(chkEstudiante);

        // Monto final 
        lblMontoFinal = new JLabel("-");
        panelCampos.add(new JLabel("Monto final:"));
        panelCampos.add(lblMontoFinal);

        cargarEquiposDisponibles();

        comboEquipos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Equipo) {
                    setText(((Equipo) value).getModelo());
                }
                return this;
            }
        });

        comboEquipos.addActionListener(e -> {
            Equipo seleccionado = (Equipo) comboEquipos.getSelectedItem();
            if (seleccionado != null) {
                lblPrecioEquipo.setText("$" + seleccionado.getPrecio());

                // Calcular monto final con descuento si está marcado
                double precioBase = seleccionado.getPrecio();
                Descuento descuento = new SinDescuento();
                if (chkEstudiante.isSelected()) {
                    descuento = new DescuentoEstudiante(descuento);
                }
                double precioFinal = descuento.aplicar(precioBase, seleccionado);
                lblMontoFinal.setText("$" + precioFinal);
            } else {
                lblPrecioEquipo.setText("-");
                lblMontoFinal.setText("-");
            }
        });

        chkEstudiante.addItemListener(e -> {
            Equipo seleccionado = (Equipo) comboEquipos.getSelectedItem();
            if (seleccionado != null) {
                double precioBase = seleccionado.getPrecio();
                Descuento descuento = new SinDescuento();
                if (chkEstudiante.isSelected()) {
                    descuento = new DescuentoEstudiante(descuento);
                }
                double precioFinal = descuento.aplicar(precioBase, seleccionado);
                lblMontoFinal.setText("$" + precioFinal);
            }
        });

        btnGuardar.setText("Confirmar");
        btnBuscarCliente.addActionListener(this::buscarCliente);
    }

    /**
     * Carga los equipos disponibles desde la base de datos al combo.
     */
    private void cargarEquiposDisponibles() {
        List<Equipo> equipos = new EquipoDAO().listarEquipos();
        comboEquipos.removeAllItems();
        for (Equipo eq : equipos) {
            comboEquipos.addItem(eq);
        }
    }

    /**
     * Busca el cliente por RUT y actualiza los campos.
     * Si no existe, ofrece registrarlo.
     * 
     * @param e Evento de acción del botón
     */
    private void buscarCliente(ActionEvent e) {
        String rut = txtRutCliente.getText().trim();
        if (rut.isEmpty()) {
            Mensajes.error("Ingresa el RUT del cliente.");
            return;
        }

        ClienteDAO dao = new ClienteDAO();
        clienteSeleccionado = dao.buscarClientePorRut(rut);

        if (clienteSeleccionado != null) {
            lblNombreCliente.setText(clienteSeleccionado.getNombreCompleto());
            lblCorreoCliente.setText(clienteSeleccionado.getCorreo());
            lblTelefonoCliente.setText(clienteSeleccionado.getTelefono());
        } else {
            int opcion = JOptionPane.showConfirmDialog(this,
                "El cliente no existe. ¿Deseas registrarlo ahora?",
                "Cliente no encontrado",
                JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) {
                // Crear formulario de cliente
                ClienteForm form = new ClienteForm();

                // Crear ventana modal
                JDialog dialogo = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Registrar Cliente", true);
                dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                dialogo.setContentPane(form);
                dialogo.pack();
                dialogo.setLocationRelativeTo(this);
                dialogo.setVisible(true); // espera hasta que se cierre

                // Reintenta buscar el cliente por RUT
                clienteSeleccionado = dao.buscarClientePorRut(rut);

                if (clienteSeleccionado != null) {
                    lblNombreCliente.setText(clienteSeleccionado.getNombreCompleto());
                    lblCorreoCliente.setText(clienteSeleccionado.getCorreo());
                    lblTelefonoCliente.setText(clienteSeleccionado.getTelefono());
                    Mensajes.exito("Cliente registrado y seleccionado.");
                } else {
                    Mensajes.advertencia("No se pudo recuperar el cliente recién creado.");
                }
            }
        }
    }

    /**
     * Guarda la venta en la base de datos.
     */
    @Override
    protected void guardar() {
        if (clienteSeleccionado == null) {
            Mensajes.error("Debes buscar y seleccionar un cliente válido.");
            return;
        }

        Equipo equipo = (Equipo) comboEquipos.getSelectedItem();
        if (equipo == null) {
            Mensajes.error("Selecciona un equipo para la venta.");
            return;
        }

        // Validación de stock
        EquipoDAO equipoDAO = new EquipoDAO();
        if (!equipoDAO.tieneStockDisponible(equipo.getIdEquipo())) {
            Mensajes.advertencia("El equipo seleccionado no tiene stock disponible.");
            return;
        }

        // Cálculo de precio con descuento
        double precioBase = equipo.getPrecio();
        Descuento descuento = new SinDescuento();

        if (chkEstudiante.isSelected()) {
            descuento = new DescuentoEstudiante(descuento);
        }

        double precioFinal = descuento.aplicar(precioBase, equipo);

        // Registrar la venta
        Venta venta = new Venta();
        venta.setRutCliente(clienteSeleccionado.getRut());
        venta.setIdEquipo(equipo.getIdEquipo());
        venta.setIdVendedor(usuarioActivo.getIdUsuario());
        venta.setFechaVenta(LocalDateTime.now());
        venta.setMontoVenta(BigDecimal.valueOf(precioFinal));

        boolean exito = new VentaDAO().insertarVenta(venta);
        if (exito) {
            equipoDAO.descontarStock(equipo.getIdEquipo()); // Descuento de stock
            Mensajes.exito("Venta registrada correctamente.");
            cargarEquiposDisponibles();
            limpiar();
        } else {
            Mensajes.error("Error al registrar la venta.");
        }
    }

    /**
     * Limpia los campos del formulario.
     */
    @Override
    protected void limpiar() {
        txtRutCliente.setText("");
        lblNombreCliente.setText("-");
        lblCorreoCliente.setText("-");
        lblTelefonoCliente.setText("-");
        comboEquipos.setSelectedIndex(-1);
        lblPrecioEquipo.setText("-");
        clienteSeleccionado = null;
        chkEstudiante.setSelected(false);
    }
}