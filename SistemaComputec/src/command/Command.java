package command;

/**
 * Interfaz base del patrón Command.
 * Define una operación genérica que puede ejecutarse.
 * 
 * Se utiliza para encapsular acciones como registrar ventas,
 * aplicar descuentos, generar reportes, etc.
 * 
 * @author Miguel Vargas
 */
public interface Command {
    void ejecutar();
}