// Archivo: Ruleta.java
import java.util.ArrayList;
import java.util.Random;

/**
 * Clase que gestiona la lógica del juego de la ruleta, 
 * el giro, la evaluación de apuestas y el historial de juego.
 */
public class Ruleta {

    private static final int MAX_NUMERO = 36;
    private final Random rng = new Random();
    private final int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};

    // Estructuras para almacenar el historial (usamos ArrayList para mayor flexibilidad)
    private final ArrayList<Integer> historialNumeros = new ArrayList<>();
    private final ArrayList<Integer> historialApuestas = new ArrayList<>();
    private final ArrayList<Boolean> historialAciertos = new ArrayList<>();

    public Ruleta() {
        // Constructor, inicializa el estado del juego.
    }

    /**
     * Simula el giro de la ruleta.
     * @return El número resultante (0 a 36).
     */
    public int girarRuleta() {
        // Genera un número entre 0 y 36 (37 números posibles)
        return rng.nextInt(MAX_NUMERO + 1);
    }

    /**
     * Evalúa si el número ganador coincide con el tipo de apuesta.
     * @param numero El número que salió en la ruleta.
     * @param tipo El tipo de apuesta ('R'ojo, 'N'egro, 'P'ar, 'I'mpar).
     * @return true si acertó, false en caso contrario.
     */
    public boolean evaluarResultado(int numero, char tipo) {
        // El 0 (verde) siempre pierde en apuestas de color/par/impar.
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

    /**
     * Registra el resultado de una ronda en el historial.
     * @param numero Número que salió.
     * @param apuesta Monto apostado.
     * @param acierto Si la apuesta fue ganadora.
     */
    public void registrarResultado(int numero, int apuesta, boolean acierto) {
        historialNumeros.add(numero);
        historialApuestas.add(apuesta);
        historialAciertos.add(acierto);
    }

    /**
     * Genera un reporte de estadísticas del juego.
     * @return Una cadena de texto con el resumen de las estadísticas.
     */
    public String generarEstadisticas() {
        int totalRondas = historialNumeros.size();
        int totalPlata = 0;
        int aciertos = 0;
        int ganancia = 0;

        for (int i = 0; i < totalRondas; i++) {
            int apuesta = historialApuestas.get(i);
            totalPlata += apuesta;

            if (historialAciertos.get(i)) {
                aciertos++;
                ganancia += apuesta;
            } else {
                ganancia -= apuesta;
            }
        }

        StringBuilder stats = new StringBuilder();
        stats.append("Estadísticas: \n");
        stats.append("Cantidad de rondas jugadas: ").append(totalRondas).append("\n");
        stats.append("Total apostado: $").append(totalPlata).append("\n");
        stats.append("Total aciertos: ").append(aciertos).append("\n");

        if (totalRondas > 0) {
            stats.append(String.format("%% de acierto: %.2f%%\n", (aciertos * 100.0 / totalRondas)));
        }

        stats.append("Ganancia/Perdida neta: $").append(ganancia);

        return stats.toString();
    }
}