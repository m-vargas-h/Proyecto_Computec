package dao;

import model.Venta;

import org.junit.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

/**
 * Pruebas unitarias para VentaDAO usando solo JUnit 4.13 y Hamcrest Core 1.3.
 * Requiere conexión activa y datos de prueba en vista_ventas_detalle.
 * 
 * @author Miguel
 */
public class VentaDAOTest {

    private final VentaDAO dao = new VentaDAO();

    @Test
    public void testFiltrarVentasSinFiltros() {
        List<Venta> ventas = dao.filtrarVentas("Todos", "Todos", "", "", "");
        assertNotNull(ventas);
        assertTrue(ventas.size() > 0);
    }

    @Test
    public void testFiltrarPorNombreVendedor() {
        List<Venta> ventas = dao.filtrarVentas("miguel", "Todos", "", "", "");
        assertNotNull(ventas);
        for (Venta v : ventas) {
            assertEquals("miguel", v.getNombreVendedor());
        }
    }

    @Test
    public void testFiltrarPorTipoEquipo() {
        List<Venta> ventas = dao.filtrarVentas("Todos", "desktop", "", "", "");
        assertNotNull(ventas);
        for (Venta v : ventas) {
            assertEquals("desktop", v.getTipoEquipo());
        }
    }

    @Test
    public void testFiltrarPorFechaVentaPuntual() {
        String fecha = "2025-10-11";
        List<Venta> ventas = dao.filtrarVentas("Todos", "Todos", fecha, "", "");
        assertNotNull(ventas);
        for (Venta v : ventas) {
            assertEquals(LocalDate.parse(fecha), v.getFechaVenta().toLocalDate());
        }
    }

    @Test
    public void testFiltrarPorRangoFechaVenta() {
        String desde = "2025-10-10";
        String hasta = "2025-10-11";
        List<Venta> ventas = dao.filtrarVentas("Todos", "Todos", "", desde, hasta);
        assertNotNull(ventas);
        for (Venta v : ventas) {
            LocalDate fecha = v.getFechaVenta().toLocalDate();
            assertTrue(!fecha.isBefore(LocalDate.parse(desde)) && !fecha.isAfter(LocalDate.parse(hasta)));
        }
    }

    @Test
    public void testResumenFiltradoPorVendedor() {
        Map<String, Object> resumen = dao.obtenerResumenFiltrado("miguel", "Todos", "", "", "");
        assertNotNull(resumen);
        assertTrue(resumen.containsKey("totalVentas"));
        assertTrue(resumen.containsKey("totalRecaudado"));

        Object totalVentas = resumen.get("totalVentas");
        Object totalRecaudado = resumen.get("totalRecaudado");

        assertThat(totalVentas, instanceOf(Integer.class));
        assertThat(totalRecaudado, instanceOf(Double.class));

        assertTrue((Integer) totalVentas >= 0);
        assertTrue((Double) totalRecaudado >= 0.0);
    }
}