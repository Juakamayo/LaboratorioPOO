import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VentanaMenu extends JFrame {

    public VentanaMenu(){
        super("Menu - Casino Black Cat");

        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            VentanaMenu ventana = new VentanaMenu();
            ventana.setVisible(true);
        });

    }
}
