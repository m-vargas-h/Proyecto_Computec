package dao;

import model.Cliente;
import util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para gestionar operaciones CRUD sobre la entidad Cliente.
 * Se conecta a la base de datos y ejecuta consultas sobre la tabla 'clientes'.
 * 
 * @author Miguel Vargas
 */
public class ClienteDAO {

    /**
     * Inserta un nuevo cliente en la base de datos.
     * 
     * @param cliente Objeto Cliente a insertar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean insertarCliente(Cliente cliente) {
        String sql = "{CALL insertar_cliente(?, ?, ?, ?, ?, ?)}";
        try (Connection conn = ConexionDB.getInstance().getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, cliente.getRut());
            stmt.setString(2, cliente.getNombreCompleto());
            stmt.setString(3, cliente.getDireccion());
            stmt.setString(4, cliente.getComuna());
            stmt.setString(5, cliente.getCorreo());
            stmt.setString(6, cliente.getTelefono());

            stmt.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Busca un cliente por su RUT.
     * 
     * @param rut RUT del cliente
     * @return Cliente encontrado o null si no existe
     */
    public Cliente buscarClientePorRut(String rut) {
        String sql = "SELECT * FROM cliente WHERE rut = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rut);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setRut(rs.getString("rut"));
                cliente.setNombreCompleto(rs.getString("nombre_completo"));
                cliente.setDireccion(rs.getString("direccion"));
                cliente.setComuna(rs.getString("comuna"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));
                return cliente;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Lista todos los clientes registrados.
     * 
     * @return Lista de objetos Cliente
     */
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setRut(rs.getString("rut"));
                cliente.setNombreCompleto(rs.getString("nombre_completo"));
                cliente.setDireccion(rs.getString("direccion"));
                cliente.setComuna(rs.getString("comuna"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));
                clientes.add(cliente);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }

    /**
     * Actualiza los datos de un cliente existente en la base de datos.
     * 
     * @param cliente Cliente con los datos actualizados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarCliente(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre_completo = ?, direccion = ?, comuna = ?, correo = ?," +
            "telefono = ? WHERE rut = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNombreCompleto());
            stmt.setString(2, cliente.getDireccion());
            stmt.setString(3, cliente.getComuna());
            stmt.setString(4, cliente.getCorreo());
            stmt.setString(5, cliente.getTelefono());
            stmt.setString(6, cliente.getRut());

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un cliente por su RUT.
     * 
     * @param rut RUT del cliente a eliminar
     * @return true si se eliminó correctamente, false si no se encontró o falló
     */
    public boolean eliminarCliente(String rut) {
        String sql = "DELETE FROM cliente WHERE rut = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rut);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verifica si un cliente con el RUT dado ya existe en la base de datos.
     * 
     * @param rut RUT del cliente a verificar
     * @return true si el cliente existe, false en caso contrario
     */
    public boolean existeRut(String rut) {
        String sql = "SELECT COUNT(*) FROM cliente WHERE rut = ?";
        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, rut);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}