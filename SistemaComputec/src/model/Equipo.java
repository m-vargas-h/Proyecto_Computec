package model;

/**
 * Clase base que representa un equipo computacional genérico.
 * Contiene atributos comunes para desktops y laptops.
 * 
 * @author Miguel Vargas
 */
public class Equipo {
    
    protected int idEquipo;         // ID del equipo, generado automáticamente por la base de datos.
    protected String modelo;        // Modelo del equipo.
    protected int stock;            // Unidades en stock
    protected String cpu;           // Procesador del equipo.
    protected int disco;            // Capacidad de disco (valor numérico).
    protected String unidadDisco;   // Unidad de disco (GB, TB).
    protected int ramGb;            // Memoria RAM en GB.
    protected double precio;        // Precio del equipo.
    protected String tipo;          // Tipo de equipo (desktop o laptop).


    /**
     * Constructor completo para inicializar un equipo.
     * 
     * @param idEquipo ID del equipo
     * @param modelo Modelo del equipo
     * @param stock Unidades en stock
     * @param cpu Procesador
     * @param disco Capacidad de disco
     * @param unidadDisco Unidad de disco (GB, TB)
     * @param ramGb Memoria RAM en GB
     * @param precio Precio del equipo
     * @param tipo Tipo de equipo (desktop o laptop)
     */
    public Equipo(int idEquipo, String modelo, int stock, String cpu, int disco, String unidadDisco,
                int ramGb, double precio, String tipo) {
        this.idEquipo = idEquipo;
        this.modelo = modelo;
        this.stock = stock;
        this.cpu = cpu;
        this.disco = disco;
        this.unidadDisco = unidadDisco;
        this.ramGb = ramGb;
        this.precio = precio;
        this.tipo = tipo;
    }

    /**
     * Constructor vacío.
     */
    public Equipo() {

    }

    // Getters y Setters

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public int getDisco() {
        return disco;
    }

    public void setDisco(int disco) {
        this.disco = disco;
    }

    public String getUnidadDisco() {
        return unidadDisco;
    }

    public void setUnidadDisco(String unidadDisco) {
        this.unidadDisco = unidadDisco;
    }

    public int getRamGb() {
        return ramGb;
    }

    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Devuelve una representación textual del equipo.
     * 
     * @return Cadena con los datos del equipo
     */
    @Override
    public String toString() {
        return "Equipo{" +
                "idEquipo=" + idEquipo +
                ", modelo='" + modelo + '\'' +
                ", stock=" + stock +
                ", cpu='" + cpu + '\'' +
                ", disco=" + disco +
                ", unidadDisco='" + unidadDisco + '\'' +
                ", ramGb=" + ramGb +
                ", precio=" + precio +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}