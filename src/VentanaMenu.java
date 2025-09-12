import org.w3c.dom.Text;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VentanaMenu extends JFrame {


    public VentanaMenu(){
        super("Menu - Casino Black Cat");

        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        Font fuenteGrande = new Font("Serif", Font.BOLD, 24);
        Font fuenteMediana = new Font("Arial", Font.BOLD, 18);

        JPanel panelCentral = new JPanel();
        JPanel panelIzquierdo = new JPanel();
        JPanel panelSuperior = new JPanel();
        panelIzquierdo.setLayout(new GridLayout(7, 1, 10, 10));
        panelSuperior.setLayout(new GridLayout(1,1,1,1));


        JTextArea Texto = new JTextArea(10, 30);
        Texto.setText("Bienvenido/a al menu principal.\nA la izquierda tienes:\n -Jugar: abre la ventana de juego (se implementara aparte).\n -Historial: abre la ventana de historial (se implementara aparte)\n -Salir: Cierra sesion y vuelve a login.");
        Texto.setEditable(false);

        Texto.setSize(400,300);

        JLabel Titulos = new JLabel("Ruleta - Casino Black Cat");

        Titulos.setFont(fuenteGrande);
        Texto.setFont(fuenteMediana);

        getContentPane().add(panelSuperior, BorderLayout.NORTH);
        getContentPane().add(panelIzquierdo,BorderLayout.WEST);
        getContentPane().add(panelCentral,BorderLayout.CENTER);

        JButton btnJugar = new JButton("Jugar");
        JButton btnHistorial = new JButton("Historial");
        JButton btnSalir = new JButton("Salir");

        panelCentral.add(Texto);
        panelSuperior.add(Titulos);

        panelIzquierdo.add(btnJugar);
        panelIzquierdo.add(btnHistorial);
        panelIzquierdo.add(btnSalir);

        btnJugar.addActionListener(e -> iniciarRuleta());


    }

    public void mostrarVentana() {
        setVisible(true);
    }

    public void VolverLogin(){

        new VentanaLogin().mostrarVentana();
        dispose();

    }

    public void iniciarRuleta(){
        new RuletaGrafica().setVisible(true);
        dispose();
    }
}
