package view;

import dao.UsuarioDAO;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana de inicio de sesión para acceder al sistema.
 * Verifica credenciales y lanza el MainFrame según el rol del usuario.
 * 
 * @author Miguel Vargas
 */
public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private UsuarioDAO usuarioDAO;

    public LoginFrame() {
        setTitle("Inicio de Sesión");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        usuarioDAO = new UsuarioDAO();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Clave:"));
        txtClave = new JPasswordField();
        panel.add(txtClave);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.addActionListener(e -> autenticar());
        panel.add(new JLabel()); // espacio vacío
        panel.add(btnLogin);

        add(panel, BorderLayout.CENTER);
    }

    /**
     * Verifica las credenciales ingresadas y lanza el MainFrame si son válidas.
     */
    private void autenticar() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());

        Usuario u = usuarioDAO.autenticar(usuario, clave);

        if (u != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido/a " + u.getNombre());
            dispose();
            new MainFrame(u).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales inválidas", "Error", 
                                            JOptionPane.ERROR_MESSAGE);
        }
    }
}