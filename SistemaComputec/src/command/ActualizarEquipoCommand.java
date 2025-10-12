package command;

import dao.EquipoDAO;
import model.Equipo;
import util.Mensajes;

/**
 * Comando para actualizar los datos de un equipo existente.
 * Encapsula la lógica de persistencia y validación.
 * 
 * @author Miguel Vargas
 */
public class ActualizarEquipoCommand implements Command {

    private final Equipo equipo;

    public ActualizarEquipoCommand(Equipo equipo) {
        this.equipo = equipo;
    }

    @Override
    public void ejecutar() {
        boolean exito = new EquipoDAO().actualizarEquipo(equipo);
        if (exito) {
            Mensajes.exito("Equipo actualizado correctamente.");
        } else {
            Mensajes.error("Error al actualizar equipo.");
        }
    }
}