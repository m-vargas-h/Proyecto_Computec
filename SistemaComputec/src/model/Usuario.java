package model;

/**
 * Representa un usuario del sistema, con credenciales y rol asociado.
 * Puede ser vendedor o administrativo.
 * 
 * @author Miguel Vargas
 */
public class Usuario {
    private int idUsuario;
    private String nombre;
    private String usuario;
    private String clave;
    private String rol; // "vendedor" o "administrativo"

    /**
     * Crea una instancia de Usuario con todos sus atributos definidos.
     * 
     * @param idUsuario Identificador único del usuario en la base de datos
     * @param nombre Nombre completo del usuario
     * @param usuario Nombre de usuario utilizado para iniciar sesión
     * @param clave Contraseña asociada al usuario
     * @param rol Rol del usuario dentro del sistema ("vendedor" o "administrativo")
     */
    public Usuario(int idUsuario, String nombre, String usuario, String clave, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.usuario = usuario;
        this.clave = clave;
        this.rol = rol;
    }

    /**
     * Constructor vacío para frameworks que lo requieran.
     */
    public Usuario() {

    }

    // Getters y setters
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    /**
     * Devuelve una representación textual del objeto Usuario,
     * excluyendo la contraseña por motivos de seguridad.
     * 
     * @return Cadena con los principales atributos del usuario
     */
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", usuario='" + usuario + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}