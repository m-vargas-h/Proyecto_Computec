package model;

import java.time.LocalDate;

/**
 * Representa una venta realizada en el sistema ComputecEFT.
 * Contiene la relación entre un cliente, un equipo vendido y la fecha de la transacción.
 * 
 * @author Miguel Vargas
 */
public class Venta {

    private int idVenta;            // Identificador único de la venta.
    private String rutCliente;      // RUT del cliente que realizó la compra.
    private int idEquipo;           // ID del equipo vendido.
    private LocalDate fechaVenta;   // Fecha en que se realizó la venta.

    /**
     * Constructor completo para inicializar una venta.
     * 
     * @param idVenta ID de la venta
     * @param rutCliente RUT del cliente
     * @param idEquipo ID del equipo vendido
     * @param fechaVenta Fecha de la venta
     */
    public Venta(int idVenta, String rutCliente, int idEquipo, LocalDate fechaVenta) {
        this.idVenta = idVenta;
        this.rutCliente = rutCliente;
        this.idEquipo = idEquipo;
        this.fechaVenta = fechaVenta;
    }

    /**
     * Constructor sin ID, útil para registrar nuevas ventas.
     * 
     * @param rutCliente RUT del cliente
     * @param idEquipo ID del equipo vendido
     * @param fechaVenta Fecha de la venta
     */
    public Venta(String rutCliente, int idEquipo, LocalDate fechaVenta) {
        this.rutCliente = rutCliente;
        this.idEquipo = idEquipo;
        this.fechaVenta = fechaVenta;
    }

    /**
     * Constructor vacío.
     */
    public Venta() {

    }

    // Getters y Setters

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }
}