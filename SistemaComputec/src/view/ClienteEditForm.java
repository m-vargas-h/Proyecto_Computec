package view;

import model.Cliente;
import util.Mensajes;
import command.ActualizarClienteCommand;
import command.Invoker;

import javax.swing.*;

/**
 * Formulario para editar un cliente existente.
 * Hereda de FormularioBase y permite modificar los datos del cliente.
 * 
 * @author Miguel Vargas
 * @version 1.0
 */
public class ClienteEditForm extends FormularioBase {

    private JTextField txtRut, txtNombre, txtDireccion, txtComuna, txtCorreo, txtTelefono;
    private Cliente clienteOriginal;

    public ClienteEditForm(Cliente cliente) {
        super("Editar Cliente");
        this.clienteOriginal = cliente;

        txtRut = new JTextField(cliente.getRut());
        txtRut.setEditable(false); // RUT no se modifica
        txtNombre = new JTextField(cliente.getNombreCompleto());
        txtDireccion = new JTextField(cliente.getDireccion());
        txtComuna = new JTextField(cliente.getComuna());
        txtCorreo = new JTextField(cliente.getCorreo());
        txtTelefono = new JTextField(cliente.getTelefono());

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
     * Guarda los cambios realizados en el cliente.
     * Valida los campos y ejecuta el comando de actualización.
     */
    @Override
    protected void guardar() {
        String nombre = txtNombre.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String comuna = txtComuna.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || direccion.isEmpty() || comuna.isEmpty() ||
            correo.isEmpty() || telefono.isEmpty()) {
            Mensajes.error("Todos los campos son obligatorios.");
            return;
        }

        clienteOriginal.setNombreCompleto(nombre);
        clienteOriginal.setDireccion(direccion);
        clienteOriginal.setComuna(comuna);
        clienteOriginal.setCorreo(correo);
        clienteOriginal.setTelefono(telefono);

        // Ejecutar comando
        new Invoker().ejecutar(new ActualizarClienteCommand(clienteOriginal));

        cerrar();
    }

    @Override
    protected void limpiar() {
        txtNombre.setText(clienteOriginal.getNombreCompleto());
        txtDireccion.setText(clienteOriginal.getDireccion());
        txtComuna.setText(clienteOriginal.getComuna());
        txtCorreo.setText(clienteOriginal.getCorreo());
        txtTelefono.setText(clienteOriginal.getTelefono());
    }
}