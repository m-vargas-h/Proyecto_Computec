package decorator;

import model.Equipo;

/**
 * Implementación base del patrón Decorator que no aplica ningún descuento.
 * Se utiliza como punto de partida para encadenar otros decoradores.
 * 
 * Siempre retorna el precio base sin modificaciones.
 * 
 * @author Miguel Vargas
 */
public class SinDescuento implements Descuento {

    @Override
    public double aplicar(double precioBase, Equipo equipo) {
        return precioBase;
    }
}