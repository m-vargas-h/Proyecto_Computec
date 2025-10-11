package decorator;

import model.Equipo;

/**
 * Interfaz base para aplicar descuentos sobre el precio de un equipo.
 * Permite encadenar decoradores que modifican el precio final.
 * 
 * @author Miguel Vargas
 */
public interface Descuento {

    /**
     * Aplica el descuento sobre el precio base de un equipo.
     * 
     * @param precioBase Precio original del equipo
     * @param equipo Equipo sobre el cual se evalúa el descuento
     * @return Precio final con descuento aplicado
     */
    double aplicar(double precioBase, Equipo equipo);
}