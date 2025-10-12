package command;

/**
 * Invocador del patrón Command.
 * Responsable de ejecutar comandos concretos.
 * 
 * @author Miguel Vargas
 */
public class Invoker {
    public void ejecutar(Command comando) {
        comando.ejecutar();
    }
}