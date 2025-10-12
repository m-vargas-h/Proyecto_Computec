package command;

import dao.VentaDAO;
import dao.EquipoDAO;
import model.Venta;
import util.Mensajes;

/**
 * Comando para registrar una venta y descontar stock.
 * Encapsula la lógica de persistencia y actualización.
 * 
 * @author Miguel Vargas
 */
public class RegistrarVentaCommand implements Command {

    private final Venta venta;

    public RegistrarVentaCommand(Venta venta) {
        this.venta = venta;
    }

    @Override
    public void ejecutar() {
        VentaDAO ventaDAO = new VentaDAO();
        EquipoDAO equipoDAO = new EquipoDAO();

        boolean exito = ventaDAO.insertarVenta(venta);
        if (exito) {
            equipoDAO.descontarStock(venta.getIdEquipo());
            Mensajes.exito("Venta registrada correctamente.");
        } else {
            Mensajes.error("Error al registrar la venta.");
        }
    }
}