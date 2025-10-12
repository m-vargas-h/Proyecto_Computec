package command;

import dao.ClienteDAO;
import model.Cliente;
import util.Mensajes;

/**
 * Comando para registrar un nuevo cliente en el sistema.
 * Verifica duplicados y encapsula la lógica de persistencia.
 * 
 * @author Miguel Vargas
 */
public class RegistrarClienteCommand implements Command {

    private final Cliente cliente;

    public RegistrarClienteCommand(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public void ejecutar() {
        ClienteDAO dao = new ClienteDAO();

        if (dao.existeRut(cliente.getRut())) {
            Mensajes.advertencia("El RUT " + cliente.getRut() + " ya está registrado.");
            return;
        }

        boolean exito = dao.insertarCliente(cliente);
        if (exito) {
            Mensajes.exito("Cliente registrado exitosamente.");
        } else {
            Mensajes.error("Error al registrar cliente.");
        }
    }
}