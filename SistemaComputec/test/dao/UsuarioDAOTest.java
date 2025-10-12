package dao;

import model.Usuario;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

/**
 * Pruebas unitarias para UsuarioDAO usando JUnit 4.13 y Hamcrest Core 1.3.
 * Valida autenticación, registro, búsqueda y filtrado por rol.
 * 
 * @author Miguel
 */
public class UsuarioDAOTest {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Test
    public void testInsertarYAutenticarUsuario() {
        // Generar un nombre de usuario único por ejecución
        String nombreUsuario = "admin_test_" + System.currentTimeMillis();

        Usuario usuario = new Usuario();
        usuario.setNombre("Test Admin");
        usuario.setUsuario(nombreUsuario);
        usuario.setClave("1234");
        usuario.setRol("administrativo");

        // Insertar usuario
        boolean insertado = dao.insertarUsuario(usuario);
        assertTrue(insertado);

        // Autenticar con las mismas credenciales
        Usuario autenticado = dao.autenticar(nombreUsuario, "1234");
        assertNotNull(autenticado);
        assertEquals(nombreUsuario, autenticado.getUsuario());
        assertEquals("administrativo", autenticado.getRol().toLowerCase());
    }

    @Test
    public void testListarUsuarios() {
        List<Usuario> usuarios = dao.listarUsuarios();
        assertNotNull(usuarios);
        assertTrue(usuarios.size() > 0);
    }

    @Test
    public void testListarVendedores() {
        List<String> vendedores = dao.listarVendedores();
        assertNotNull(vendedores);
        for (String nombreUsuario : vendedores) {
            assertNotNull(nombreUsuario);
            assertFalse(nombreUsuario.trim().isEmpty());
        }
    }

    @Test
    public void testBuscarPorNombre() {
        List<Usuario> resultados = dao.buscarPorNombre("Test");
        assertNotNull(resultados);
        for (Usuario u : resultados) {
            assertTrue(u.getNombre().toLowerCase().contains("test"));
        }
    }
}
