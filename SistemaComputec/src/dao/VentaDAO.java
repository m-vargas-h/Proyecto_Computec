package dao;

import model.Venta;
import util.ConexionDB;

import java.sql.*;
//import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para gestionar operaciones CRUD sobre la entidad Venta.
 * Permite registrar nuevas ventas, buscar por ID y listar todas las transacciones.
 * 
 * @author Miguel Vargas
 */
public class VentaDAO {

    /**
     * Inserta una nueva venta en la base de datos.
     * 
     * @param venta Objeto Venta a registrar
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean insertarVenta(Venta venta) {
        String sql = "INSERT INTO ventas (rut_cliente, id_equipo, fecha_venta) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, venta.getRutCliente());
            stmt.setInt(2, venta.getIdEquipo());
            stmt.setDate(3, Date.valueOf(venta.getFechaVenta()));

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Busca una venta por su ID.
     * 
     * @param idVenta ID de la venta
     * @return Objeto Venta encontrado o null si no existe
     */
    public Venta buscarVentaPorId(int idVenta) {
        String sql = "SELECT * FROM ventas WHERE id_venta = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVenta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Venta(
                    rs.getInt("id_venta"),
                    rs.getString("rut_cliente"),
                    rs.getInt("id_equipo"),
                    rs.getDate("fecha_venta").toLocalDate()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Lista todas las ventas registradas.
     * 
     * @return Lista de objetos Venta
     */
    public List<Venta> listarVentas() {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM ventas";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Venta venta = new Venta(
                    rs.getInt("id_venta"),
                    rs.getString("rut_cliente"),
                    rs.getInt("id_equipo"),
                    rs.getDate("fecha_venta").toLocalDate()
                );
                ventas.add(venta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ventas;
    }
}