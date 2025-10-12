package dao;

import model.Equipo;
import model.EquipoDesktop;
import model.EquipoLaptop;
import model.FactorForma;
import util.ConexionDB;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para gestionar operaciones CRUD sobre la entidad Equipo.
 * Maneja inserción, búsqueda, listado y eliminación de equipos,
 * incluyendo sus subtipos Desktop y Laptop.
 * 
 * @author Miguel Vargas
 */
public class EquipoDAO {

    /**
     * Inserta un equipo en la base de datos, incluyendo detalles específicos
     * según si es Desktop o Laptop.
     * 
     * @param equipo Objeto Equipo a insertar (puede ser Desktop o Laptop)
     * @return true si la operación fue exitosa, false en caso contrario
     */
    public boolean insertarEquipo(Equipo equipo) {
        String sql = "{CALL insertar_equipo(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        try (Connection conn = ConexionDB.getInstance().getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, equipo.getModelo());
            stmt.setInt(2, equipo.getStock());
            stmt.setString(3, equipo.getCpu());
            stmt.setInt(4, equipo.getDisco());
            stmt.setString(5, equipo.getUnidadDisco());
            stmt.setInt(6, equipo.getRamGb());
            stmt.setBigDecimal(7, BigDecimal.valueOf(equipo.getPrecio()));
            stmt.setString(8, equipo.getTipo());

            // Detalles según tipo
            if (equipo.getTipo().equals("desktop") && equipo instanceof EquipoDesktop) {
                EquipoDesktop d = (EquipoDesktop) equipo;
                stmt.setString(9, d.getPotenciaFuente());
                stmt.setString(10, d.getFactorForma().toString());
                stmt.setString(11, ""); // no se usa en desktop
            } else if (equipo.getTipo().equals("laptop") && equipo instanceof EquipoLaptop) {
                EquipoLaptop l = (EquipoLaptop) equipo;
                stmt.setString(9, String.valueOf(l.getPantallaPulgadas()));
                stmt.setString(10, String.valueOf(l.isTouch()));
                stmt.setString(11, String.valueOf(l.getPuertosUsb()));
            }

            stmt.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Actualiza los datos de un equipo existente en la base de datos.
     * 
     * @param equipo El equipo con los datos modificados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarEquipo(Equipo equipo) {
        String sqlBase = "UPDATE equipo SET modelo = ?, stock = ?, cpu = ?, disco = ?, unidad_disco = ?,"
            + " ram_gb = ?, precio = ?, tipo = ? WHERE id_equipo = ?";
        String sqlDesktop = "UPDATE desktop_detalle SET potencia_fuente = ?, factor_forma = ? WHERE id_equipo = ?";
        String sqlLaptop = "UPDATE laptop_detalle SET pantalla_pulgadas = ?, touch = ?," +
            " puertos_usb = ? WHERE id_equipo = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmtBase = conn.prepareStatement(sqlBase)) {

            stmtBase.setString(1, equipo.getModelo());
            stmtBase.setInt(2, equipo.getStock());
            stmtBase.setString(3, equipo.getCpu());
            stmtBase.setInt(4, equipo.getDisco());
            stmtBase.setString(5, equipo.getUnidadDisco());
            stmtBase.setInt(6, equipo.getRamGb());
            stmtBase.setDouble(7, equipo.getPrecio());
            stmtBase.setString(8, equipo.getTipo());
            stmtBase.setInt(9, equipo.getIdEquipo());

            int rowsBase = stmtBase.executeUpdate();
            if (rowsBase == 0) return false;

            if (equipo instanceof EquipoDesktop desktop) {
                try (PreparedStatement stmtDesktop = conn.prepareStatement(sqlDesktop)) {
                    stmtDesktop.setString(1, desktop.getPotenciaFuente());
                    stmtDesktop.setString(2, desktop.getFactorForma().toString());
                    stmtDesktop.setInt(3, desktop.getIdEquipo());
                    stmtDesktop.executeUpdate();
                }
            } else if (equipo instanceof EquipoLaptop laptop) {
                try (PreparedStatement stmtLaptop = conn.prepareStatement(sqlLaptop)) {
                    stmtLaptop.setDouble(1, laptop.getPantallaPulgadas());
                    stmtLaptop.setBoolean(2, laptop.isTouch());
                    stmtLaptop.setInt(3, laptop.getPuertosUsb());
                    stmtLaptop.setInt(4, laptop.getIdEquipo());
                    stmtLaptop.executeUpdate();
                }
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Busca un equipo por su ID, incluyendo detalles específicos si es Desktop o Laptop.
     * 
     * @param id ID del equipo
     * @return Objeto Equipo encontrado o null si no existe
     */
    public Equipo buscarEquipoPorId(int id) {
        String sqlBase = "SELECT * FROM equipo WHERE id_equipo = ?";
        String sqlDesktop = "SELECT * FROM desktop_detalle WHERE id_equipo = ?";
        String sqlLaptop = "SELECT * FROM laptop_detalle WHERE id_equipo = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmtBase = conn.prepareStatement(sqlBase)) {

            stmtBase.setInt(1, id);
            ResultSet rsBase = stmtBase.executeQuery();

            if (rsBase.next()) {
                String tipo = rsBase.getString("tipo");

                if ("desktop".equalsIgnoreCase(tipo)) {
                    try (PreparedStatement stmtDesktop = conn.prepareStatement(sqlDesktop)) {
                        stmtDesktop.setInt(1, id);
                        ResultSet rsDesktop = stmtDesktop.executeQuery();

                        if (rsDesktop.next()) {
                            String forma = rsDesktop.getString("factor_forma");
                            FactorForma factorForma = FactorForma.valueOf(forma.toUpperCase());

                            EquipoDesktop desktop = new EquipoDesktop(
                                id,
                                rsBase.getString("modelo"),
                                rsBase.getInt("stock"),
                                rsBase.getString("cpu"),
                                rsBase.getInt("disco"),
                                rsBase.getString("unidad_disco"),
                                rsBase.getInt("ram_gb"),
                                rsBase.getDouble("precio"),
                                rsDesktop.getString("potencia_fuente"),
                                factorForma
                            );

                            return desktop;
                        }
                    }
                } else if ("laptop".equalsIgnoreCase(tipo)) {
                    try (PreparedStatement stmtLaptop = conn.prepareStatement(sqlLaptop)) {
                        stmtLaptop.setInt(1, id);
                        ResultSet rsLaptop = stmtLaptop.executeQuery();

                        if (rsLaptop.next()) {
                            return new EquipoLaptop(
                                id,
                                rsBase.getString("modelo"),
                                rsBase.getInt("stock"),
                                rsBase.getString("cpu"),
                                rsBase.getInt("disco"),
                                rsBase.getString("unidad_disco"),
                                rsBase.getInt("ram_gb"),
                                rsBase.getDouble("precio"),
                                rsLaptop.getDouble("pantalla_pulgadas"),
                                rsLaptop.getBoolean("touch"),
                                rsLaptop.getInt("puertos_usb")
                            );
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Lista todos los equipos registrados, incluyendo sus detalles específicos.
     * 
     * @return Lista de objetos Equipo
     */
    public List<Equipo> listarEquipos() {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT id_equipo FROM equipo";

        try (Connection conn = ConexionDB.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id_equipo");
                Equipo equipo = buscarEquipoPorId(id);
                if (equipo != null) {
                    equipos.add(equipo);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return equipos;
    }

    /**
     * Elimina un equipo por su ID, incluyendo sus detalles específicos.
     * 
     * @param id ID del equipo a eliminar
     * @return true si se eliminó correctamente, false si no se encontró o falló
     */
    public boolean eliminarEquipo(int id) {
        String sqlDesktop = "DELETE FROM desktop_detalle WHERE id_equipo = ?";
        String sqlLaptop = "DELETE FROM laptop_detalle WHERE id_equipo = ?";
        String sqlBase = "DELETE FROM equipo WHERE id_equipo = ?";

        try (Connection conn = ConexionDB.getInstance().getConnection()) {
            // Eliminar detalles específicos primero
            try (PreparedStatement stmtDesktop = conn.prepareStatement(sqlDesktop)) {
                stmtDesktop.setInt(1, id);
                stmtDesktop.executeUpdate();
            }
            try (PreparedStatement stmtLaptop = conn.prepareStatement(sqlLaptop)) {
                stmtLaptop.setInt(1, id);
                stmtLaptop.executeUpdate();
            }
            // Eliminar equipo base
            try (PreparedStatement stmtBase = conn.prepareStatement(sqlBase)) {
                stmtBase.setInt(1, id);
                return stmtBase.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Verifica si un equipo tiene stock disponible.
     * 
     * @param idEquipo ID del equipo a verificar.
     * @return true si hay stock disponible, false si no.
     */
    public boolean tieneStockDisponible(int idEquipo) {
        String sql = "SELECT stock FROM equipo WHERE id_equipo = ?";
        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEquipo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("stock") > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Descuenta en 1 la cantidad de stock de un equipo.
     * 
     * @param idEquipo ID del equipo cuyo stock se descontará.
     */
    public void descontarStock(int idEquipo) {
        String sql = "UPDATE equipo SET stock = stock - 1 WHERE id_equipo = ? AND stock > 0";
        try (Connection conn = ConexionDB.getInstance().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEquipo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}