package dao;

import model.Usuario;
import util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para gestionar operaciones sobre la entidad Usuario.
 * Permite autenticación, registro y consulta de usuarios en la base de datos.
 * 
 * Esta clase se conecta a la tabla 'usuarios' y facilita el control de acceso
 * según el rol del usuario (vendedor o administrativo).
 * 
 * @author Miguel Vargas
 */
public class UsuarioDAO {

    /**
     * Verifica las credenciales de inicio de sesión.
     * 
     * @param usuario Nombre de usuario ingresado
     * @param clave Contraseña ingresada
     * @return Objeto Usuario si las credenciales son válidas, null si no se encuentra
     */
    public Usuario autenticar(String usuario, String clave) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND clave = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, clave);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("usuario"),
                    rs.getString("clave"),
                    rs.getString("rol")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Registra un nuevo usuario en la base de datos.
     * 
     * @param usuario Objeto Usuario con los datos a insertar
     * @return true si se insertó correctamente, false si ocurrió un error
     */
    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, usuario, clave, rol) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getUsuario());
            stmt.setString(3, usuario.getClave());
            stmt.setString(4, usuario.getRol());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Lista todos los usuarios registrados en el sistema.
     * 
     * @return Lista de objetos Usuario con los datos de cada registro
     */
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("usuario"),
                    rs.getString("clave"),
                    rs.getString("rol")
                );
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }
}