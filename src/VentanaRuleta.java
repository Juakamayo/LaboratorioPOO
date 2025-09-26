// Archivo: VentanaRuleta.java
import javax.swing.*;
import java.awt.*;

public class VentanaRuleta extends JFrame {

    // --- INSTANCIA DE LA LÓGICA ---
    private final Ruleta logicaRuleta;

    // --- COMPONENTES DE LA GUI ---
    private final JTextArea resultadoArea;
    private final JTextArea estadisticasArea;
    private final JTextField montoField;
    private final JComboBox<String> estiloApuesta;

    public VentanaRuleta() {
        super("Juego de la Ruleta");

        // Inicializa la clase de lógica
        this.logicaRuleta = new Ruleta();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 450);
        setResizable(false);
        setLocationRelativeTo(null);

        // --- Configuración de Paneles y Componentes (Se mantiene igual) ---
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JPanel inputPanel = new JPanel(new GridLayout(4, 1, 5, 5));

        JLabel tituloLabel = new JLabel("Ruleta - ¡Haz tu Apuesta!");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        montoField = new JTextField(10);
        estiloApuesta = new JComboBox<>(new String[]{"Rojo", "Negro", "Par", "Impar"});
        JButton botonIniciarRonda = new JButton("Girar Ruleta");
        JButton botonEstadisticas = new JButton("Ver Estadísticas");
        // El botón Volver se mantiene, asumiendo que tienes una clase VentanaMenu
        JButton botonVolver = new JButton("Volver");

        resultadoArea = new JTextArea(10, 20);
        resultadoArea.setEditable(false);
        resultadoArea.setBorder(BorderFactory.createTitledBorder("Resultado de la Ronda"));

        estadisticasArea = new JTextArea(10, 20);
        estadisticasArea.setEditable(false);
        estadisticasArea.setBorder(BorderFactory.createTitledBorder("Estadísticas del Juego"));

        topPanel.add(tituloLabel);
        inputPanel.add(new JLabel("Monto a apostar:"));
        inputPanel.add(montoField);
        inputPanel.add(new JLabel("Estilo de Apuesta:"));
        inputPanel.add(estiloApuesta);
        inputPanel.add(botonIniciarRonda);
        inputPanel.add(botonEstadisticas);
        inputPanel.add(botonVolver);

        centerPanel.add(inputPanel);
        centerPanel.add(new JScrollPane(resultadoArea));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(new JScrollPane(estadisticasArea), BorderLayout.SOUTH);

        add(mainPanel);

        // --- Listeners (Ahora llaman a los métodos de la clase Ruleta) ---
        botonIniciarRonda.addActionListener(e -> iniciarRonda());
        botonEstadisticas.addActionListener(e -> mostrarEstadisticas());
        // Asumiendo que VentanaMenu existe
        botonVolver.addActionListener(e -> volver());

        setVisible(true);
    }

    private void iniciarRonda() {
        try {
            int monto = Integer.parseInt(montoField.getText());
            String estiloStr = (String) estiloApuesta.getSelectedItem();
            char estilo = estiloStr.charAt(0); // 'R', 'N', 'P', 'I'

            // 1. Lógica: Girar la ruleta
            int numero = logicaRuleta.girarRuleta();

            // 2. Lógica: Evaluar el resultado
            boolean acierto = logicaRuleta.evaluarResultado(numero, estilo);

            // 3. Lógica: Registrar el resultado
            logicaRuleta.registrarResultado(numero, monto, acierto);

            // 4. GUI: Mostrar el resultado
            mostrarResultado(numero, estilo, monto, acierto);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarEstadisticas() {
        // Lógica: Obtener el reporte de estadísticas
        String stats = logicaRuleta.generarEstadisticas();

        // GUI: Mostrar el reporte
        estadisticasArea.setText(stats);
    }

    private void mostrarResultado(int numero, char tipo, int monto, boolean acierto) {
        StringBuilder resultado = new StringBuilder();
        resultado.append("Resultado \n\n");
        resultado.append("Número conseguido: ").append(numero).append("\n");

        // Conversión del char de estilo a una cadena de texto para la GUI
        String apuestaStr = "";
        if (tipo == 'R') apuestaStr = "Rojo";
        if (tipo == 'N') apuestaStr = "Negro";
        if (tipo == 'P') apuestaStr = "Par";
        if (tipo == 'I') apuestaStr = "Impar";

        resultado.append("Tu apuesta: ").append(apuestaStr).append(" por $").append(monto).append("\n");

        if (acierto) {
            resultado.append("¡Has ganado +$").append(monto).append("!");
        } else {
            resultado.append("Acabas de perder -$").append(monto).append(".");
        }
        resultadoArea.setText(resultado.toString());
    }

    private void volver(){
        // Esta funcionalidad requiere una clase VentanaMenu que no se incluyó.
        // new VentanaMenu().mostrarVentana();
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(VentanaRuleta::new);
    }
}