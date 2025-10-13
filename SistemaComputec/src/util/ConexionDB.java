package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase Singleton para gestionar la conexión a la base de datos MySQL.
 * Proporciona una única instancia reutilizable en todo el sistema.
 * 
 * @author Miguel Vargas
 */
public class ConexionDB {

    private static ConexionDB instancia;
    private Connection conexion;

    private final String URL = "jdbc:mysql://localhost:3306/computec_db";
    private final String USUARIO = "root";
    private final String CLAVE = "duoc_2025";

    /**
     * Constructor privado para evitar múltiples instancias.
     */
    private ConexionDB() {
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("Conexión establecida con éxito.");
        } catch (SQLException e) {
            System.err.println("Falló la conexión a la base de datos.");
            e.printStackTrace();
        }
    }

    /**
     * Retorna la instancia única de la clase.
     * 
     * @return instancia de ConexionDB
     */
    public static ConexionDB getInstance() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    /**
     * Retorna la conexión activa a la base de datos.
     * 
     * @return conexión a la base de datos
     */
    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            System.err.println("Error al obtener nueva conexión.");
            e.printStackTrace();
            return null;
        }
    }
}