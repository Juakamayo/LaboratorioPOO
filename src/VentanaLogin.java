import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VentanaLogin extends JFrame {

    public static final List<Usuario> USUARIOS = new ArrayList<>();

    private final JTextField txtUsuario = new JTextField();
    private final JPasswordField txtClave = new JPasswordField();

    public VentanaLogin() {
        super("Login - Casino Black Cat");

        USUARIOS.add(new Usuario("admin", "1234", "Administrador"));
        USUARIOS.add(new Usuario("Juakamayo", "abcd", "Joaquin Pizarro"));
        USUARIOS.add(new Usuario("FTgrimm", "pass", "Fernando Torres"));
        USUARIOS.add(new Usuario("Gonzax", "123", "Gonzalo Fuentes"));

        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));
        setLocationRelativeTo(null);

        JButton btnIngresar = new JButton("Ingresar");
        JButton btnRegistrar = new JButton("Registrar");

        add(new JLabel("Usuario:"));
        add(txtUsuario);
        add(new JLabel("Clave:"));
        add(txtClave);
        add(btnIngresar);
        add(btnRegistrar);

        btnIngresar.addActionListener(e -> login());
        btnRegistrar.addActionListener(e -> abrirRegistro());
    }

    public void mostrarVentana() {
        setVisible(true);
    }

    private void login() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());

        String nombre = validarCredenciales(usuario, clave);

        if (!nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + nombre + "!", "Login Exitoso", JOptionPane.INFORMATION_MESSAGE);
            new VentanaMenu().setVisible(true);
            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Usuario o clave incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String validarCredenciales(String u, String p) {
        for (Usuario usuario : USUARIOS) {
            if (usuario.validarCredenciales(u, p)) {
                return usuario.getNombre();
            }
        }
        return "";
    }

    private void abrirRegistro() {
        dispose();
        new VentanaRegistro().mostrarVentana();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin().mostrarVentana());
    }
}