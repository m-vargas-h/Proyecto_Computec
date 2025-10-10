package view;

import dao.EquipoDAO;
import model.Equipo;
import model.EquipoDesktop;
import model.EquipoLaptop;
import model.FactorForma;
import util.Mensajes;

import javax.swing.*;

/**
 * Formulario para registrar nuevos equipos en el sistema.
 * Muestra campos comunes y específicos según el tipo de equipo (desktop o laptop).
 * Hereda de FormularioBase para mantener estructura visual y lógica de guardado.
 * 
 * @author Miguel Vargas
 */
public class EquipoForm extends FormularioBase {

    private JTextField txtModelo, txtStock, txtCpu, txtDisco, txtUnidadDisco, txtRam, txtPrecio;
    private JComboBox<String> comboTipo;

    // Campos específicos para desktop
    private JTextField txtPotenciaFuente;
    private JComboBox<FactorForma> comboFactorForma;

    // Campos específicos para laptop
    private JTextField txtPantalla;
    private JCheckBox chkTouch;
    private JTextField txtPuertosUsb;

    /**
     * Constructor del formulario. Inicializa campos comunes y específicos.
     */
    public EquipoForm() {
        super("Registro de Equipo");

        txtModelo = new JTextField();
        txtStock = new JTextField();
        txtCpu = new JTextField();
        txtDisco = new JTextField();
        txtUnidadDisco = new JTextField();
        txtRam = new JTextField();
        txtPrecio = new JTextField();

        comboTipo = new JComboBox<>(new String[] { "desktop", "laptop" });
        comboTipo.addActionListener(e -> actualizarCamposTipo());

        txtPotenciaFuente = new JTextField();
        comboFactorForma = new JComboBox<>(FactorForma.values());

        txtPantalla = new JTextField();
        chkTouch = new JCheckBox("Pantalla táctil");
        txtPuertosUsb = new JTextField();

        // Campos comunes
        panelCampos.add(new JLabel("Modelo:"));
        panelCampos.add(txtModelo);
        panelCampos.add(new JLabel("Stock inicial:"));
        panelCampos.add(txtStock);
        panelCampos.add(new JLabel("CPU:"));
        panelCampos.add(txtCpu);
        panelCampos.add(new JLabel("Disco (número):"));
        panelCampos.add(txtDisco);
        panelCampos.add(new JLabel("Unidad de disco (GB/TB):"));
        panelCampos.add(txtUnidadDisco);
        panelCampos.add(new JLabel("RAM (GB):"));
        panelCampos.add(txtRam);
        panelCampos.add(new JLabel("Precio:"));
        panelCampos.add(txtPrecio);
        panelCampos.add(new JLabel("Tipo de equipo:"));
        panelCampos.add(comboTipo);

        // Campos condicionales (siempre visibles, pero habilitados según tipo)
        panelCampos.add(new JLabel("Potencia fuente:"));
        panelCampos.add(txtPotenciaFuente);
        panelCampos.add(new JLabel("Factor de forma:"));
        panelCampos.add(comboFactorForma);
        panelCampos.add(new JLabel("Pantalla (pulgadas):"));
        panelCampos.add(txtPantalla);
        panelCampos.add(new JLabel("Pantalla táctil:"));
        panelCampos.add(chkTouch);
        panelCampos.add(new JLabel("Puertos USB:"));
        panelCampos.add(txtPuertosUsb);

        actualizarCamposTipo();
    }

    /**
     * Habilita o deshabilita campos según el tipo de equipo seleccionado.
     */
    private void actualizarCamposTipo() {
        String tipo = (String) comboTipo.getSelectedItem();
        boolean esDesktop = "desktop".equalsIgnoreCase(tipo);

        // Desktop
        txtPotenciaFuente.setEnabled(esDesktop);
        comboFactorForma.setEnabled(esDesktop);

        // Laptop
        txtPantalla.setEnabled(!esDesktop);
        chkTouch.setEnabled(!esDesktop);
        txtPuertosUsb.setEnabled(!esDesktop);
    }

    /**
     * Guarda el equipo en la base de datos tras validar los campos.
     * Muestra mensajes de éxito o error según corresponda.
     */
    @Override
    protected void guardar() {
        String modelo = txtModelo.getText().trim();
        String cpu = txtCpu.getText().trim();
        String unidadDisco = txtUnidadDisco.getText().trim();
        String tipo = (String) comboTipo.getSelectedItem();

        if (modelo.isEmpty() || cpu.isEmpty() || txtDisco.getText().trim().isEmpty()
            || unidadDisco.isEmpty() || txtRam.getText().trim().isEmpty()
            || txtPrecio.getText().trim().isEmpty() || txtStock.getText().trim().isEmpty()) {
            Mensajes.error("Completa todos los campos obligatorios.");
            return;
        }

        try {
            int disco = Integer.parseInt(txtDisco.getText().trim());
            int ramGb = Integer.parseInt(txtRam.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            if (stock < 0) throw new NumberFormatException();

            Equipo equipo;

            if ("desktop".equalsIgnoreCase(tipo)) {
                EquipoDesktop desktop = new EquipoDesktop();
                desktop.setPotenciaFuente(txtPotenciaFuente.getText().trim());
                FactorForma forma = (FactorForma) comboFactorForma.getSelectedItem();
                desktop.setFactorForma(forma);
                equipo = desktop;
            } else {
                EquipoLaptop laptop = new EquipoLaptop();
                laptop.setPantallaPulgadas(Double.parseDouble(txtPantalla.getText().trim()));
                laptop.setTouch(chkTouch.isSelected());
                laptop.setPuertosUsb(Integer.parseInt(txtPuertosUsb.getText().trim()));
                equipo = laptop;
            }

            equipo.setModelo(modelo);
            equipo.setCpu(cpu);
            equipo.setDisco(disco);
            equipo.setUnidadDisco(unidadDisco);
            equipo.setRamGb(ramGb);
            equipo.setPrecio(precio);
            equipo.setStock(stock);
            equipo.setTipo(tipo);

            boolean exito = new EquipoDAO().insertarEquipo(equipo);
            if (exito) {
                Mensajes.exito("Equipo registrado correctamente.");
                limpiar();
            } else {
                Mensajes.error("Error al registrar equipo.");
            }

        } catch (NumberFormatException ex) {
            Mensajes.error("Verifica los campos numéricos (disco, RAM, precio, stock, etc).");
        }

}

    /**
     * Limpia todos los campos del formulario.
     */
    @Override
    protected void limpiar() {
        txtModelo.setText("");
        txtStock.setText("");
        txtCpu.setText("");
        txtDisco.setText("");
        txtUnidadDisco.setText("");
        txtRam.setText("");
        txtPrecio.setText("");
        txtPotenciaFuente.setText("");
        comboFactorForma.setSelectedIndex(0);
        txtPantalla.setText("");
        chkTouch.setSelected(false);
        txtPuertosUsb.setText("");
        comboTipo.setSelectedIndex(0);
        actualizarCamposTipo();
    }
}