import java.util.Scanner;

public class Juego {
    private Tablero tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugadorActual;
    private Scanner scanner;

    public Juego() {
        tablero = new Tablero();
        jugador1 = new Jugador('X');
        jugador2 = new Jugador('O');
        jugadorActual = jugador1;
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("=== TRES EN RAYA ===");

        while (true) {
            tablero.mostrar();
            jugarTurno();

            if (tablero.hayGanador(jugadorActual.getFicha())) {
                tablero.mostrar();
                System.out.println("¡Jugador " + jugadorActual.getFicha() + " gana!");
                break;
            }

            if (tablero.estaLleno()) {
                tablero.mostrar();
                System.out.println("¡Empate!");
                break;
            }

            cambiarJugador();
        }
    }

    private void jugarTurno() {
        int fila, columna;

        while (true) {
            System.out.println("\nJugador " + jugadorActual.getFicha() + ", introduce fila (0-2) y columna (0-2):");
            fila = scanner.nextInt();
            columna = scanner.nextInt();

            if (tablero.esMovimientoValido(fila, columna)) {
                tablero.hacerMovimiento(fila, columna, jugadorActual.getFicha());
                break;
            } else {
                System.out.println("Movimiento inválido. Intenta otra vez.");
            }
        }
    }

    private void cambiarJugador() {
        jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
    }
}