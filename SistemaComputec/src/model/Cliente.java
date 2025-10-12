package model;

/**
 * Representa un cliente registrado en el sistema ComputecEFT.
 * Contiene información personal y de contacto necesaria para realizar ventas.
 * 
 * @author Miguel Vargas
 */
public class Cliente {
    
    private String rut;             // RUT del cliente, utilizado como identificador único.
    private String nombreCompleto;  // Nombre completo del cliente.
    private String direccion;       // Dirección registrada por el cliente.
    private String comuna;          // Comuna de residencia del cliente.
    private String correo;          // Correo electrónico del cliente.
    private String telefono;        // Número de teléfono del cliente.

    /**
     * Constructor completo para crear una instancia de Cliente con todos los campos definidos.
     * 
     * @param rut RUT del cliente
     * @param nombreCompleto Nombre completo
     * @param direccion Dirección física
     * @param comuna Comuna de residencia
     * @param correo Correo electrónico
     * @param telefono Número de teléfono
     */
    public Cliente(String rut, String nombreCompleto, String direccion, String comuna, String correo, 
            String telefono) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.direccion = direccion;
        this.comuna = comuna;
        this.correo = correo;   
        this.telefono = telefono;
    }

    /**
     * Constructor vacío. Útil para formularios o carga dinámica de datos.
     */
    public Cliente() {
        
    }

    // Getters y Setters

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve una representación en texto del cliente.
     * Útil para depuración o visualización en consola.
     * 
     * @return Cadena con los datos del cliente
     */
    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + rut + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", direccion='" + direccion + '\'' +
                ", comuna='" + comuna + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}