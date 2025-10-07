package model;

/**
 * Representa un equipo de tipo laptop en el sistema ComputecEFT.
 * Hereda atributos comunes desde la clase Equipo y agrega detalles específicos
 * como tamaño de pantalla, soporte táctil y cantidad de puertos USB.
 * 
 * @author Miguel
 */
public class EquipoLaptop extends Equipo {

    private double pantallaPulgadas;    // Tamaño de pantalla en pulgadas.
    private boolean touch;              // Indica si la pantalla es táctil.
    private int puertosUsb;             // Número de puertos USB.

    /**
     * Constructor completo para inicializar un equipo laptop.
     * 
     * @param idEquipo ID del equipo
     * @param modelo Modelo del equipo
     * @param cpu Procesador
     * @param disco Capacidad de disco
     * @param unidadDisco Unidad de disco (GB, TB)
     * @param ramGb Memoria RAM en GB
     * @param precio Precio del equipo
     * @param pantallaPulgadas Tamaño de pantalla en pulgadas
     * @param touch Indica si la pantalla es táctil
     * @param puertosUsb Número de puertos USB
     * @param tipo Tipo de equipo (desktop o laptop)
     */
    public EquipoLaptop(int idEquipo, String modelo, String cpu, int disco, String unidadDisco, int ramGb, 
                        double precio, double pantallaPulgadas, boolean touch, int puertosUsb, String tipo) {
        super(idEquipo, modelo, cpu, disco, unidadDisco, ramGb, precio, tipo);
        this.pantallaPulgadas = pantallaPulgadas;
        this.touch = touch;
        this.puertosUsb = puertosUsb;
    }

    /**
     * Constructor vacío.
     */
    public EquipoLaptop() {

    }

    // Getters y Setters

    public double getPantallaPulgadas() {
        return pantallaPulgadas;
    }

    public void setPantallaPulgadas(double pantallaPulgadas) {
        this.pantallaPulgadas = pantallaPulgadas;
    }

    public boolean isTouch() {
        return touch;
    }

    public void setTouch(boolean touch) {
        this.touch = touch;
    }

    public int getPuertosUsb() {
        return puertosUsb;
    }

    public void setPuertosUsb(int puertosUsb) {
        this.puertosUsb = puertosUsb;
    }
}