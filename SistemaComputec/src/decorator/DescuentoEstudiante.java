package decorator;

import model.Equipo;

/**
 * Decorador que aplica un descuento fijo del 15% para estudiantes.
 * Se encadena sobre otro descuento base, permitiendo composición.
 * 
 * @author Miguel Vargas
 */
public class DescuentoEstudiante implements Descuento {

    private Descuento base;

    /**
     * Constructor que recibe el descuento base sobre el cual aplicar el descuento de estudiante.
     * 
     * @param base Descuento previo (puede ser SinDescuento o otro decorador)
     */
    public DescuentoEstudiante(Descuento base) {
        this.base = base;
    }

    /**
     * Aplica el descuento de estudiante sobre el precio ya modificado por el descuento base.
     * 
     * @param precioBase Precio original del equipo
     * @param equipo Equipo sobre el cual se evalúa el descuento
     * @return Precio final con 15% de descuento adicional
     */
    @Override
    public double aplicar(double precioBase, Equipo equipo) {
        double precioIntermedio = base.aplicar(precioBase, equipo);
        return precioIntermedio * 0.85; // Aplica 15% de descuento
    }
}