package view;

import dao.EquipoDAO;
import model.Equipo;
import model.EquipoDesktop;
import model.EquipoLaptop;
import model.FactorForma;
import util.Mensajes;

import javax.swing.*;

/**
 * Formulario para editar un equipo existente.
 * Carga los datos en los campos y permite modificarlos.
 * Hereda de FormularioBase para mantener estructura visual y lógica común.
 * 
 * @author Miguel Vargas
 */
public class EquipoEditForm extends FormularioBase {

    private JTextField txtModelo, txtStock, txtCpu, txtDisco, txtUnidadDisco, txtRam, txtPrecio;
    private JComboBox<String> comboTipo;

    private JTextField txtPotenciaFuente;
    private JComboBox<FactorForma> comboFactorForma;
    private JTextField txtPantalla;
    private JCheckBox chkTouch;
    private JTextField txtPuertosUsb;

    private Equipo equipoOriginal;

    /**
     * Constructor del formulario. Carga los datos del equipo en los campos.
     * 
     * @param equipo El equipo que se desea editar.
     */
    public EquipoEditForm(Equipo equipo) {
        super("Editar Equipo");

        this.equipoOriginal = equipo;

        txtModelo = new JTextField(equipo.getModelo());
        txtStock = new JTextField(String.valueOf(equipo.getStock()));
        txtCpu = new JTextField(equipo.getCpu());
        txtDisco = new JTextField(String.valueOf(equipo.getDisco()));
        txtUnidadDisco = new JTextField(equipo.getUnidadDisco());
        txtRam = new JTextField(String.valueOf(equipo.getRamGb()));
        txtPrecio = new JTextField(String.valueOf(equipo.getPrecio()));

        comboTipo = new JComboBox<>(new String[] { "desktop", "laptop" });
        comboTipo.setSelectedItem(equipo.getTipo());
        comboTipo.setEnabled(false); // No se permite cambiar el tipo
        comboTipo.addActionListener(e -> actualizarCamposTipo());

        txtPotenciaFuente = new JTextField();
        comboFactorForma = new JComboBox<>(FactorForma.values());
        txtPantalla = new JTextField();
        chkTouch = new JCheckBox("Pantalla táctil");
        txtPuertosUsb = new JTextField();

        if (equipo instanceof EquipoDesktop d) {
            txtPotenciaFuente.setText(d.getPotenciaFuente());
            comboFactorForma.setSelectedItem(d.getFactorForma());
        } else if (equipo instanceof EquipoLaptop l) {
            txtPantalla.setText(String.valueOf(l.getPantallaPulgadas()));
            chkTouch.setSelected(l.isTouch());
            txtPuertosUsb.setText(String.valueOf(l.getPuertosUsb()));
        }

        // Campos comunes
        panelCampos.add(new JLabel("Modelo:"));         
        panelCampos.add(txtModelo);
        panelCampos.add(new JLabel("Stock:"));
        panelCampos.add(txtStock);
        panelCampos.add(new JLabel("CPU:"));            
        panelCampos.add(txtCpu);
        panelCampos.add(new JLabel("Disco (número):")); 
        panelCampos.add(txtDisco);
        panelCampos.add(new JLabel("Unidad de disco:"));
        panelCampos.add(txtUnidadDisco);
        panelCampos.add(new JLabel("RAM (GB):"));       
        panelCampos.add(txtRam);
        panelCampos.add(new JLabel("Precio:"));         
        panelCampos.add(txtPrecio);
        panelCampos.add(new JLabel("Tipo de equipo:")); 
        panelCampos.add(comboTipo);

        // Campos condicionales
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
     * Habilita o deshabilita campos según el tipo de equipo.
     */
    private void actualizarCamposTipo() {
        String tipo = (String) comboTipo.getSelectedItem();
        boolean esDesktop = "desktop".equalsIgnoreCase(tipo);

        txtPotenciaFuente.setEnabled(esDesktop);
        comboFactorForma.setEnabled(esDesktop);

        txtPantalla.setEnabled(!esDesktop);
        chkTouch.setEnabled(!esDesktop);
        txtPuertosUsb.setEnabled(!esDesktop);
    }

    /**
     * Guarda los cambios realizados en el equipo.
     */
    @Override
    protected void guardar() {
        String modelo = txtModelo.getText().trim();

        int stock = Integer.parseInt(txtStock.getText().trim());
        if (stock < 0) throw new NumberFormatException();
        equipoOriginal.setStock(stock);

        String cpu = txtCpu.getText().trim();
        String unidadDisco = txtUnidadDisco.getText().trim();

        if (modelo.isEmpty() || cpu.isEmpty() || txtDisco.getText().trim().isEmpty()
            || unidadDisco.isEmpty() || txtRam.getText().trim().isEmpty()
            || txtPrecio.getText().trim().isEmpty()) {
            Mensajes.error("Completa todos los campos obligatorios.");
            return;
        }

        try {
            int disco = Integer.parseInt(txtDisco.getText().trim());
            int ramGb = Integer.parseInt(txtRam.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());

            equipoOriginal.setModelo(modelo);
            equipoOriginal.setCpu(cpu);
            equipoOriginal.setDisco(disco);
            equipoOriginal.setUnidadDisco(unidadDisco);
            equipoOriginal.setRamGb(ramGb);
            equipoOriginal.setPrecio(precio);

            if (equipoOriginal instanceof EquipoDesktop d) {
                d.setPotenciaFuente(txtPotenciaFuente.getText().trim());

                FactorForma forma = (FactorForma) comboFactorForma.getSelectedItem();
                d.setFactorForma(forma);
            } else if (equipoOriginal instanceof EquipoLaptop l) {
                l.setPantallaPulgadas(Double.parseDouble(txtPantalla.getText().trim()));
                l.setTouch(chkTouch.isSelected());
                l.setPuertosUsb(Integer.parseInt(txtPuertosUsb.getText().trim()));
            }

            boolean exito = new EquipoDAO().actualizarEquipo(equipoOriginal);
            if (exito) {
                Mensajes.exito("Equipo actualizado correctamente.");
                cerrar();
            } else {
                Mensajes.error("Error al actualizar equipo.");
            }

        } catch (NumberFormatException ex) {
            Mensajes.error("Verifica los campos numéricos.");
        }
    }

    /**
     * Limpia los campos del formulario.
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
    }
}