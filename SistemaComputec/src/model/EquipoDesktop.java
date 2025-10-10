package model;

/**
 * Representa un equipo de tipo desktop en el sistema ComputecEFT.
 * Hereda atributos comunes desde la clase Equipo y agrega detalles específicos
 * como la potencia de la fuente de poder y el factor de forma del gabinete.
 * 
 * @author Miguel Vargas
 */
public class EquipoDesktop extends Equipo {

    private String potenciaFuente;      //Potencia de la fuente de poder (750W, 600W, etc).
    private FactorForma factorForma;    // Factor de forma del gabinete (ej. atx, microatx, eatx).

    /**
     * Constructor completo para inicializar un equipo desktop.
     * 
     * @param idEquipo ID del equipo
     * @param modelo Modelo del equipo
     * @param cpu Procesador
     * @param disco Capacidad de disco
     * @param unidadDisco Unidad de disco (GB, TB)
     * @param ramGb Memoria RAM en GB
     * @param precio Precio del equipo
     * @param potenciaFuente Potencia de la fuente de poder
     * @param factorForma Factor de forma del gabinete
     */
    public EquipoDesktop(int idEquipo, String modelo, int stock, String cpu, int disco, String unidadDisco,
                        int ramGb, double precio, String potenciaFuente, FactorForma factorForma) {
        super(idEquipo, modelo, stock, cpu, disco, unidadDisco, ramGb, precio, "desktop");
        this.potenciaFuente = potenciaFuente;
        this.factorForma = factorForma;
    }

    /**
     * Constructor vacío.
     */
    public EquipoDesktop() {

    }

    // Getters y Setters

    public String getPotenciaFuente() {
        return potenciaFuente;
    }

    public void setPotenciaFuente(String potenciaFuente) {
        this.potenciaFuente = potenciaFuente;
    }

    public FactorForma getFactorForma() {
        return factorForma;
    }

    public void setFactorForma(FactorForma factorForma) {
        this.factorForma = factorForma;
    }
}