package view;

import model.Cliente;
import util.Mensajes;
import command.Invoker;
import command.RegistrarClienteCommand;

import javax.swing.*;

/**
 * Formulario para registrar nuevos clientes en el sistema.
 * Hereda de FormularioBase para mantener estética y estructura común.
 * Permite ingresar los datos básicos del cliente y guardarlos en la base de datos.
 * 
 * @author Miguel Vargas
 */
public class ClienteForm extends FormularioBase {

    private JTextField txtRut, txtNombre, txtDireccion, txtComuna, txtCorreo, txtTelefono;

    /**
     * Constructor del formulario. Inicializa los campos específicos del cliente.
     */
    public ClienteForm() {
        super("Registro de Cliente");

        txtRut = new JTextField();
        txtNombre = new JTextField();
        txtDireccion = new JTextField();
        txtComuna = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();

        panelCampos.add(new JLabel("RUT:"));
        panelCampos.add(txtRut);
        panelCampos.add(new JLabel("Nombre completo:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Dirección:"));
        panelCampos.add(txtDireccion);
        panelCampos.add(new JLabel("Comuna:"));
        panelCampos.add(txtComuna);
        panelCampos.add(new JLabel("Correo:"));
        panelCampos.add(txtCorreo);
        panelCampos.add(new JLabel("Teléfono:"));
        panelCampos.add(txtTelefono);
    }

    /**
     * Guarda el nuevo cliente en la base de datos tras validar los campos.
     * Verifica que el RUT no exista previamente para evitar duplicados.
     */
    @Override
    protected void guardar() {
        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String comuna = txtComuna.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || direccion.isEmpty() || comuna.isEmpty()
            || correo.isEmpty() || telefono.isEmpty()) {
            Mensajes.error("Todos los campos son obligatorios.");
            return;
        }

        Cliente cliente = new Cliente(rut, nombre, direccion, comuna, correo, telefono);

        // Ejecutar comando
        new Invoker().ejecutar(new RegistrarClienteCommand(cliente));

        limpiar();
    }

    /**
     * Limpia todos los campos del formulario.
     */
    @Override
    protected void limpiar() {
        txtRut.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtComuna.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
    }
}