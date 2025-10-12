package command;

import dao.EquipoDAO;
import model.Equipo;
import util.Mensajes;

/**
 * Comando para registrar un nuevo equipo en el sistema.
 * Encapsula la lógica de validación y persistencia.
 * 
 * @author Miguel Vargas
 */
public class RegistrarEquipoCommand implements Command {

    private final Equipo equipo;

    public RegistrarEquipoCommand(Equipo equipo) {
        this.equipo = equipo;
    }

    @Override
    public void ejecutar() {
        boolean exito = new EquipoDAO().insertarEquipo(equipo);
        if (exito) {
            Mensajes.exito("Equipo registrado correctamente.");
        } else {
            Mensajes.error("Error al registrar equipo.");
        }
    }
}