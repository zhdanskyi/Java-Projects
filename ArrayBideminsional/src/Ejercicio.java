import java.util.Scanner;

public class Ejercicio {
    public void ejercicio() {
        Scanner sc = new Scanner(System.in);

        // Pedir tamaño y rango al usuario
        System.out.print("Introduce el tamaño del cuadrado: ");
        int tamaño = sc.nextInt();

        System.out.print("Introduce el rango máximo de los números: ");
        int rango = sc.nextInt();

        // Validar entradas
        if (tamaño <= 0 || rango < tamaño * tamaño) {
            System.out.println("Error: el rango debe ser al menos igual al número total de casillas (" + (tamaño * tamaño) + ").");
            return;
        }

        int[][] cuadrado = new int[tamaño][tamaño]; // matriz cuadrada
        long intentos = 0; // contador de intentos

        // Repetir hasta encontrar un cuadrado mágico
        while (true) {
            intentos++;

            // Rellenar el cuadrado con números aleatorios SIN repetir
            boolean[] usados = new boolean[rango + 1]; // marca los números ya usados
            for (int i = 0; i < tamaño; i++) {
                for (int j = 0; j < tamaño; j++) {
                    int numero;
                    do {
                        numero = (int) (Math.random() * rango) + 1; // número aleatorio entre 1 y rango
                    } while (usados[numero]); // repetir si ya se usó
                    usados[numero] = true; // marcar como usado
                    cuadrado[i][j] = numero; // guardar en la matriz
                }
            }

            // Calcular la suma de la primera fila (referencia)
            int sumaObjetivo = 0;
            for (int j = 0; j < tamaño; j++) {
                sumaObjetivo += cuadrado[0][j];
            }

            // Comprobar si TODAS las filas tienen la misma suma
            boolean esMagico = true;
            for (int i = 1; i < tamaño && esMagico; i++) {
                int sumaFila = 0;
                for (int j = 0; j < tamaño; j++) {
                    sumaFila += cuadrado[i][j];
                }
                if (sumaFila != sumaObjetivo) esMagico = false;
            }

            // Comprobar columnas
            for (int j = 0; j < tamaño && esMagico; j++) {
                int sumaColumna = 0;
                for (int i = 0; i < tamaño; i++) {
                    sumaColumna += cuadrado[i][j];
                }
                if (sumaColumna != sumaObjetivo) esMagico = false;
            }

            // Comprobar diagonales
            int diagonal1 = 0, diagonal2 = 0;
            for (int i = 0; i < tamaño; i++) {
                diagonal1 += cuadrado[i][i];
                diagonal2 += cuadrado[i][tamaño - 1 - i];
            }
            if (diagonal1 != sumaObjetivo && diagonal2 != sumaObjetivo) esMagico = false;

            // Si es mágico, mostrar resultado y salir del bucle
            if (esMagico) {
                System.out.println("\nCuadrado mágico encontrado en " + intentos + " intentos:");
                for (int i = 0; i < tamaño; i++) {
                    for (int j = 0; j < tamaño; j++) {
                        System.out.printf("%4d", cuadrado[i][j]);
                    }
                    System.out.println();
                }
                System.out.println("\nLa constante mágica es: " + sumaObjetivo);
                break; // termina el while
            }
        }
    }

}