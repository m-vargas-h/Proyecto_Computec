package dao;

import model.EquipoDesktop;
import model.FactorForma;
import model.Equipo;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 * Pruebas unitarias para EquipoDAO usando JUnit 4.13 y Hamcrest Core 1.3.
 * Valida inserción, búsqueda, stock y eliminación de equipos tipo Desktop.
 * 
 * @author Miguel
 */
public class EquipoDAOTest {

    private final EquipoDAO dao = new EquipoDAO();

    @Test
    public void testInsertarYBuscarDesktop() {
        EquipoDesktop equipo = new EquipoDesktop();
        equipo.setModelo("TEST-DESKTOP-001");
        equipo.setStock(5);
        equipo.setCpu("Intel i5");
        equipo.setDisco(512);
        equipo.setUnidadDisco("SSD");
        equipo.setRamGb(16);
        equipo.setPrecio(499990);
        equipo.setTipo("desktop");
        equipo.setPotenciaFuente("500W");
        equipo.setFactorForma(FactorForma.MICROATX);

        boolean insertado = dao.insertarEquipo(equipo);
        assertTrue(insertado);

        // Buscar por modelo para obtener el ID
        List<Equipo> equipos = dao.listarEquipos();
        Equipo encontrado = equipos.stream()
            .filter(e -> "TEST-DESKTOP-001".equals(e.getModelo()))
            .findFirst()
            .orElse(null);

        assertNotNull(encontrado);
        assertTrue(encontrado instanceof EquipoDesktop);
        assertEquals("Intel i5", encontrado.getCpu());

        // Validar stock
        boolean tieneStock = dao.tieneStockDisponible(encontrado.getIdEquipo());
        assertTrue(tieneStock);

        // Descontar stock
        dao.descontarStock(encontrado.getIdEquipo());
        boolean sigueConStock = dao.tieneStockDisponible(encontrado.getIdEquipo());
        assertTrue(sigueConStock); // aún debe tener stock > 0

        // Eliminar equipo
        boolean eliminado = dao.eliminarEquipo(encontrado.getIdEquipo());
        assertTrue(eliminado);

        Equipo postEliminacion = dao.buscarEquipoPorId(encontrado.getIdEquipo());
        assertNull(postEliminacion);
    }
}
