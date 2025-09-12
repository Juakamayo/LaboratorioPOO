import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RuletaGrafica extends JFrame {

    // --- LÓGICA DEL JUEGO ---
    private static final int MAX_HISTORIAL = 100;
    private int[] historialNumeros = new int[MAX_HISTORIAL];
    private int[] historialApuestas = new int[MAX_HISTORIAL];
    private boolean[] historialAciertos = new boolean[MAX_HISTORIAL];
    private int historialSize = 0;
    private Random rng = new Random();
    private int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    // --- COMPONENTES DE LA GUI ---
    private final JTextArea resultadoArea;
    private final JTextArea estadisticasArea;
    private final JTextField montoField;
    private final JComboBox<String> estiloApuesta;

    public RuletaGrafica() {
        super("Juego de la Ruleta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 450);
        setResizable(false);
        setLocationRelativeTo(null);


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


        botonIniciarRonda.addActionListener(e -> iniciarRonda());
        botonEstadisticas.addActionListener(e -> mostrarEstadisticas());
        botonVolver.addActionListener(e->volver());

        setVisible(true);
    }


    private void iniciarRonda() {
        try {
            int monto = Integer.parseInt(montoField.getText());
            String estiloStr = (String) estiloApuesta.getSelectedItem();
            char estilo = estiloStr.charAt(0);

            int numero = girarRuleta();
            boolean acierto = evaluarResultado(numero, Character.toUpperCase(estilo));

            registrarResultado(numero, monto, acierto);
            mostrarResultado(numero, estilo, monto, acierto);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void volver(){

        new VentanaMenu().mostrarVentana();
        dispose();
    }

    private void mostrarEstadisticas() {
        int totalRondas = historialSize;
        int totalPlata = 0;
        int aciertos = 0;
        int ganancia = 0;

        for (int i = 0; i < historialSize; i++) {
            totalPlata += historialApuestas[i];
            if (historialAciertos[i]) {
                aciertos++;
                ganancia += historialApuestas[i];
            } else {
                ganancia -= historialApuestas[i];
            }
        }

        StringBuilder stats = new StringBuilder();
        stats.append("Estadisticas: \n");
        stats.append("Cantidad de rondas jugadas: ").append(totalRondas).append("\n");
        stats.append("Total apostado: $").append(totalPlata).append("\n");
        stats.append("Total aciertos: ").append(aciertos).append("\n");
        if (totalRondas > 0) {
            stats.append(String.format("%% de acierto: %.2f%%\n", (aciertos * 100.0 / totalRondas)));
        }
        stats.append("Ganancia/Perdida neta: $").append(ganancia);

        estadisticasArea.setText(stats.toString());
    }


    private int girarRuleta() {
        return rng.nextInt(37);
    }

    private boolean evaluarResultado(int numero, char tipo) {
        if (numero == 0) return false;
        switch (tipo) {
            case 'R':
                return esRojo(numero);
            case 'N':
                return !esRojo(numero);
            case 'P':
                return numero % 2 == 0;
            case 'I':
                return numero % 2 != 0;
            default:
                return false;
        }
    }

    private boolean esRojo(int n) {
        for (int rojo : numerosRojos) {
            if (rojo == n) return true;
        }
        return false;
    }

    private void registrarResultado(int numero, int apuesta, boolean acierto) {
        if (historialSize < MAX_HISTORIAL) {
            historialNumeros[historialSize] = numero;
            historialApuestas[historialSize] = apuesta;
            historialAciertos[historialSize] = acierto;
            historialSize++;
        }
    }

    private void mostrarResultado(int numero, char tipo, int monto, boolean acierto) {
        StringBuilder resultado = new StringBuilder();
        resultado.append("Resultado \n\n");
        resultado.append("Número conseguido: ").append(numero).append("\n");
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RuletaGrafica();
        });

    }
}