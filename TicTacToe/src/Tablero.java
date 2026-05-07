public class Tablero {
    private char[][] celdas;

    public Tablero() {
        celdas = new char[3][3];
        inicializar();
    }

    public void inicializar() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                celdas[i][j] = '-';
            }
        }
    }

    public void mostrar() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(celdas[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean esMovimientoValido(int fila, int columna) {
        return fila >= 0 && fila < 3 && columna >= 0 && columna < 3 && celdas[fila][columna] == '-';
    }

    public void hacerMovimiento(int fila, int columna, char ficha) {
        celdas[fila][columna] = ficha;
    }

    public boolean hayGanador(char ficha) {
        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            if (celdas[i][0] == ficha && celdas[i][1] == ficha && celdas[i][2] == ficha) return true;
            if (celdas[0][i] == ficha && celdas[1][i] == ficha && celdas[2][i] == ficha) return true;
        }

        // Verificar diagonales
        if (celdas[0][0] == ficha && celdas[1][1] == ficha && celdas[2][2] == ficha) return true;
        if (celdas[0][2] == ficha && celdas[1][1] == ficha && celdas[2][0] == ficha) return true;

        return false;
    }

    public boolean estaLleno() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (celdas[i][j] == '-') return false;
            }
        }
        return true;
    }
}