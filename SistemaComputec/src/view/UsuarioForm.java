package view;

import dao.UsuarioDAO;
import model.Usuario;
import util.Mensajes;

import javax.swing.*;

/**
 * Formulario para registrar nuevos usuarios en el sistema.
 * Permite ingresar vendedores y administradores, asignando sus credenciales y rol.
 * Solo accesible para usuarios con rol administrativo.
 * 
 * Campos requeridos:
 * - Nombre completo
 * - Nombre de usuario
 * - Contraseña
 * - Rol (vendedor o administrativo)
 * 
 * @author Miguel Vargas
 */
public class UsuarioForm extends FormularioBase {

    private JTextField txtNombre, txtUsuario;
    private JPasswordField txtClave;
    private JComboBox<String> comboRol;

    /**
     * Constructor principal del formulario.
     */
    public UsuarioForm() {
        super("Registrar Usuario");

        txtNombre = new JTextField();
        txtUsuario = new JTextField();
        txtClave = new JPasswordField();
        comboRol = new JComboBox<>(new String[] { "vendedor", "administrativo" });

        panelCampos.add(new JLabel("Nombre completo:")); panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Usuario:")); panelCampos.add(txtUsuario);
        panelCampos.add(new JLabel("Contraseña:")); panelCampos.add(txtClave);
        panelCampos.add(new JLabel("Rol:")); panelCampos.add(comboRol);
    }

    /**
     * Guarda el nuevo usuario en la base de datos.
     * Valida los campos y muestra mensajes de éxito o error.
     */
    @Override
    protected void guardar() {
        Usuario u = new Usuario();
        u.setNombre(txtNombre.getText().trim());
        u.setUsuario(txtUsuario.getText().trim());
        u.setClave(new String(txtClave.getPassword()));
        u.setRol(comboRol.getSelectedItem().toString());

        boolean exito = new UsuarioDAO().insertarUsuario(u);
        if (exito) {
            Mensajes.exito("Usuario registrado correctamente.");
            cerrar();
        } else {
            Mensajes.error("Error al registrar usuario.");
        }
    }

    /**
     * Limpia los campos del formulario.
     */
    @Override
    protected void limpiar() {
        txtNombre.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        comboRol.setSelectedIndex(0);
    }
}