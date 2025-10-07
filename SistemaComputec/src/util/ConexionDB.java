package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para establecer conexión con la base de datos MySQL.
 * Utiliza credenciales compartidas con el proyecto CineMagenta.
 * 
 * @author Miguel Vargas
 */
public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/computec_db";
    private static final String USER = "root";
    private static final String PASSWORD = "duoc_2025";

    /**
     * Obtiene una conexión activa con la base de datos MySQL.
     * 
     * @return Objeto Connection si la conexión fue exitosa
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}