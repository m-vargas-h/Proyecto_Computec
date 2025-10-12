package dao;

import model.Cliente;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias para ClienteDAO usando JUnit 4.13 y Hamcrest Core 1.3.
 * Requiere conexión activa y datos de prueba en tabla cliente.
 * 
 * @author Miguel
 */
public class ClienteDAOTest {

    private final ClienteDAO dao = new ClienteDAO();

    @Test
    public void testInsertarYBuscarCliente() {
        Cliente cliente = new Cliente();
        cliente.setRut("12345678-9");
        cliente.setNombreCompleto("Juan Pérez");
        cliente.setDireccion("Av. Siempre Viva 123");
        cliente.setComuna("Arica");
        cliente.setCorreo("juan@example.com");
        cliente.setTelefono("912345678");

        boolean insertado = dao.insertarCliente(cliente);
        assertTrue(insertado);

        Cliente encontrado = dao.buscarClientePorRut("12345678-9");
        assertNotNull(encontrado);
        assertEquals("Juan Pérez", encontrado.getNombreCompleto());
    }

    @Test
    public void testActualizarCliente() {
        Cliente cliente = dao.buscarClientePorRut("12345678-9");
        assertNotNull(cliente);

        cliente.setCorreo("nuevo_correo@example.com");
        cliente.setTelefono("987654321");

        boolean actualizado = dao.actualizarCliente(cliente);
        assertTrue(actualizado);

        Cliente actualizadoCliente = dao.buscarClientePorRut("12345678-9");
        assertEquals("nuevo_correo@example.com", actualizadoCliente.getCorreo());
        assertEquals("987654321", actualizadoCliente.getTelefono());
    }

    @Test
    public void testExisteRut() {
        boolean existe = dao.existeRut("12345678-9");
        assertTrue(existe);

        boolean noExiste = dao.existeRut("00000000-0");
        assertFalse(noExiste);
    }

    @Test
    public void testListarClientes() {
        List<Cliente> clientes = dao.listarClientes();
        assertNotNull(clientes);
        assertTrue(clientes.size() > 0);
    }

    @Test
    public void testEliminarCliente() {
        boolean eliminado = dao.eliminarCliente("12345678-9");
        assertTrue(eliminado);

        Cliente cliente = dao.buscarClientePorRut("12345678-9");
        assertNull(cliente);
    }
}