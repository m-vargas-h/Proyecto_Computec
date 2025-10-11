package dao;

import model.Venta;
import util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DAO para gestionar operaciones CRUD sobre la entidad Venta.
 * Permite registrar nuevas ventas, buscar por ID y listar transacciones.
 * Utiliza la vista vista_ventas_detalle para reportes enriquecidos.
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
        String sql = "INSERT INTO venta (rut_cliente, id_equipo, id_vendedor, fecha_venta, monto_venta) " +
                    "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, venta.getRutCliente());
            stmt.setInt(2, venta.getIdEquipo());
            stmt.setInt(3, venta.getIdVendedor());
            stmt.setTimestamp(4, Timestamp.valueOf(venta.getFechaVenta()));
            stmt.setBigDecimal(5, venta.getMontoVenta());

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
        String sql = "SELECT * FROM venta WHERE id_venta = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idVenta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Venta(
                    rs.getInt("id_venta"),
                    rs.getString("rut_cliente"),
                    rs.getInt("id_equipo"),
                    rs.getInt("id_vendedor"),
                    rs.getTimestamp("fecha_venta").toLocalDateTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Lista todas las ventas registradas (sin datos enriquecidos).
     * 
     * @return Lista de objetos Venta
     */
    public List<Venta> listarVentas() {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM venta";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Venta venta = new Venta(
                    rs.getInt("id_venta"),
                    rs.getString("rut_cliente"),
                    rs.getInt("id_equipo"),
                    rs.getInt("id_vendedor"),
                    rs.getTimestamp("fecha_venta").toLocalDateTime()
                );
                ventas.add(venta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ventas;
    }

    /**
     * Lista todas las ventas registradas por un vendedor específico.
     * Utiliza la vista vista_ventas_detalle para obtener datos enriquecidos.
     *
     * @param nombreVendedor Nombre de usuario del vendedor
     * @return Lista de ventas realizadas por ese vendedor
     */
    public List<Venta> listarVentasPorVendedor(String nombreVendedor) {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM vista_ventas_detalle WHERE nombre_vendedor = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombreVendedor);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ventas.add(mapearVenta(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ventas;
    }

    /**
     * Obtiene un resumen de ventas: total de ventas y monto total recaudado.
     * Utiliza la vista vista_ventas_detalle para cálculos.
     * 
     * @return Mapa con claves "totalVentas" y "totalRecaudado"
     */
    public Map<String, Object> obtenerResumenVentas() {
        Map<String, Object> resumen = new HashMap<>();
        String sql = "SELECT COUNT(*) AS total_ventas, SUM(precio) AS total_recaudado FROM vista_ventas_detalle";

        try (Connection conn = ConexionDB.getInstance().getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                resumen.put("totalVentas", rs.getInt("total_ventas"));
                resumen.put("totalRecaudado", rs.getDouble("total_recaudado"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resumen;
    }

    /**
     * Filtra las ventas según los criterios proporcionados usando la vista vista_ventas_detalle.
     *
     * @param vendedor Nombre del vendedor (o "Todos")
     * @param tipoEquipo Tipo de equipo ("Desktop", "Laptop", o "Todos")
     * @param fechaDia Fecha específica en formato YYYY-MM-DD (opcional)
     * @param desde Fecha de inicio en formato YYYY-MM-DD (opcional)
     * @param hasta Fecha de fin en formato YYYY-MM-DD (opcional)
     * @return Lista de ventas que cumplen con los filtros
     */
    public List<Venta> filtrarVentas(String vendedor, String tipoEquipo, String fechaDia, 
                                    String desde, String hasta) {
        List<Venta> ventas = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM vista_ventas_detalle WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (!vendedor.equalsIgnoreCase("Todos")) {
            sql.append("AND nombre_vendedor = ? ");
            params.add(vendedor);
        }

        if (!tipoEquipo.equalsIgnoreCase("Todos")) {
            sql.append("AND tipo = ? ");
            params.add(tipoEquipo);
        }

        if (!fechaDia.isEmpty()) {
            sql.append("AND DATE(fecha_venta) = ? ");
            params.add(Date.valueOf(fechaDia));
        }

        if (!desde.isEmpty()) {
            sql.append("AND DATE(fecha_venta) >= ? ");
            params.add(Date.valueOf(desde));
        }

        if (!hasta.isEmpty()) {
            sql.append("AND DATE(fecha_venta) <= ? ");
            params.add(Date.valueOf(hasta));
        }

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    stmt.setString(i + 1, (String) param);
                } else if (param instanceof Date) {
                    stmt.setDate(i + 1, (Date) param);
                }
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ventas.add(mapearVenta(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ventas;
    }

    /**
     * Obtiene un resumen de ventas filtrado según los criterios proporcionados.
     *
     * @param vendedor Nombre del vendedor (o "Todos")
     * @param tipoEquipo Tipo de equipo ("Desktop", "Laptop", o "Todos")
     * @param fechaDia Fecha específica en formato YYYY-MM-DD (opcional)
     * @param desde Fecha de inicio en formato YYYY-MM-DD (opcional)
     * @param hasta Fecha de fin en formato YYYY-MM-DD (opcional)
     * @return Mapa con claves "totalVentas" y "totalRecaudado"
     */
    public Map<String, Object> obtenerResumenFiltrado(String vendedor, String tipoEquipo, String fechaDia, 
                                String desde, String hasta) {
        Map<String, Object> resumen = new HashMap<>();
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total_ventas, SUM(precio)" +
            " AS total_recaudado FROM vista_ventas_detalle WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (!vendedor.equalsIgnoreCase("Todos")) {
            sql.append("AND nombre_vendedor = ? ");
            params.add(vendedor);
        }
        if (!tipoEquipo.equalsIgnoreCase("Todos")) {
            sql.append("AND tipo = ? ");
            params.add(tipoEquipo);
        }
        if (!fechaDia.isEmpty()) {
            sql.append("AND DATE(fecha_venta) = ? ");
            params.add(Date.valueOf(fechaDia));
        }
        if (!desde.isEmpty()) {
            sql.append("AND DATE(fecha_venta) >= ? ");
            params.add(Date.valueOf(desde));
        }
        if (!hasta.isEmpty()) {
            sql.append("AND DATE(fecha_venta) <= ? ");
            params.add(Date.valueOf(hasta));
        }

        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) stmt.setString(i + 1, (String) param);
                else if (param instanceof Date) stmt.setDate(i + 1, (Date) param);
            }

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                resumen.put("totalVentas", rs.getInt("total_ventas"));
                resumen.put("totalRecaudado", rs.getDouble("total_recaudado"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resumen;
    }

    /**
     * Mapea una fila del ResultSet a un objeto Venta con datos enriquecidos.
     * 
     * @param rs ResultSet con los datos de la venta
     * @return Objeto Venta mapeado
     * @throws SQLException si ocurre un error al acceder a los datos
     */
    private Venta mapearVenta(ResultSet rs) throws SQLException {
        Venta venta = new Venta();
        venta.setIdVenta(rs.getInt("id_venta"));
        venta.setFechaVenta(rs.getTimestamp("fecha_venta").toLocalDateTime());
        venta.setRutCliente(rs.getString("rut_cliente"));
        venta.setNombreCliente(rs.getString("nombre_cliente"));
        venta.setCorreoCliente(rs.getString("correo_cliente"));
        venta.setTelefonoCliente(rs.getString("telefono_cliente"));
        venta.setModeloEquipo(rs.getString("modelo"));
        venta.setTipoEquipo(rs.getString("tipo"));
        venta.setPrecioEquipo(rs.getDouble("precio"));
        venta.setNombreVendedor(rs.getString("nombre_vendedor"));
        return venta;
    }
}