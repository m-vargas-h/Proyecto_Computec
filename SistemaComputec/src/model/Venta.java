package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa una venta realizada en el sistema ComputecEFT.
 * Incluye datos básicos de la transacción y campos enriquecidos para reportes.
 * 
 * @author Miguel Vargas
 */
public class Venta {

    private int idVenta;
    private String rutCliente;
    private int idEquipo;
    private int idVendedor;
    private LocalDateTime fechaVenta;
    private BigDecimal montoVenta;

    // Datos obtenidos desde la vista
    private String nombreCliente;
    private String correoCliente;
    private String telefonoCliente;
    private String modeloEquipo;
    private String tipoEquipo;
    private double precioEquipo;
    private String nombreVendedor;

    /**
     * Constructor vacío. Útil para instanciación sin datos iniciales.
     */
    public Venta() {
        
    }

    /**
     * Constructor base para registrar una venta.
     * 
     * @param idVenta ID único de la venta
     * @param rutCliente RUT del cliente que realiza la compra
     * @param idEquipo ID del equipo vendido
     * @param idVendedor ID del usuario que registra la venta
     * @param fechaVenta Fecha y hora de la transacción
     */
    public Venta(int idVenta, String rutCliente, int idEquipo, int idVendedor, LocalDateTime fechaVenta) {
        this.idVenta = idVenta;
        this.rutCliente = rutCliente;
        this.idEquipo = idEquipo;
        this.idVendedor = idVendedor;
        this.fechaVenta = fechaVenta;
    }

    /**
     * Establece el ID único de la venta.
     */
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

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getModeloEquipo() {
        return modeloEquipo;
    }

    public void setModeloEquipo(String modeloEquipo) {
        this.modeloEquipo = modeloEquipo;
    }

    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    public double getPrecioEquipo() {
        return precioEquipo;
    }

    public void setPrecioEquipo(double precioEquipo) {
        this.precioEquipo = precioEquipo;
    }

    public String getNombreVendedor() {
        return nombreVendedor;
    }

    public void setNombreVendedor(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
    }

    public BigDecimal getMontoVenta() { 
        return montoVenta; 
    }

    public void setMontoVenta(BigDecimal montoVenta) { 
        this.montoVenta = montoVenta; 
    }

    /**
     * Representación en cadena de la venta, útil para depuración y logs.
     */
    @Override
    public String toString() {
        return "Venta #" + idVenta + " - " + modeloEquipo + " - $" + precioEquipo;
    }
}