import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VentanaMenu extends JFrame {

    public VentanaMenu(){
        super("Menu - Casino Black Cat");

        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));
        setLocationRelativeTo(null);

        JButton btnInicio = new JButton("Inicio");
        JButton btnJugar = new JButton("Jugar");
        JButton btnHistorial = new JButton("Historial");
        JButton btnSalir = new JButton("Salir");

        add(btnInicio);
        add(btnJugar);
        add(btnJugar);
        add(btnHistorial);
        add(btnSalir);

    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            VentanaMenu ventana = new VentanaMenu();
            ventana.setVisible(true);
        });

    }
}
