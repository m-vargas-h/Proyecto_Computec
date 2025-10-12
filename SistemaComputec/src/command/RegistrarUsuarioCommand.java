package command;

import dao.UsuarioDAO;
import model.Usuario;
import util.Mensajes;

/**
 * Comando para registrar un nuevo usuario en el sistema.
 * Encapsula la lógica de persistencia y validación.
 * 
 * @author Miguel Vargas
 */
public class RegistrarUsuarioCommand implements Command {

    private final Usuario usuario;

    public RegistrarUsuarioCommand(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void ejecutar() {
        boolean exito = new UsuarioDAO().insertarUsuario(usuario);
        if (exito) {
            Mensajes.exito("Usuario registrado correctamente.");
        } else {
            Mensajes.error("Error al registrar usuario.");
        }
    }
}