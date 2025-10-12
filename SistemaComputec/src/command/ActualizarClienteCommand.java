package command;

import dao.ClienteDAO;
import model.Cliente;
import util.Mensajes;

/**
 * Comando para actualizar los datos de un cliente existente.
 * Encapsula la lógica de persistencia y validación.
 * 
 * @author Miguel Vargas
 */
public class ActualizarClienteCommand implements Command {

    private final Cliente cliente;

    public ActualizarClienteCommand(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public void ejecutar() {
        boolean exito = new ClienteDAO().actualizarCliente(cliente);
        if (exito) {
            Mensajes.exito("Cliente actualizado correctamente.");
        } else {
            Mensajes.error("Error al actualizar cliente.");
        }
    }
}