import java.util.Scanner;

public class TicTacToe {
    private static char[][] tablero = new char[3][3];
    private static char jugadorActual = 'X';
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarTablero();

        while (true) {
            mostrarTablero();
            jugarTurno();

            if (hayGanador()) {
                mostrarTablero();
                System.out.println("¡Jugador " + jugadorActual + " gana!");
                break;
            }

            if (tableroLleno()) {
                mostrarTablero();
                System.out.println("¡Empate!");
                break;
            }

            cambiarJugador();
        }
    }

    public static void inicializarTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = '-';
            }
        }
    }

    public static void mostrarTablero() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void jugarTurno() {
        int fila, columna;

        while (true) {
            System.out.println("\nJugador " + jugadorActual + ", introduce fila y columna (0-2):");
            fila = sc.nextInt();
            columna = sc.nextInt();

            if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3 && tablero[fila][columna] == '-') {
                tablero[fila][columna] = jugadorActual;
                break;
            } else {
                System.out.println("Movimiento inválido. Intenta otra vez.");
            }
        }
    }

    public static boolean hayGanador() {
        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugadorActual && tablero[i][1] == jugadorActual && tablero[i][2] == jugadorActual)
                return true;
            if (tablero[0][i] == jugadorActual && tablero[1][i] == jugadorActual && tablero[2][i] == jugadorActual)
                return true;
        }

        // Verificar diagonales
        if (tablero[0][0] == jugadorActual && tablero[1][1] == jugadorActual && tablero[2][2] == jugadorActual) return true;
        if (tablero[0][2] == jugadorActual && tablero[1][1] == jugadorActual && tablero[2][0] == jugadorActual) return true;

        return false;
    }

    public static boolean tableroLleno() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == '-') return false;
            }
        }
        return true;
    }

    public static void cambiarJugador() {
        jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
    }
}